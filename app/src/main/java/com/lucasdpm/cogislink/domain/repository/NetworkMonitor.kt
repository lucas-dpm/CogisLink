package com.lucasdpm.cogislink.domain.repository

interface NetworkMonitor {
    fun isOnline(): Boolean
    fun isWifiConnected(): Boolean
}
