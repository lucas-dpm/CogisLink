package com.lucasdpm.cogislink.domain.service

interface SyncManager {
    fun scheduleSync()
    fun scheduleQuickSync()
    suspend fun syncData()
}
