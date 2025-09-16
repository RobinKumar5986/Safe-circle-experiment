package com.kgJr.safecircle.ui_util.utilFunc

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.sqrt

class SensorDataManager(context: Context) : SensorEventListener {

    private val sensorManager: SensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private val _activityStatus = MutableStateFlow("Detecting activity...")
    val activityStatus: StateFlow<String> = _activityStatus.asStateFlow()

    private val STILL_THRESHOLD = 0.5f
    private val WALKING_THRESHOLD = 2.0f
    private val RUNNING_THRESHOLD = 5.0f

    private val alpha = 0.8f
    private var gravity = FloatArray(3)

    init {
        if (accelerometer == null) {
            _activityStatus.value = "Accelerometer not available."
        }
    }

    fun startListening() {
        accelerometer?.let { accel ->
            sensorManager.registerListener(this, accel, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    fun stopListening() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
            gravity[0] = alpha * gravity[0] + (1 - alpha) * event.values[0]
            gravity[1] = alpha * gravity[1] + (1 - alpha) * event.values[1]
            gravity[2] = alpha * gravity[2] + (1 - alpha) * event.values[2]

            val linearAccelerationX = event.values[0] - gravity[0]
            val linearAccelerationY = event.values[1] - gravity[1]
            val linearAccelerationZ = event.values[2] - gravity[2]

            val accelerationMagnitude = sqrt(
                (linearAccelerationX * linearAccelerationX +
                        linearAccelerationY * linearAccelerationY +
                        linearAccelerationZ * linearAccelerationZ).toDouble()
            ).toFloat()

            val currentActivity = when {
                accelerationMagnitude > RUNNING_THRESHOLD -> "Running"
                accelerationMagnitude > WALKING_THRESHOLD -> "Walking"
                accelerationMagnitude <= STILL_THRESHOLD -> "Still"
                else -> "Slight Movement"
            }
            _activityStatus.value = currentActivity
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}