package com.github.dsrees.koverdemo

import android.app.Application
import com.github.dsrees.koverdemo.AppStartup

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppStartup.start(context = applicationContext)
    }
}
