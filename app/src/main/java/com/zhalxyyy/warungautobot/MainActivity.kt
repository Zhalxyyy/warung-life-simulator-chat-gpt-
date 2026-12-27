package com.zhalxyyy.warungautobot

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(0xFF151515.toInt())
        }
        fun label(text: String, size: Float = 16f) = TextView(this).apply {
            this.text = text; textSize = size; setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 12, 0, 12)
        }
        root.addView(label("WARUNG AUTO BOT", 24f))
        root.addView(label("Prototype Android • tanpa pengelolaan stok"))
        root.addView(label("1. Aktifkan layanan aksesibilitas.\n2. Izinkan tampil di atas aplikasi lain.\n3. Buka game, lalu gunakan tombol melayang."))
        val accessibility = Button(this).apply {
            text = "Buka Pengaturan Aksesibilitas"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        root.addView(accessibility, match())
        val overlay = Button(this).apply {
            text = "Izinkan & Tampilkan Floating Bot"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                } else startService(Intent(this@MainActivity, FloatingOverlayService::class.java))
            }
        }
        root.addView(overlay, match())
        root.addView(label("Catatan: game mungkin menggambar UI sebagai kanvas khusus. Jika teks game tidak tersedia untuk Accessibility, diperlukan modul tangkapan layar/OCR sebelum auto-click dapat dibuat akurat.", 13f))
        setContentView(root)
    }
    private fun match() = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = 12 }
}
