package com.masum.banglaclock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val enabled = context.getSharedPreferences("clock", 0).getBoolean("enabled", true)
        if (enabled) AlarmScheduler.scheduleNext(context)
    }
}
