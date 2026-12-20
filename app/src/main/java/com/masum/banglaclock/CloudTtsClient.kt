package com.masum.banglaclock

import android.content.Context
import android.media.MediaPlayer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

object CloudTtsClient {
    private val scope = CoroutineScope(Dispatchers.IO)
    private var player: MediaPlayer? = null

    fun speak(context: Context, text: String) {
        val appContext = context.applicationContext
        scope.launch {
            try {
                val url = URL("${BuildConfig.API_BASE_URL.trimEnd('/')}/api/speak")
                val connection = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json")
                    connectTimeout = 10_000
                    readTimeout = 20_000
                }
                val body = JSONObject().put("text", text).toString()
                connection.outputStream.use { it.write(body.toByteArray()) }

                if (connection.responseCode !in 200..299) return@launch

                val file = File(appContext.cacheDir, "clock-announcement.mp3")
                connection.inputStream.use { input -> file.outputStream().use { input.copyTo(it) } }

                player?.release()
                player = MediaPlayer().apply {
                    setDataSource(file.absolutePath)
                    setOnPreparedListener { it.start() }
                    prepareAsync()
                }
            } catch (_: Exception) {
            }
        }
    }
}
