package com.github.dsrees.koverdemo

import app.cash.sqldelight.db.SqlDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module
import kotlin.coroutines.CoroutineContext

internal object KoinDemo {
    fun start(appModule: Module) {
        startKoin {
            modules(
                appModule,
                domainModule,
            )
        }
    }

    private val domainModule =
        module {
            single {
                val driver = get<SqlDriver>()
                KoverDemoDatabase.Companion(
                    driver = driver,
                )
            }

            factory<CoroutineContext> { Dispatchers.IO }
            factoryOf(::PlayerDao)
        }
}
