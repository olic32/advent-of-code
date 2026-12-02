#!/usr/bin/env bash
# Usage: ./run.sh <day> [inputFile]     e.g.  ./run.sh 3   or   ./run.sh 3 example
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p out
find src -name '*.java' > out/sources.txt
javac -d out/classes @out/sources.txt
java -cp out/classes aoc.Main "$1" "${2:-input.txt}"
