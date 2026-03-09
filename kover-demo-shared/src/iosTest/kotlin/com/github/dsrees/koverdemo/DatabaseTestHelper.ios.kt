package com.github.dsrees.koverdemo

import app.cash.sqldelight.async.coroutines.synchronous
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.inMemoryDriver

internal actual fun testSqlDriver(): SqlDriver =
    // Provides an in-memory SqlDriver for SqlDelight to use in commonTest when
    // running on an iOS target
    inMemoryDriver(
        schema = KoverDemoDatabase.Schema.synchronous(),
    )
