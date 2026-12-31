package com.swap.so2

import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.*
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.JavascriptInterface

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private lateinit var web: WebView

    override fun onBind(i: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val type = if (Build.VERSION.SDK_INT >= 26)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else WindowManager.LayoutParams.TYPE_PHONE

        web = WebView(this)
        web.setBackgroundColor(0)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(Bridge(), "Android")
        web.loadUrl("file:///android_asset/index.html")

        val lp = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )
        wm.addView(web, lp)

        Native.init()

        val ch = NotificationChannel("so2", "SO2", NotificationManager.IMPORTANCE_LOW)
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(ch)
        val n = Notification.Builder(this, "so2")
            .setContentTitle("SO2 overlay").setSmallIcon(android.R.drawable.ic_menu_info_details).build()
        startForeground(1, n)
    }

    inner class Bridge {
        @JavascriptInterface fun setConfig(k: String, v: Float) {
            when (k) {
                "esp" -> Native.setEsp(v > 0.5f)
                "aim" -> Native.setAim(v > 0.5f)
                "speed" -> Native.setSpeed(v)
            }
        }
        @JavascriptInterface fun getBoxes(): FloatArray = Native.getBoxes()
    }

    override fun onDestroy() {
        super.onDestroy()
        Native.stop()
        if (::web.isInitialized) wm.removeView(web)
    }
}
