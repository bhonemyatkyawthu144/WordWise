package com.example.wordwise

import org.junit.Test
import org.junit.Assert.assertEquals

class QuizStatisticsTest {

    @Test
    fun calculateAccuracy_returnsCorrectPercentage() {
        val score = 4
        val totalQuestions = 5

        val accuracy = (score.toDouble() / totalQuestions) * 100

        assertEquals(80.0, accuracy, 0.01)
    }

    @Test
    fun calculateAccuracy_returns100PercentForPerfectScore() {
        val score = 5
        val totalQuestions = 5

        val accuracy = (score.toDouble() / totalQuestions) * 100

        assertEquals(100.0, accuracy, 0.01)
    }

    @Test
    fun calculateAccuracy_returns0PercentForZeroScore() {
        val score = 0
        val totalQuestions = 5

        val accuracy = (score.toDouble() / totalQuestions) * 100

        assertEquals(0.0, accuracy, 0.01)
    }

    @Test
    fun calculateAccuracy_returns50PercentForHalfScore() {
        val score = 5
        val totalQuestions = 10

        val accuracy = (score.toDouble() / totalQuestions) * 100

        assertEquals(50.0, accuracy, 0.01)
    }


}