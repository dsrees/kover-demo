package com.github.dsrees.koverdemo

import app.cash.sqldelight.db.SqlDriver
import org.koin.dsl.module

fun startKoinTest() {
    KoinDemo.start(
        appModule =
            module {
                factory<SqlDriver> { testSqlDriver() }
            },
    )
}
