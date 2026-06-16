#!/usr/bin/env bash
set -e
cd "$(dirname "$0")/src"
javac *.java
for cls in CentralizedMutexSimulation RicartAgrawalaSimulation TokenRingSimulation DecentralizedVotingSimulation; do
  echo "===== $cls ====="
  java "$cls"
  echo
 done
