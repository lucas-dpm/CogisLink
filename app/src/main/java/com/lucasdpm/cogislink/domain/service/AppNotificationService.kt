package com.lucasdpm.cogislink.domain.service

import androidx.compose.material3.SnackbarDuration
import com.lucasdpm.cogislink.ui.states.SnackbarMessage
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class AppNotificationService {
    private val _snackbarMessages = MutableSharedFlow<SnackbarMessage>()
    val snackbarMessages = _snackbarMessages.asSharedFlow()

    suspend fun showSnackbar(message: SnackbarMessage) {
        _snackbarMessages.emit(message)
    }

    suspend fun showSuccess(message: String) {
        showSnackbar(SnackbarMessage(message, type = com.lucasdpm.cogislink.ui.states.SnackbarType.SUCCESS))
    }

    suspend fun showError(message: String) {
        showSnackbar(SnackbarMessage(message, type = com.lucasdpm.cogislink.ui.states.SnackbarType.ERROR, duration = SnackbarDuration.Long))
    }

    suspend fun showWarning(message: String) {
        showSnackbar(SnackbarMessage(message, type = com.lucasdpm.cogislink.ui.states.SnackbarType.WARNING))
    }
}
