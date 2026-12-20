package com.masum.banglaclock

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.ZonedDateTime

class ClockViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("clock", 0)
    private val _time = MutableStateFlow(ZonedDateTime.now())
    private val _enabled = MutableStateFlow(prefs.getBoolean("enabled", true))

    val time: StateFlow<ZonedDateTime> = _time.asStateFlow()
    val enabled: StateFlow<Boolean> = _enabled.asStateFlow()

    init {
        if (_enabled.value) {
            startClock()
        }
    }

    fun tick() {
        _time.value = ZonedDateTime.now()
    }

    fun setEnabled(value: Boolean) {
        _enabled.value = value
        prefs.edit().putBoolean("enabled", value).apply()
        val context = getApplication<Application>()
        if (value) {
            startClock()
        } else {
            AlarmScheduler.cancel(context)
        }
    }

    private fun startClock() {
        val context = getApplication<Application>()
        AlarmScheduler.scheduleNext(context)
        Announcer.speak(context, TimePhrase.bengali(ZonedDateTime.now()))
    }
}
