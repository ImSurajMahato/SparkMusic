package com.pearlspark.sparkmusic.ui

import com.pearlspark.sparkmusic.settings.AppSettings
import com.pearlspark.sparkmusic.settings.SettingsStore
import com.pearlspark.sparkmusic.settings.flow

/** The user's chosen download-location folder uri (`file://` on desktop, SAF `content://` on Android), or
 *  null when unset — the headless download service's `downloadFolder` provider. */
fun SettingsStore.downloadLocationFolder(): String? =
    flow(AppSettings.downloadLocation).value.takeIf { it.isNotBlank() }
