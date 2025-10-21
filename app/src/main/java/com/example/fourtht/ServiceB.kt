package com.example.fourtht

import android.app.Service
import android.content.ComponentName
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ServiceB: Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    @Volatile
    private var started = false

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId:Int): Int{
        if(!started){
            started = true

            NotificationT.show(this, title = "ServiceB running", text = "ServiceA starts in 40 sec", ongoind = true)

            scope.launch{
                delay(70000)
                Log.i("ServiceB", "ServiceB running")
                val targetPkg = "com.example.thirdt"
                val targetCls = "com.example.thirdt.MainActivity"
                val explicit = Intent().apply {
                    component = ComponentName(targetPkg, targetCls)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                startActivity(explicit)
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