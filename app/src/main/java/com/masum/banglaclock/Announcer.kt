package com.masum.banglaclock

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import java.util.Locale

object Announcer {
    private var deviceTts: TextToSpeech? = null

    fun speak(context: Context, text: String) {
        if (BuildConfig.API_BASE_URL.isNotBlank()) {
            CloudTtsClient.speak(context, text)
        } else {
            speakWithDevice(context, text)
        }
    }

    private fun speakWithDevice(context: Context, text: String) {
        val appContext = context.applicationContext
        val tts = deviceTts
        if (tts == null) {
            deviceTts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val ready = deviceTts ?: return@TextToSpeech
                    configureFemaleBengaliVoice(ready)
                    ready.speak(text, TextToSpeech.QUEUE_FLUSH, null, "bangla-clock")
                }
            }
        } else {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "bangla-clock")
        }
    }

    private fun configureFemaleBengaliVoice(tts: TextToSpeech) {
        val bengali = Locale("bn", "IN")
        val voice = femaleBengaliVoice(tts)

        if (voice != null) {
            tts.voice = voice
        } else if (tts.isLanguageAvailable(bengali) >= TextToSpeech.LANG_AVAILABLE) {
            tts.language = bengali
        }

        tts.setPitch(1.15f)
        tts.setSpeechRate(0.95f)
    }

    private fun femaleBengaliVoice(tts: TextToSpeech): Voice? {
        val voices = tts.voices ?: return null
        return voices
            .filter { it.locale.language == "bn" }
            .sortedByDescending { scoreFemale(it) }
            .firstOrNull { scoreFemale(it) > 0 }
    }

    private fun scoreFemale(voice: Voice): Int {
        var score = 0
        val name = voice.name.lowercase(Locale.ROOT)
        val features = voice.features?.map { it.lowercase(Locale.ROOT) } ?: emptyList()

        if (features.contains("female")) score += 6
        if (name.contains("female")) score += 6
        if (name.contains("f-") || name.contains("-f")) score += 2
        if (voice.locale.country.equals("IN", ignoreCase = true)) score += 1
        if (voice.quality >= Voice.QUALITY_HIGH) score += 1
        return score
    }
}
