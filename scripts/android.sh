#!/usr/bin/env bash
set -euo pipefail
mkdir -p target
apk=target/wikipedia.apk
curl -fL --retry 3 https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk -o "$apk"
echo "7af18c3c27956d1833294597bb605a8fbe922d83447131f7820944778f8dd917  $apk" | sha256sum -c -
adb -s emulator-5554 install -r -g "$apk"
appium --address 127.0.0.1 > target/appium.log 2>&1 &
server=$!
trap 'kill "$server" 2>/dev/null || true' EXIT
curl -fsS --retry 20 --retry-connrefused --retry-delay 1 http://127.0.0.1:4723/status
mvn -B -ntp test -Dgroups=mobile -Dtimeout=45
