package com.example.fourtht

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class ServiceA: Service() {

    private val scope = CoroutineScope(SupervisorJob()+ Dispatchers.Default)
    private var started = false

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if(!started){
            started = true
            scope.launch {
                Log.i("ServiceA", "Starting ServiceB")
                delay(5000)
                startService(Intent(this@ServiceA, ServiceB::class.java))
                stopSelf()
            }
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}