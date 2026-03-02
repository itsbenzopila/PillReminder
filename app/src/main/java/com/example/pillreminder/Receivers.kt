package com.example.pillreminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        NotificationHelper.showNotification(
            context,
            "Время таблетки!",
            "Не забудьте принять таблетку в 20:00"
        )
        ReminderManager.scheduleReminder(context)
    }
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            if (ReminderManager.isReminderEnabled(context)) {
                ReminderManager.scheduleReminder(context)
            }
        }
    }
}