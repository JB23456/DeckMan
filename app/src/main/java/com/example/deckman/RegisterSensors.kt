package com.example.deckman

import android.hardware.Sensor
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

/** Registers available sensors while this screen is in a started activity. */
@Composable
fun RegisterSensors(
    manager: SensorManager,
    sensors: List<Sensor?>,
    listener: SensorEventListener
) {
    val owner = LocalLifecycleOwner.current
    DisposableEffect(manager, owner, sensors, listener) {
        var listening = false

        fun startListening() {
            if (listening) return
            sensors.filterNotNull().forEach { sensor ->
                if (manager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)) {
                    listening = true
                }
            }
        }

        fun stopListening() {
            if (listening) {
                manager.unregisterListener(listener)
                listening = false
            }
        }

        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> startListening()
                Lifecycle.Event.ON_STOP -> stopListening()
                else -> Unit
            }
        }
        owner.lifecycle.addObserver(observer)
        // The effect can enter after ON_START has already happened.
        if (owner.lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
            startListening()
        }
        onDispose {
            owner.lifecycle.removeObserver(observer)
            stopListening()
        }
    }
}
