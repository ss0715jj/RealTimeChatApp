package com.jinyou.realtimechat

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class RtcApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        setupTimber()
    }

    private fun setupTimber() {
        if (BuildConfig.DEBUG) {
            Timber.plant(DebugTree())
        }
    }

    private companion object {
        private class DebugTree : Timber.DebugTree() {
            override fun createStackElementTag(element: StackTraceElement): String {
                return "%s_%s".format(super.createStackElementTag(element), element.lineNumber)
            }
        }
    }
}