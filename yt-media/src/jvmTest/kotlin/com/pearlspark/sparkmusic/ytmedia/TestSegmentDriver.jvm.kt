package com.pearlspark.sparkmusic.ytmedia

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.pearlspark.sparkmusic.ytmedia.db.SegmentDatabase
import java.util.Properties

internal actual fun testSegmentDriver(): SqlDriver =
    JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY, Properties(), SegmentDatabase.Schema)
