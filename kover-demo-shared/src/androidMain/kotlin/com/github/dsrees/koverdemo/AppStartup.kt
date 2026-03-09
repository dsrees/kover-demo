package com.github.dsrees.koverdemo

import android.content.Context
import app.cash.sqldelight.async.coroutines.synchronous
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import org.koin.dsl.module

/**
 * Utility function for starting any code inside of the shared space.
 */
object AppStartup {
    fun start(context: Context) {
        KoinDemo.start(
            appModule =
                module {
                    single { context }
                    factory<SqlDriver> {
                        AndroidSqliteDriver(
                            schema = KoverDemoDatabase.Companion.Schema.synchronous(),
                            context = context,
                            name = "kover-demo.db",
                        )
                    }
                },
        )
    }
}
