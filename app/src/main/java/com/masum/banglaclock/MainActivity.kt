package com.masum.banglaclock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import java.time.format.DateTimeFormatter
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BanglaClockTheme {
                val vm: ClockViewModel = viewModel()
                ClockScreen(vm)
            }
        }
    }
}

@Composable
fun ClockScreen(vm: ClockViewModel) {
    val now by vm.time.collectAsState()
    val enabled by vm.enabled.collectAsState()

    LaunchedEffect(Unit) {
        while (true) {
            vm.tick()
            delay(1000)
        }
    }

    val timeFormat = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale("bn", "BD"))
    val dateFormat = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale("bn", "BD"))

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = now.format(timeFormat),
            fontSize = 54.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(text = now.format(dateFormat), fontSize = 18.sp)
        Text(text = TimePhrase.bengali(now), fontSize = 20.sp, modifier = Modifier.padding(top = 24.dp))

        Row(
            modifier = Modifier.padding(top = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "প্রতি ১৫ মিনিটে সময় বলবে", fontSize = 16.sp)
            Switch(checked = enabled, onCheckedChange = vm::setEnabled)
        }

        Text(
            text = if (enabled) "চালু আছে" else "বন্ধ আছে",
            modifier = Modifier.padding(top = 8.dp),
            color = MaterialTheme.colorScheme.secondary
        )
    }
}
