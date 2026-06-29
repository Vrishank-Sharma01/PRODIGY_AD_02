package com.aegrome.todolist.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.aegrome.todolist.R

class TaskNotificationReceiver :
    BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        android.widget.Toast.makeText(
            context,
            "Receiver Triggered",
            android.widget.Toast.LENGTH_LONG
        ).show()

        val title =
            intent.getStringExtra("title")
                ?: "Task Reminder"

        val manager =
            context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        val channelId =
            "task_channel"

        val channel =
            NotificationChannel(
                channelId,
                "Task Reminders",
                NotificationManager.IMPORTANCE_HIGH
            )

        manager.createNotificationChannel(
            channel
        )

        val notification =
            NotificationCompat.Builder(
                context,
                channelId
            )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_info
                )
                .setContentTitle(
                    "Reminder"
                )
                .setContentText(
                    title
                )
                .setAutoCancel(true)
                .build()

        manager.notify(
            System.currentTimeMillis()
                .toInt(),
            notification
        )
    }
}