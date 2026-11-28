package com.example.wordwise.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface QuizResultDao {

    @Insert
    suspend fun insertResult(result: QuizResult)

    @Query("SELECT * FROM QuizResult ORDER BY date DESC")
    suspend fun getAllResults(): List<QuizResult>
}