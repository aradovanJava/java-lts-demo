#!/usr/bin/env bash
# Kompajlira i pokreće sve primjere bez Mavena (potreban JDK 25 na PATH-u).
set -e
SRC=$(find src/main/java -name "*.java")
mkdir -p target/classes
javac --release 25 --enable-preview -encoding UTF-8 -d target/classes $SRC
java --enable-preview -cp target/classes hr.javalts.Glavna "$@"
