package com.seedsoftengine.medmotors

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSURLRequest
import platform.Foundation.NSURL
import platform.WebKit.*
import platform.darwin.NSObject

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun WebViewScreen(url: String) {
    UIKitView(
        modifier = Modifier.fillMaxSize(),
        factory = {
            val config = WKWebViewConfiguration().apply {
                allowsInlineMediaPlayback = true
                mediaTypesRequiringUserActionForPlayback = WKAudiovisualMediaTypeNone
                preferences.javaScriptEnabled = true

                // Enable persistent data storage (localStorage, cookies, etc.)
                websiteDataStore = WKWebsiteDataStore.defaultDataStore()
            }

            WKWebView(frame = kotlinx.cinterop.cValue { }, configuration = config).apply {
                allowsBackForwardNavigationGestures = true
                scrollView.bounces = true
                customUserAgent = "${customUserAgent ?: ""} MEDMotorsApp/1.0"

                val nsUrl = NSURL(string = url)
                val request = NSURLRequest(uRL = nsUrl)
                loadRequest(request)
            }
        }
    )
}
