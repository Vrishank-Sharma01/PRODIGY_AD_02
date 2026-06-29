package com.aegrome.todolist.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

object NotificationHelper {

    fun scheduleNotification(
        context: Context,
        title: String,
        triggerTime: Long
    ) {

        val intent =
            Intent(
                context,
                TaskNotificationReceiver::class.java
            )

        intent.putExtra(
            "title",
            title
        )

        val pendingIntent =
            PendingIntent.getBroadcast(
                context,
                System.currentTimeMillis().toInt(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                        PendingIntent.FLAG_IMMUTABLE
            )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            pendingIntent
        )
    }
}