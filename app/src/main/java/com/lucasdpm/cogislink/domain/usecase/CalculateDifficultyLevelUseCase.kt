package com.lucasdpm.cogislink.domain.usecase

import com.lucasdpm.cogislink.data.model.Flashcard
import com.lucasdpm.cogislink.domain.model.DifficultyLevel

class CalculateDifficultyLevelUseCase {

    operator fun invoke(flashcards: List<Flashcard>): DifficultyLevel{
        if (flashcards.isEmpty()) return DifficultyLevel.EASY
        return DifficultyLevel.fromAverage(flashcards.map{it.difficulty.weight}.average().toFloat())
    }
}