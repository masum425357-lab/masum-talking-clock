package com.masum.banglaclock

import java.time.ZonedDateTime

object TimePhrase {
    private val hourWords = mapOf(
        1 to "এক", 2 to "দুই", 3 to "তিন", 4 to "চার", 5 to "পাঁচ", 6 to "ছয়",
        7 to "সাত", 8 to "আট", 9 to "নয়", 10 to "দশ", 11 to "এগারো", 12 to "বারো"
    )

    private val minuteWords = mapOf(
        0 to "",
        15 to "পনেরো মিনিট",
        30 to "ত্রিশ মিনিট",
        45 to "পঁয়তাল্লিশ মিনিট"
    )

    fun bengali(moment: ZonedDateTime): String {
        val hour24 = moment.hour
        val hour12 = if (hour24 % 12 == 0) 12 else hour24 % 12
        val period = when (hour24) {
            in 4..5 -> "ভোর"
            in 6..11 -> "সকাল"
            in 12..15 -> "দুপুর"
            in 16..17 -> "বিকাল"
            in 18..19 -> "সন্ধ্যা"
            else -> "রাত"
        }
        val hour = hourWords.getValue(hour12)
        val minute = moment.minute

        return if (minute == 0) {
            "এখন $period ${hour}টা বাজে"
        } else {
            val minuteText = minuteWords[minute] ?: "$minute মিনিট"
            "এখন $period ${hour}টা $minuteText"
        }
    }

    fun nextQuarter(now: ZonedDateTime): ZonedDateTime {
        val base = now.withSecond(0).withNano(0)
        val nextMinute = ((base.minute / 15) + 1) * 15
        return if (nextMinute >= 60) {
            base.plusHours(1).withMinute(0)
        } else {
            base.withMinute(nextMinute)
        }
    }
}
