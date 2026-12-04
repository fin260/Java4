#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p out
find src/main/java -name '*.java' -print > out/sources.txt
javac -encoding UTF-8 --release 17 -d out @out/sources.txt
if [ "$#" -eq 0 ]; then
    echo 'Код собран. Пример запуска:'
    echo './run.sh pr4.recursion.Task4DigitSumCount'
    echo 'Все команды перечислены в README.md.'
else
    java -Dfile.encoding=UTF-8 -cp out "$@"
fi
