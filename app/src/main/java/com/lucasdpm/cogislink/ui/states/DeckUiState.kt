package com.lucasdpm.cogislink.ui.states

import com.lucasdpm.cogislink.data.model.Deck
import com.lucasdpm.cogislink.data.model.FlashcardWithStats

data class DeckUiState(
    val userId: String? = null,
    val deckId: String? = null,
    val currentDeck: Deck? = null,
    val flashcards: List<FlashcardWithStats> = emptyList(),
    val filteredFlashcards: List<FlashcardWithStats> = emptyList(),
    val isDeckEmpty: Boolean = true,
    val searchInput: String = "",
    val isMenuExpanded: Boolean = false,
    val isAddFlashcardDialogOpen: Boolean = false,
    val isDeleteDeckDialogOpen: Boolean = false,
    val isLoading: Boolean = false,
    val showCriticalErrorDialog: Boolean = false,
    val isDeleting: Boolean = false,
    val isShowingAll: Boolean = false,
    val errorMessage: String? = null
)
