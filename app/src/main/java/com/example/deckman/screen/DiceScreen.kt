package com.example.deckman.screen

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.SystemClock
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.example.deckman.RegisterSensors
import com.example.deckman.R
import com.example.deckman.viewmodel.CardViewModel
import kotlinx.coroutines.delay
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.random.Random
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun DiceScreen(model: CardViewModel) {
    var roll by rememberSaveable { mutableStateOf(1) }
    var result by rememberSaveable { mutableStateOf(1) }
    var shakeCount by remember { mutableIntStateOf(0) }
    var processedShakeCount by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    val sensorManager = remember(context) {
        context.getSystemService(SensorManager::class.java)
    }
    val accelerometer = remember(sensorManager) {
        listOf(sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER))
    }
    val rolling = remember { AtomicBoolean(false) }
    val sensorListener = remember(sensorManager) {
        var lastX: Float? = null
        var lastY: Float? = null
        var lastZ: Float? = null
        var lastShakeAt = 0L

        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]
                val previousX = lastX
                val previousY = lastY
                val previousZ = lastZ
                lastX = x
                lastY = y
                lastZ = z

                if (previousX == null || previousY == null || previousZ == null) return

                val deltaX = x - previousX
                val deltaY = y - previousY
                val deltaZ = z - previousZ
                val shakeMagnitude = kotlin.math.sqrt(
                    deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ
                )
                val now = SystemClock.elapsedRealtime()
                if (
                    shakeMagnitude >= 16f &&
                    now - lastShakeAt >= 800L &&
                    rolling.compareAndSet(false, true)
                ) {
                    lastShakeAt = now
                    shakeCount++
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }
    }
    val lifecycleOwner = LocalLifecycleOwner.current

    if (sensorManager != null) {
        RegisterSensors(
            manager = sensorManager,
            sensors = accelerometer,
            listener = sensorListener
        )
    }

    LaunchedEffect(shakeCount, lifecycleOwner) {
        if (shakeCount == 0) return@LaunchedEffect

        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            if (processedShakeCount != shakeCount) {
                processedShakeCount = shakeCount
                try {
                    repeat(25) {
                        roll = Random.nextInt(1, 7)
                        delay(100)
                    }
                } finally {
                    rolling.set(false)
                    result = roll
                }
            }
        }
    }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Dice", style = MaterialTheme.typography.headlineSmall)
        Text("Dice Roller", style = MaterialTheme.typography.headlineMedium)
        Text("For first turns and game changing effects", style = MaterialTheme.typography.headlineSmall)

        Card(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(
                if (accelerometer.firstOrNull() != null) "SHAKE TO ROLL !!!"
                else "Accelerometer unavailable",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(6.dp)
            )

            Image(
                painter = painterResource(id = when (roll) {
                    1 -> R.drawable.roll_1
                    2 -> R.drawable.roll_2
                    3 -> R.drawable.roll_3
                    4 -> R.drawable.roll_4
                    5 -> R.drawable.roll_5
                    else -> R.drawable.roll_6
                }),
                contentDescription = "Dice Roll",
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp)
            )
            Text(
                "You rolled a $result",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(6.dp)
            )
            Text(
                "Ready for your next move?",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(6.dp)
            )
        }
    }
}