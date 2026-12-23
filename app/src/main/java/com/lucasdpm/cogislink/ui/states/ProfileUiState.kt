package com.lucasdpm.cogislink.ui.states

import com.lucasdpm.cogislink.data.model.UserStats
import com.lucasdpm.cogislink.domain.model.UserRankingResult

sealed interface ProfileUiState {
    object Loading : ProfileUiState
    data class Success(
        val userId: String,
        val userName: String,
        val stats: UserStats,
        val ranking: UserRankingResult
    ) : ProfileUiState
    data class Error(val message: String) : ProfileUiState
}
