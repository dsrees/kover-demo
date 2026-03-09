package com.github.dsrees.koverdemo

import app.cash.sqldelight.async.coroutines.synchronous
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver

internal actual fun testSqlDriver(): SqlDriver =
    // Use an in-memory SqlDriver in commonTest when running on an Android/JVM target
    JdbcSqliteDriver(
        url = JdbcSqliteDriver.IN_MEMORY,
        schema = KoverDemoDatabase.Schema.synchronous(),
    )
