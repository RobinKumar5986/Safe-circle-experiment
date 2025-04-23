package com.kgJr.safecircle.ui_util.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.kgJr.safecircle.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class LogService: Service() {
    private var serviceJob = Job()
    companion object {
        private const val NOTIFICATION_CHANNEL_ID = "baseId:"
        private const val NOTIFICATION_ID = 1
        private  var id = 0
    }

    override fun onBind(intent: Intent?): IBinder? {
        Log.d("LoggerService" , "onBind")
        return null
    }

    override fun onCreate() {
        super.onCreate()
        Log.d("LoggerService" , "onCreate")
        createNotificationChannel()

    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("LoggerService" , "onStartCommand")
        val notification = notificationBuilder(id = id)
        startForeground(NOTIFICATION_ID, notification)

        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        when(intent?.action){
            ServiceState.START.toString() -> {
                CoroutineScope(Dispatchers.Default + serviceJob).launch {
                    while (isActive) {
                        Log.d("LoggerService", "ServiceState: START")
                        val updatedNotification = notificationBuilder(id)
                        notificationManager.notify(NOTIFICATION_ID, updatedNotification)
                        id++
                        delay(3000)
                    }
                }
            }
            ServiceState.STOP.toString() -> {
                Log.d("LoggerService", "ServiceState: STOP")
                stopSelf()
            }
        }
        return START_STICKY
    }


    override fun onDestroy() {
        super.onDestroy()
        Log.d("LoggerService" , "onDestroy")
        serviceJob.cancel()
    }

    fun notificationBuilder(id: Int): Notification {
        val notification = NotificationCompat.Builder(applicationContext, NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Notification test")
            .setContentText("notification no:${id}")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        return notification
    }
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                NOTIFICATION_CHANNEL_ID,
                "Log Service Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }

}

enum class ServiceState{
    START,
    STOP,
    HALT
}