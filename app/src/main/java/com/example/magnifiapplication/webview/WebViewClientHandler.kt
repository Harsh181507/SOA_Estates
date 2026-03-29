package com.example.magnifiapplication.webview

import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.webkit.*
import androidx.browser.customtabs.CustomTabsIntent

class WebViewClientHandler(
    val onPageStarted: () -> Unit,
    val onPageFinished: () -> Unit,
    val onError: () -> Unit
) : WebViewClient() {

    override fun shouldOverrideUrlLoading(
        view: WebView?,
        request: WebResourceRequest?
    ): Boolean {

        val url = request?.url.toString()

        // ✅ Handle Google / OAuth login (ALL cases)
        if (
            url.contains("accounts.google.com") ||
            url.contains("google.com/accounts") ||
            url.contains("oauth") ||
            url.contains("signin")
        ) {
            view?.context?.let { context ->
                val customTabsIntent = CustomTabsIntent.Builder().build()
                customTabsIntent.launchUrl(context, Uri.parse(url))
            }
            return true
        }

        // ✅ Open external links outside app
        if (!url.contains("magnifi.space")) {
            view?.context?.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(url))
            )
            return true
        }

        // ✅ Load inside WebView
        return false
    }

    override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
        onPageStarted()
    }

    override fun onPageFinished(view: WebView?, url: String?) {
        onPageFinished()
    }

    override fun onReceivedError(
        view: WebView?,
        request: WebResourceRequest?,
        error: WebResourceError?
    ) {
        // Only show error for main page
        if (request?.isForMainFrame == true) {
            onError()
        }
    }
}