package com.kgJr.safecircle.ui_util.services

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.location.Location
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.android.gms.location.LocationServices
import com.kgJr.safecircle.PreferenceHelper

class LocationUpdateService : Service() {

    companion object {
        private const val CHANNEL_ID = "activity_channel"
        private const val NOTIFICATION_ID = 101
        private const val TAG = "LocationUpdateService"
    }

    override fun onBind(intent: Intent?): IBinder? = null

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.POST_NOTIFICATIONS])
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "Service started")
        createNotificationChannel()

        val activityType = intent?.getStringExtra("activityType") ?: "Unknown"
        val initialNotification = createNotification(activityType, null).build()
        startForeground(NOTIFICATION_ID, initialNotification)

        fetchSingleLocation(activityType)

        return START_NOT_STICKY
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.POST_NOTIFICATIONS])
    private fun fetchSingleLocation(activityType: String) {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        try {
            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->
                    Log.d(TAG, "Location received: $location")
                    showNotification(activityType, location)
                    stopSelf()
                }
                .addOnFailureListener { exception ->
                    Log.e(TAG, "Failed to get location: ${exception.message}")
                    showNotification(activityType, null)
                    stopSelf()
                }
        } catch (e: SecurityException) {
            Log.e(TAG, "Missing location permission: ${e.message}")
            showNotification(activityType, null)
            stopSelf()
        }
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.POST_NOTIFICATIONS])
    private fun showNotification(activityType: String, location: Location?) {
        val locationText = location?.let {
            val previousLocation = PreferenceHelper.getSavedLocation(this)
            val currentLocation = "Lat: ${it.latitude}, Lng: ${it.longitude}"
            PreferenceHelper.saveLocation(this, it.latitude, it.longitude)
            "C: $currentLocation\nP: $previousLocation"
        } ?: run {
            val lastKnown = PreferenceHelper.getSavedLocation(this)
            "C: Location unavailable\nP: $lastKnown"
        }

        Log.d(TAG, "Showing notification: $locationText")

        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.btn_star)
            .setContentTitle("[SS] Activity Detected: $activityType")
            .setContentText(locationText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(locationText))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true)
            .build()

        startForeground(NOTIFICATION_ID, notification)
    }

    private fun createNotification(activityType: String, location: Location?): NotificationCompat.Builder {
        val locationText = location?.let {
            val previousLocation = PreferenceHelper.getSavedLocation(this)
            val currentLocation = "Lat: ${it.latitude}, Lng: ${it.longitude}"
            PreferenceHelper.saveLocation(this, it.latitude, it.longitude)
            "C: $currentLocation\nP: $previousLocation"
        } ?: "Fetching location..."

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.btn_star)
            .setContentTitle("[SS] Activity Detected: $activityType")
            .setContentText(locationText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(locationText))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Activity Recognition",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for user activity"
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
            Log.d(TAG, "Notification channel created")
        }
    }
}
