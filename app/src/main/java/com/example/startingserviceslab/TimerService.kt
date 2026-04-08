package com.example.startingserviceslab

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TimerService: Service() {
    private val scope = CoroutineScope(Job() + Dispatchers.IO)

    companion object {
        const val START_VALUE = "startValue"
    }

    override fun onBind(p0: Intent?): IBinder? {
        return p0 as IBinder
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val startTime = intent?.getIntExtra(START_VALUE, -1) ?: -1
        if (startTime < 0) {
            stopSelf(startId)
            return START_NOT_STICKY
        }
        runTimer(startTime)

        return super.onStartCommand(intent, flags, startId)
    }

    fun runTimer (startTime: Int) {

        scope.launch {
            for (i in startTime downTo 0) {
                Log.d("Countdown Service: ", i.toString())
                delay(100)
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}