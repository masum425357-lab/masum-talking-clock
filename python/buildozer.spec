[app]
title = Masum Talking Clock
package.name = masumtalkingclock
package.domain = com.masum
source.dir = .
source.include_exts = py,png,jpg,kv,atlas
version = 0.1.0
requirements = python3,kivy,plyer,pyjnius
orientation = portrait
fullscreen = 0
android.api = 35
android.minapi = 26
android.permissions = INTERNET, RECEIVE_BOOT_COMPLETED, SCHEDULE_EXACT_ALARM, POST_NOTIFICATIONS

[buildozer]
log_level = 2
warn_on_root = 1
