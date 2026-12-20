package com.masum.banglaclock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import java.time.ZonedDateTime

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val enabled = context.getSharedPreferences("clock", 0).getBoolean("enabled", true)
        if (!enabled) return

        Announcer.speak(context, TimePhrase.bengali(ZonedDateTime.now()))
        AlarmScheduler.scheduleNext(context)
    }
}
