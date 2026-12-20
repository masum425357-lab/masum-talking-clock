package com.masum.talkingclock

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var timeText: TextView
    private lateinit var dateText: TextView
    private lateinit var phraseText: TextView
    private lateinit var statusText: TextView
    private lateinit var speakSwitch: Switch

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speakingEnabled = true
    private var lastQuarter: String? = null

    private val handler = Handler(Looper.getMainLooper())
    private val ticker = object : Runnable {
        override fun run() {
            updateClock()
            handler.postDelayed(this, 1000L)
        }
    }

    private val bengaliDigits = mapOf(
        '0' to '০', '1' to '১', '2' to '২', '3' to '৩', '4' to '৪',
        '5' to '৫', '6' to '৬', '7' to '৭', '8' to '৮', '9' to '৯'
    )

    private val hours = mapOf(
        1 to "এক", 2 to "দুই", 3 to "তিন", 4 to "চার", 5 to "পাঁচ", 6 to "ছয়",
        7 to "সাত", 8 to "আট", 9 to "নয়", 10 to "দশ", 11 to "এগারো", 12 to "বারো"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        timeText = findViewById(R.id.timeText)
        dateText = findViewById(R.id.dateText)
        phraseText = findViewById(R.id.phraseText)
        statusText = findViewById(R.id.statusText)
        speakSwitch = findViewById(R.id.speakSwitch)

        tts = TextToSpeech(this, this)

        speakSwitch.setOnCheckedChangeListener { _, isChecked ->
            speakingEnabled = isChecked
            statusText.text = if (isChecked) "চালু আছে" else "বন্ধ আছে"
            if (isChecked) speak(phraseText.text.toString())
        }

        handler.post(ticker)
    }

    private fun updateClock() {
        val now = Calendar.getInstance()
        val timeFormat = SimpleDateFormat("hh:mm:ss a", Locale.US)
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.US)

        timeText.text = toBengali(timeFormat.format(now.time))
        dateText.text = toBengali(dateFormat.format(now.time))
        phraseText.text = bengaliTime(now)

        val quarter = String.format(Locale.US, "%02d:%02d",
            now.get(Calendar.HOUR_OF_DAY), (now.get(Calendar.MINUTE) / 15) * 15)

        if (speakingEnabled && now.get(Calendar.MINUTE) % 15 == 0 && quarter != lastQuarter) {
            lastQuarter = quarter
            speak(phraseText.text.toString())
        }
    }

    private fun bengaliTime(now: Calendar): String {
        val h24 = now.get(Calendar.HOUR_OF_DAY)
        val h12 = if (h24 % 12 == 0) 12 else h24 % 12
        val minute = now.get(Calendar.MINUTE)

        val period = when (h24) {
            in 4..5 -> "ভোর"
            in 6..11 -> "সকাল"
            in 12..15 -> "দুপুর"
            in 16..17 -> "বিকাল"
            in 18..19 -> "সন্ধ্যা"
            else -> "রাত"
        }

        return if (minute == 0) {
            "এখন $period ${hours[h12]}টা বাজে"
        } else {
            val minuteText = when (minute) {
                15 -> "পনেরো মিনিট"
                30 -> "ত্রিশ মিনিট"
                45 -> "পঁয়তাল্লিশ মিনিট"
                else -> "$minute মিনিট"
            }
            "এখন $period ${hours[h12]}টা $minuteText"
        }
    }

    private fun toBengali(input: String): String {
        val builder = StringBuilder()
        for (ch in input) {
            builder.append(bengaliDigits[ch] ?: ch)
        }
        return builder.toString()
    }

    private fun speak(text: String) {
        if (!ttsReady) return
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "clock-announcement")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("bn", "BD"))
            if (result == TextToSpeech.LANG_MISSING_DATA ||
                result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.getDefault())
            }
            tts?.setSpeechRate(0.92f)
            ttsReady = true
        }
    }

    override fun onDestroy() {
        handler.removeCallbacks(ticker)
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
