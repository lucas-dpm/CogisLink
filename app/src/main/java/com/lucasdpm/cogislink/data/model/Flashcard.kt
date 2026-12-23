package com.lucasdpm.cogislink.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.PropertyName
import com.lucasdpm.cogislink.domain.model.FlashcardType
import com.lucasdpm.cogislink.domain.model.DifficultyLevel
import java.util.UUID

data class Flashcard(
    val id: String = UUID.randomUUID().toString(),
    val deckId: String = "", // Referência ao deck pai
    val question: String = "",
    val cardType: FlashcardType = FlashcardType.BASIC,
    val difficulty: DifficultyLevel = DifficultyLevel.EASY,
    var answerOptions: List<Answer> = emptyList(),
    val hints: List<String> = emptyList(),
    val lastUpdated: Long = System.currentTimeMillis(),
    @get:PropertyName("isSynced")
    @set:PropertyName("isSynced")
    var isSynced: Boolean = false,
    @get:PropertyName("isDeleted")
    @set:PropertyName("isDeleted")
    var isDeleted: Boolean = false,
    val deletedAt: Long? = null,
    val ttl: Timestamp? = null
)
