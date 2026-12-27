#!/usr/bin/env bash
set -euo pipefail

serial=${ANDROID_SERIAL:-emulator-5554}
mkdir -p target
cleanup() {
  local result=$?
  trap - EXIT
  set +e
  if [[ -n ${server:-} ]]; then
    kill "$server" 2>/dev/null
    timeout 6s tail --pid="$server" -f /dev/null
    kill -KILL "$server" 2>/dev/null
  fi
  timeout -k 2s 8s adb -s "$serial" logcat -d -t 300 >target/android.log 2>&1
  # Only stop the disposable emulator on the dedicated GitHub runner.
  if [[ ${GITHUB_ACTIONS:-} == true && ${CI_DISPOSABLE_AVD:-} == true ]]; then
    echo "Stopping $serial before the emulator action exits"
    timeout -k 2s 10s adb -s "$serial" emu kill || echo "No shutdown acknowledgement"
    # The emulator may acknowledge shutdown but leave QEMU holding the action's pipes.
    pattern="^$ANDROID_HOME/emulator/(qemu/[^/]+/qemu-system-[^ ]+|emulator) .*[-]port ${serial#emulator-}( |$)"
    for _ in {1..10}; do
      pgrep -u "$UID" -f "$pattern" >/dev/null || break
      sleep 1
    done
    if pgrep -u "$UID" -f "$pattern" >/dev/null; then
      echo "Stopping remaining emulator process on $serial"
      pkill -KILL -u "$UID" -f "$pattern"
    fi
  fi
  exit "$result"
}
trap cleanup EXIT

apk=target/wikipedia.apk
curl -fsSL --retry 3 --max-time 120 https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk -o "$apk"
echo "7af18c3c27956d1833294597bb605a8fbe922d83447131f7820944778f8dd917  $apk" | sha256sum -c -
timeout 120s adb -s "$serial" install -r -g "$apk"
appium --address 127.0.0.1 >target/appium.log 2>&1 </dev/null &
server=$!
curl -fsS --retry 20 --retry-connrefused --retry-delay 1 --max-time 3 http://127.0.0.1:4723/status || {
  tail -50 target/appium.log
  exit 1
}
echo
mvn -B -ntp test -Dgroups=mobile -Dtimeout=45 "-Dudid=$serial"
