package com.navegadordavid
import android.app.*
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
class NavegadorService : Service() {
    companion object { var logListener: ((String)->Unit)? = null }
    override fun onBind(i: Intent?): IBinder? = null
    override fun onCreate() {
        super.onCreate()
        val ch = NotificationChannel("navegador", "Navegador David", NotificationManager.IMPORTANCE_LOW)
        getSystemService(NotificationManager::class.java).createNotificationChannel(ch)
        val notif = NotificationCompat.Builder(this, "navegador")
            .setContentTitle("Navegador David 🟢")
            .setContentText("Sigue vivo en segundo plano")
            .setSmallIcon(android.R.drawable.stat_sys_upload_done)
            .setOngoing(true).build()
        startForeground(1, notif)
        logListener?.invoke("🟢 Servicio en segundo plano activo - Aunque cierres la app sigue viva")
    }
    override fun onStartCommand(i: Intent?, f: Int, s: Int): Int { return START_STICKY }
}
