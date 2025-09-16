package com.kgJr.safecircle.ui_util.utilFunc

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.ActivityRecognitionResult
import com.google.android.gms.location.DetectedActivity

class ActivityTransitionsReceiver : BroadcastReceiver() {

    // Using your package name in the TAG for easy identification in logs
    private val TAG = "ActivityReceiver: com.kgJr.safecircle"
    private val CHANNEL_ID = "activity_notification_channel"
    private val CHANNEL_NAME = "Activity Notifications"
    private val NOTIFICATION_ID = 123 // A unique ID for your notification

    override fun onReceive(context: Context, intent: Intent) {
        // Log the received intent action for debugging
        Log.d(TAG, "Received broadcast with action: ${intent.action}")

        // Ensure this is the intent we're expecting from Activity Recognition
        if (intent.action == "com.kgJr.safecircle.ACTIVITY_TRANSITION_EVENT") {
            if (ActivityRecognitionResult.hasResult(intent)) {
                val result = ActivityRecognitionResult.extractResult(intent)
                result?.let {
                    // Get the most probable activity from the result
                    val mostProbableActivity = it.probableActivities.maxByOrNull { activity -> activity.confidence }

                    mostProbableActivity?.let { activity ->
                        val activityName = toActivityString(activity.type)
                        val confidence = activity.confidence

                        Log.d(TAG, "Detected activity: $activityName with confidence $confidence%")

                        // Only show notification for relevant activities and if confidence is high
                        if (confidence > 75) { // You can adjust this confidence threshold
                            when (activity.type) {
                                DetectedActivity.WALKING,
                                DetectedActivity.RUNNING,
                                DetectedActivity.IN_VEHICLE,
                                DetectedActivity.ON_BICYCLE,
                                DetectedActivity.ON_FOOT,
                                DetectedActivity.STILL -> {
                                    showNotification(context, "Activity: $activityName")
                                }
                                else -> {
                                    Log.d(TAG, "Activity not chosen for notification: $activityName (Confidence: $confidence%)")
                                }
                            }
                        }
                    }
                }
            } else {
                Log.e(TAG, "Activity recognition result not found in intent for action: ${intent.action}")
            }
        } else {
            Log.e(TAG, "Received unexpected intent action: ${intent.action}")
        }
    }

    private fun showNotification(context: Context, message: String) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Create notification channel (required for Android 8.0/API 26 and above)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT // You can use IMPORTANCE_HIGH for more prominent notifications
            ).apply {
                description = "Notifications for detected physical activities."
            }
            notificationManager.createNotificationChannel(channel)
        }

        // Build the notification
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_notification_overlay) // **IMPORTANT: Replace with your app's actual icon**
            .setContentTitle("Physical Activity Detected")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT) // Matches channel importance
            .setAutoCancel(true) // Dismiss notification when tapped
            .setCategory(NotificationCompat.CATEGORY_STATUS) // Helps categorize notifications

        notificationManager.notify(NOTIFICATION_ID, builder.build())
    }

    // Helper function to convert DetectedActivity integer type to a readable string
    private fun toActivityString(activityType: Int): String {
        return when (activityType) {
            DetectedActivity.IN_VEHICLE -> "In Vehicle"
            DetectedActivity.ON_BICYCLE -> "On Bicycle"
            DetectedActivity.ON_FOOT -> "On Foot"
            DetectedActivity.RUNNING -> "Running"
            DetectedActivity.STILL -> "Still"
            DetectedActivity.TILTING -> "Tilting"
            DetectedActivity.WALKING -> "Walking"
            DetectedActivity.UNKNOWN -> "Unknown"
            else -> "Unidentifiable"
        }
    }
}