package com.zhalxyyy.warungautobot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.util.Log

class BotAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!isBotRunning || event == null) return
        val root = rootInActiveWindow ?: return
        val found = mutableListOf<String>()
        collectVisibleText(root, found)
        if (found.isNotEmpty()) {
            val line = found.distinct().take(30).joinToString(" | ")
            addLog("UI: $line")
            // Tahap awal hanya mengenali teks. Klik otomatis sengaja belum diaktifkan
            // sampai struktur UI game diuji agar tidak salah memberikan item.
            if (found.any { it.contains("PESANAN", true) }) addLog("Panel pesanan terdeteksi")
        }
        root.recycle()
    }
    private fun collectVisibleText(node: AccessibilityNodeInfo, out: MutableList<String>) {
        node.text?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let(out::add)
        node.contentDescription?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let(out::add)
        for (i in 0 until node.childCount) node.getChild(i)?.let { child ->
            collectVisibleText(child, out); child.recycle()
        }
    }
    override fun onInterrupt() { addLog("Layanan aksesibilitas terputus") }
    companion object {
        @Volatile var isBotRunning = false
        fun addLog(message: String) { Log.i("WarungAutoBot", message) }
    }
}
