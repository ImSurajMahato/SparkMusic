package com.pearlspark.sparkmusic.desktop

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.pearlspark.sparkmusic.imageloader.ImageLoader
import com.pearlspark.sparkmusic.imageloader.defaultMemoryCacheBudget
import com.pearlspark.sparkmusic.imageloader.networkFetcher
import com.pearlspark.sparkmusic.ui.CatalogueScreen
import com.pearlspark.sparkmusic.ui.LocalImageLoader
import com.pearlspark.sparkmusic.ui.SparkMusicTheme
import kmphttp.KmpHttpClient
import kmphttp.create

/**
 * Standalone UI-component catalogue — `./gradlew :desktopApp:catalogue`. Boots NOTHING but a
 * window and a bare image loader (no engines, no media store), so the design-feedback
 * loop is seconds. Same screen is also inside the app (drawer → "UI catalogue").
 */
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "SparkMusic · UI catalogue",
        state = rememberWindowState(size = DpSize(460.dp, 940.dp)),
    ) {
        val loader = remember {
            ImageLoader(
                fetchers = listOf(networkFetcher(KmpHttpClient.create { })),
                logger = StdoutLogger(),
                memoryCacheBytes = defaultMemoryCacheBudget(),
            )
        }
        SparkMusicTheme {
            CompositionLocalProvider(LocalImageLoader provides loader) {
                CatalogueScreen()
            }
        }
    }
}
