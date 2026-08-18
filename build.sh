#!/usr/bin/env bash
set -euo pipefail

: "${JAVA_HOME:?JAVA_HOME must point to JDK 25 for Rider 2026.2 plugin development}"

GRADLE_VERSION=9.0.0
ROOT="$(cd "$(dirname "$0")" && pwd)"
TOOLS="$ROOT/.tools"
GRADLE_HOME="$TOOLS/gradle-$GRADLE_VERSION"
ZIP="$TOOLS/gradle-$GRADLE_VERSION-bin.zip"

mkdir -p "$TOOLS"
if [[ ! -d "$GRADLE_HOME" ]]; then
  [[ -f "$ZIP" ]] || curl -L "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -o "$ZIP"
  unzip -q -o "$ZIP" -d "$TOOLS"
fi

"$GRADLE_HOME/bin/gradle" buildPlugin
ls -lh "$ROOT/build/distributions/"*.zip
