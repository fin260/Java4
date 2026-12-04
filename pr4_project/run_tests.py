"""Реальные проверки Java и Python, без сторонних пакетов."""
from pathlib import Path
import json
import shutil
import subprocess
import sys
import tempfile

ROOT = Path(__file__).resolve().parent
OUT = ROOT / "out"
records = []


def command(args, text=None):
    return subprocess.run(args, input=text, text=True, capture_output=True,
                          cwd=ROOT, encoding="utf-8", timeout=60)


def java(name, data="", args=(), expected_code=0, contains=()):
    result = command(["java", "-Dfile.encoding=UTF-8", "-cp", str(OUT),
                      "pr4." + name, *args], data)
    assert (result.returncode == 0) == (expected_code == 0), (name, result)
    output = result.stdout + result.stderr
    for fragment in contains:
        assert fragment in output, (name, fragment, output)
    records.append(dict(program=name, input=data, args=list(args),
                        exit_code=result.returncode, stdout=result.stdout,
                        stderr=result.stderr))
    return result


def main():
    if not shutil.which("javac") or not shutil.which("java"):
        raise SystemExit("Нужен JDK 17 или новее (java и javac в PATH)")
    OUT.mkdir(exist_ok=True)
    sources = sorted(ROOT.glob("src/main/java/**/*.java"))
    sources += sorted(ROOT.glob("tests/**/*.java"))
    result = command(["javac", "-encoding", "UTF-8", "--release", "17",
                      "-d", str(OUT), *map(str, sources)])
    assert result.returncode == 0, result.stderr
    algorithms = java("AllTests", contains=("OK",))
    print(algorithms.stdout.strip())
    java("recursion.Task4DigitSumCount", "2 3\n", contains=("3\n",))
    java("recursion.Task5DigitSum", "12345\n", contains=("15\n",))
    java("recursion.Task6Primality", "97\n", contains=("YES\n",))
    java("recursion.Task6Primality", "100\n", contains=("NO\n",))
    java("recursion.Task6Primality", "1\n", expected_code=1, contains=("Ошибка ввода",))
    java("exceptions.Task1Division", contains=("Attempted division by zero", "продолжается"))
    java("exceptions.Task1Division", args=("raw-int",), expected_code=1,
         contains=("ArithmeticException", "exceptionDemoRaw"))
    java("exceptions.Task1Division", args=("raw-double",), contains=("Infinity",))
    for data, error in (("Qwerty", "NumberFormatException"),
                        ("0", "ArithmeticException"),
                        ("1.2", "NumberFormatException"), ("1", None)):
        fragments = (error,) if error else ("2\n",)
        java("exceptions.Task2InputExceptions", data + "\n", contains=fragments)
        java("exceptions.Task2InputExceptions", data + "\n", args=("raw",),
             expected_code=int(error is not None), contains=fragments)
        java("exceptions.Task3CatchOrder", data + "\n", contains=fragments)
        final = java("exceptions.Task4Finally", data + "\n",
                     contains=fragments + ("finally:", "После try-catch-finally"))
        assert final.stdout.count("finally:") == 1
    java("exceptions.Task3CatchOrder", "", contains=("Общий обработчик: NoSuchElementException",))
    java("exceptions.Task5ThrowInside", contains=("Перехвачено внутри", "data for student"))
    java("exceptions.Task5ThrowInside", args=("raw",), expected_code=1,
         contains=("NullPointerException", "getDetailsRaw"))
    java("exceptions.Task6CallerHandles", contains=("data for student", "Обработка вызывающим методом"))
    java("exceptions.Task6CallerHandles", args=("raw",), expected_code=1,
         contains=("NullPointerException", "getDetails", "printMessageRaw"))
    java("exceptions.Task7Rethrow", "student\n", contains=("data for student",))
    java("exceptions.Task7Rethrow", "\n", expected_code=1,
         contains=("EmptyKeyException", "исключение передано выше", "getDetails", "printDetails", "getKey"))
    retry = java("exceptions.Task8Retry", "\n\nstudent\n",
                 contains=("Ключ принят", "data for student"))
    assert retry.stdout.count("Повторите ввод:") == 2
    java("exceptions.Task8Retry", "\n", contains=("Ввод завершён без корректного ключа",))
    for filename, diagnostic in (("BadCatchOrder", "already been caught"),
                                 ("MissingThrows", "unreported exception")):
        with tempfile.TemporaryDirectory() as tmp:
            source = Path(tmp) / (filename + ".java")
            source.write_bytes((ROOT / "negative_examples" / (filename + ".java.txt")).read_bytes())
            bad = command(["javac", "-J-Duser.language=en", "-encoding", "UTF-8",
                           "-d", tmp, str(source)])
            assert bad.returncode != 0 and diagnostic in bad.stderr, bad.stderr
            records.append(dict(program=filename, exit_code=bad.returncode,
                                stdout=bad.stdout, stderr=bad.stderr))
    tests = command([sys.executable, "-m", "unittest", "discover", "-s", "python", "-p", "test_*.py", "-v"])
    assert tests.returncode == 0, tests.stderr
    print(tests.stderr.strip())
    (ROOT / "test_results.json").write_text(json.dumps(records, ensure_ascii=False, indent=2), encoding="utf-8")
    print(f"Java launches and expected compilation failures: {len(records)} OK")
    print("Все проверки выполнены. Подробный вывод: test_results.json")


if __name__ == "__main__":
    main()
