package com.example.wordwise.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [QuizResult::class],
    version = 1,
    exportSchema = false
)
abstract class WordWiseDatabase : RoomDatabase() {

    abstract fun quizResultDao(): QuizResultDao
}