package com.lucasdpm.cogislink.data.service

import android.content.Context
import androidx.work.*
import com.lucasdpm.cogislink.domain.service.SyncManager
import java.util.concurrent.TimeUnit

class AndroidSyncManager(private val context: Context) : SyncManager {

    override fun scheduleSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(6, TimeUnit.HOURS)
            .setConstraints(constraints)
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "CogisLinkSync",
            ExistingPeriodicWorkPolicy.KEEP,
            syncRequest
        )
    }

    override fun scheduleQuickSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = OneTimeWorkRequestBuilder<SyncWorker>()
            .setConstraints(constraints)
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "CogisLinkQuickSync",
            ExistingWorkPolicy.REPLACE,
            syncRequest
        )
    }

    override suspend fun syncData() {
        // Implementação manual se necessário, ou apenas dispara o worker
        scheduleQuickSync()
    }
}
