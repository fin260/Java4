@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out mkdir out
(for /r src\main\java %%f in (*.java) do @echo "%%f") > out\sources.txt
javac -encoding UTF-8 --release 17 -d out @out\sources.txt
if errorlevel 1 exit /b 1
if "%~1"=="" (
  echo Код собран. Пример: run.bat pr4.recursion.Task4DigitSumCount
) else (
  java -Dfile.encoding=UTF-8 -cp out %*
)
