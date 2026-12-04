package com.pearlspark.sparkmusic.mediascanner

import app.cash.sqldelight.db.SqlDriver
import com.pearlspark.sparkmusic.mediastore.mediaStoreJdbcDriver

internal actual fun newTestDriver(): SqlDriver = mediaStoreJdbcDriver(":memory:")
