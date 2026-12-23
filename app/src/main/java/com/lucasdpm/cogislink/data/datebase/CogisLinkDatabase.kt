package com.lucasdpm.cogislink.data.datebase

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lucasdpm.cogislink.data.datebase.dao.DeckDao
import com.lucasdpm.cogislink.data.datebase.dao.FlashcardDao
import com.lucasdpm.cogislink.data.datebase.dao.FlashcardStatsDao
import com.lucasdpm.cogislink.data.datebase.dao.StudyContextDao
import com.lucasdpm.cogislink.data.datebase.dao.UserDao
import com.lucasdpm.cogislink.data.datebase.dao.UserStatsDao
import com.lucasdpm.cogislink.data.datebase.entities.DeckContextJoinEntity
import com.lucasdpm.cogislink.data.datebase.entities.DeckEntity
import com.lucasdpm.cogislink.data.datebase.entities.FlashcardEntity
import com.lucasdpm.cogislink.data.datebase.entities.FlashcardStatsEntity
import com.lucasdpm.cogislink.data.datebase.entities.StudyContextEntity
import com.lucasdpm.cogislink.data.datebase.entities.UserEntity
import com.lucasdpm.cogislink.data.datebase.entities.UserStatsEntity

@Database(
    entities = [
        UserEntity::class,
        UserStatsEntity::class,
        DeckEntity::class,
        FlashcardEntity::class,
        FlashcardStatsEntity::class,
        StudyContextEntity::class,
        DeckContextJoinEntity::class
    ],
    version = 10
)
@TypeConverters(Converters::class)
abstract class CogisLinkDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun userStatsDao(): UserStatsDao
    abstract fun deckDao(): DeckDao
    abstract fun flashcardDao(): FlashcardDao
    abstract fun flashcardStatsDao(): FlashcardStatsDao
    abstract fun studyContextDao(): StudyContextDao
}
