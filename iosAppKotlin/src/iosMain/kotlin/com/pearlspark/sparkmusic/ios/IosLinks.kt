package com.pearlspark.sparkmusic.ios

import com.pearlspark.sparkmusic.ui.IncomingLinks

/** A sparkmusic:// url the app was opened with (SwiftUI onOpenURL). */
fun iosOpenUrl(url: String) {
    IncomingLinks.open(url)
}
