package com.github.dsrees.koverdemo

import app.cash.sqldelight.async.coroutines.synchronous
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import org.koin.dsl.module

/**
 * Utility function for starting any code inside of the shared space.
 */
object AppStartup {
    fun start() {
        KoinDemo.start(
            appModule =
                module {
                    factory<SqlDriver> {
                        NativeSqliteDriver(
                            schema = KoverDemoDatabase.Schema.synchronous(),
                            name = "kover-demo.db",
                        )
                    }
                },
        )
    }
}
