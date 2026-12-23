package com.lucasdpm.cogislink

import android.app.Application
import com.lucasdpm.cogislink.di.appModule
import com.lucasdpm.cogislink.domain.service.SyncManager
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CogisLinkApplication : Application() {
    
    private val syncManager: SyncManager by inject()

    override fun onCreate() {
        super.onCreate()

        startKoin {
            // Log Koin into Android logger
            androidLogger()
            // Reference Android context
            androidContext(this@CogisLinkApplication)
            // Load modules
            modules(appModule)
        }

        syncManager.scheduleSync()
    }
}
