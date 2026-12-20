package com.masum.banglaclock

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF006A60),
    secondary = Color(0xFF4A635F)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF80D5C8),
    secondary = Color(0xFFB2CCC6)
)

@Composable
fun BanglaClockTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}
