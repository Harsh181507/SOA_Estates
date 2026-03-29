package com.example.magnifiapplication.webview

import android.webkit.WebChromeClient
import android.webkit.WebView

class WebChromeHandler : WebChromeClient() {
    override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
    }
}