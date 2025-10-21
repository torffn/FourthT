package com.example.fourtht
import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

object NotificationT {
    const val CHANNEL_ID = "main_channel"
    private const val CHANNEL_NAME = "Service channel"



    fun ensureChannel(ctx: Context){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            if(nm.getNotificationChannel(CHANNEL_ID) == null){
                nm.createNotificationChannel(
                    NotificationChannel(
                        CHANNEL_ID,
                        CHANNEL_NAME,
                        NotificationManager.IMPORTANCE_LOW)) } } }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun show(ctx: Context, title: String, text: String, ongoind: Boolean = false) {
        ensureChannel(ctx)
        val notification = NotificationCompat.Builder(ctx, CHANNEL_ID).
            setSmallIcon(android.R.drawable.ic_dialog_info).
                setContentTitle(title).
                setContentText(text).
                setOngoing(ongoind).
                build()
        NotificationManagerCompat.from(ctx).notify(1001, notification)
    }


    fun cancel(ctx: Context){
        NotificationManagerCompat.from(ctx).cancel(1001)
    }
}