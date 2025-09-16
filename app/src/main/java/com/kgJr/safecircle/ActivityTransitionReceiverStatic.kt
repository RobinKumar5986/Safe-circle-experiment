package com.kgJr.safecircle

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.ActivityRecognitionResult
import com.google.android.gms.location.DetectedActivity
import com.kgJr.safecircle.ui_util.services.LocationUpdateService

class ActivityTransitionReceiverStatic : BroadcastReceiver() {

    @RequiresApi(Build.VERSION_CODES.O)
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.POST_NOTIFICATIONS])
    override fun onReceive(context: Context, intent: Intent) {
        Log.d("ActivityReceiver", "Broadcast received")
        if (ActivityRecognitionResult.hasResult(intent)) {
            val result = ActivityRecognitionResult.extractResult(intent)
            val activity = result!!.mostProbableActivity

            val type = getActivityType(activity.type)
            val confidence = activity.confidence
            Log.d("ActivityReceiver", "Detected activity: $type with confidence: $confidence")

            // Start the foreground service
            val serviceIntent = Intent(context, LocationUpdateService::class.java).apply {
                putExtra("activityType", type)
            }
            try {
                context.startForegroundService(serviceIntent)
                Log.d("ActivityReceiver", "Started LocationUpdateService")
            } catch (e: Exception) {
                Log.e("ActivityReceiver", "Failed to start service: ${e.message}")
            }
        } else {
            Log.d("ActivityReceiver", "No ActivityRecognitionResult in intent")
        }
    }

    private fun getActivityType(type: Int): String {
        return when (type) {
            DetectedActivity.STILL -> "Still"
            DetectedActivity.WALKING -> "Walking"
            DetectedActivity.RUNNING -> "Running"
            DetectedActivity.IN_VEHICLE -> "In Vehicle"
            DetectedActivity.ON_BICYCLE -> "On Bicycle"
            DetectedActivity.ON_FOOT -> "On Foot"
            DetectedActivity.TILTING -> "Tilting"
            DetectedActivity.UNKNOWN -> "Unknown"
            else -> "Other"
        }
    }
}