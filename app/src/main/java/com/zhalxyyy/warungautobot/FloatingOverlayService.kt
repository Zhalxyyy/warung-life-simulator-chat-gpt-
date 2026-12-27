package com.zhalxyyy.warungautobot

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class FloatingOverlayService : Service() {
    private lateinit var wm: WindowManager
    private var bubble: Button? = null
    private var panel: LinearLayout? = null
    private var running = false

    override fun onCreate() {
        super.onCreate(); wm = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }
    private fun params(width: Int, height: Int) = WindowManager.LayoutParams(
        width, height, WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
        PixelFormat.TRANSLUCENT
    ).apply { gravity = Gravity.TOP or Gravity.END; x = 18; y = 180 }

    private fun showBubble() {
        if (bubble != null) return
        bubble = Button(this).apply {
            text = "BOT"; textSize = 12f; setOnClickListener { togglePanel() }
        }
        wm.addView(bubble, params(72, 56))
    }
    private fun togglePanel() {
        if (panel != null) { wm.removeView(panel); panel = null; return }
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding(18, 14, 18, 14)
            setBackgroundColor(0xEE202020.toInt())
        }
        box.addView(TextView(this).apply { text = "WARUNG AUTO BOT"; textSize = 16f; setTextColor(-1) })
        val status = TextView(this).apply { text = if (running) "Status: berjalan" else "Status: berhenti"; setTextColor(-1); setPadding(0, 12, 0, 12) }
        box.addView(status)
        box.addView(Button(this).apply {
            text = if (running) "STOP BOT" else "START BOT"
            setOnClickListener {
                running = !running
                BotAccessibilityService.isBotRunning = running
                status.text = if (running) "Status: berjalan" else "Status: berhenti"
                text = if (running) "STOP BOT" else "START BOT"
                BotAccessibilityService.addLog(if (running) "Bot dimulai" else "Bot dihentikan")
            }
        })
        box.addView(Button(this).apply { text = "Tutup panel"; setOnClickListener { togglePanel() } })
        box.addView(TextView(this).apply { text = "Log terbaru tersedia di notifikasi/logcat pada versi awal."; setTextColor(0xFFCCCCCC.toInt()); textSize = 11f })
        panel = box; wm.addView(box, params(260, WindowManager.LayoutParams.WRAP_CONTENT))
    }
    override fun onDestroy() {
        bubble?.let { wm.removeView(it) }; panel?.let { wm.removeView(it) }
        bubble = null; panel = null; super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
