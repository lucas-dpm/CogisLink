package com.lucasdpm.cogislink.domain.service

import com.lucasdpm.cogislink.data.model.StudyContext

interface GeofenceManager {
    suspend fun addGeofence(context: StudyContext)
    suspend fun removeGeofence(contextId: String)
    suspend fun removeAllGeofences()
}
