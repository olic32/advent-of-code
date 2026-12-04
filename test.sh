#!/usr/bin/env bash
# Usage: ./test.sh [day]     e.g.  ./test.sh   or   ./test.sh 2
set -euo pipefail
cd "$(dirname "$0")"
JUNIT=lib/junit-platform-console-standalone-6.1.3.jar
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) SEP=";" ;; *) SEP=":" ;; esac
mkdir -p out
find src -name '*.java' > out/sources.txt
javac -d out/classes @out/sources.txt
find test -name '*.java' > out/test-sources.txt
javac -d out/test-classes -cp "out/classes${SEP}$JUNIT" @out/test-sources.txt
if [ $# -gt 0 ]; then select=(--select-package "$(printf 'aoc.day%02d' "$1")"); else select=(--scan-classpath); fi
java -jar "$JUNIT" execute -cp "out/classes${SEP}out/test-classes" "${select[@]}" --details=tree
