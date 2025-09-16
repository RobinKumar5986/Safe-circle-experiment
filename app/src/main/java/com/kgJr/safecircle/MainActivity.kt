package com.kgJr.safecircle

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.ActivityRecognition
import com.google.android.gms.location.ActivityRecognitionClient
import com.kgJr.safecircle.ui_util.navgraph.Graphs
import com.kgJr.safecircle.ui_util.theme.SafeCircleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var activityRecognitionClient: ActivityRecognitionClient

    @RequiresPermission(Manifest.permission.ACTIVITY_RECOGNITION)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//         Create notification channel for activity updates
        createNotificationChannel()
//         Initialize the client
        activityRecognitionClient = ActivityRecognition.getClient(this)

//         Create intent to handle activity updates
        val intent = Intent(this, ActivityTransitionReceiverStatic::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )

//         Request activity updates every 3 seconds
        activityRecognitionClient.requestActivityUpdates(3000, pendingIntent)
            .addOnSuccessListener {
                Log.d("MainActivity", "Activity updates requested successfully")
            }
            .addOnFailureListener {
                Log.e("MainActivity", "Failed to request activity updates", it)
            }

        // Set the content view
        setContent {
            SafeCircleTheme {
                Graphs(destination = "SplashScreen")
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "activity_channel"
            val channelName = "Activity Recognition"
            val channelDescription = "Notifications for user activity"
            val importance = NotificationManager.IMPORTANCE_HIGH

            val channel = NotificationChannel(channelId, channelName, importance).apply {
                description = channelDescription
            }
            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
