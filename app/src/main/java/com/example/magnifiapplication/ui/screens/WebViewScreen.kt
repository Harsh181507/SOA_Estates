package com.example.magnifiapplication.ui.screens

import android.app.Activity
import android.webkit.CookieManager
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.swiperefresh.*
import com.example.magnifiapplication.ui.components.Loader
import com.example.magnifiapplication.webview.WebChromeHandler
import com.example.magnifiapplication.webview.WebViewClientHandler
import androidx.compose.material3.Scaffold
import com.example.magnifiapplication.ui.components.ErrorScreen
import com.example.magnifiapplication.ui.components.TopBar

@Composable
fun WebViewScreen() {

    val context = LocalContext.current

    var isLoading by remember { mutableStateOf(true) }
    var isOffline by remember { mutableStateOf(false) }

    val swipeRefreshState = rememberSwipeRefreshState(isRefreshing = isLoading)

    var webView: WebView? by remember { mutableStateOf(null) }

    BackHandler {
        webView?.let {
            if (it.canGoBack()) it.goBack()
            else (context as Activity).finish()
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                onRefresh = { webView?.reload() }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            SwipeRefresh(
                state = swipeRefreshState,
                onRefresh = { webView?.reload() }
            ) {

                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = {
                        WebView(context).apply {

                            webView = this

                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.databaseEnabled = true
                            settings.loadWithOverviewMode = true
                            settings.useWideViewPort = true
                            settings.displayZoomControls = false
                            settings.builtInZoomControls = false
                            settings.cacheMode = WebSettings.LOAD_DEFAULT

                            // ✅ FIXED COOKIE HANDLING
                            CookieManager.getInstance().setAcceptCookie(true)
                            CookieManager.getInstance()
                                .setAcceptThirdPartyCookies(this, true)

                            webViewClient = WebViewClientHandler(
                                onPageStarted = {
                                    isLoading = true
                                    isOffline = false
                                },
                                onPageFinished = {
                                    isLoading = false
                                },
                                onError = {
                                    isLoading = false
                                    isOffline = true
                                }
                            )

                            webChromeClient = WebChromeHandler()

                            loadUrl("https://magnifi.space/")
                        }
                    }
                )
            }

            // ✅ Smooth Loader
            Loader(isVisible = isLoading)

            // ✅ Better Error UI
            if (isOffline) {
                ErrorScreen {
                    isOffline = false
                    webView?.reload()
                }
            }
        }
    }
}