package com.lucasdpm.cogislink.ui.states

import com.lucasdpm.cogislink.data.model.StudyContext

data class SettingsUiState(
    val contexts: List<StudyContext> = emptyList(),
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false
)
