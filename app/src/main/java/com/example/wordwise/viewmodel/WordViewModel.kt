package com.example.wordwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordwise.data.local.QuizResult
import com.example.wordwise.data.local.QuizResultDao
import com.example.wordwise.data.model.WordResponse
import com.example.wordwise.data.repository.WordRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.wordwise.data.local.UserPreferences

class WordViewModel(
    private val repository: WordRepository,
    private val quizResultDao: QuizResultDao,
    private val userPreferences: UserPreferences
) : ViewModel() {

    var word: WordResponse? = null
        private set

    var isLoading: Boolean = false
        private set

    var errorMessage: String? = null
        private set

    fun loadWord(wordText: String) {
        viewModelScope.launch {

            isLoading = true
            errorMessage = null
            word = null

            try {
                word = repository.getWord(wordText)
            } catch (e: Exception) {
                errorMessage = e.message
                e.printStackTrace()
            }

            isLoading = false
        }
    }

    fun saveQuizResult(score: Int, totalQuestions: Int) {
        viewModelScope.launch {
            quizResultDao.insertResult(
                QuizResult(
                    score = score,
                    totalQuestions = totalQuestions
                )
            )
        }
    }
    var quizResults by mutableStateOf<List<QuizResult>>(emptyList())
        private set

    fun loadQuizResults() {
        viewModelScope.launch {
            quizResults = quizResultDao.getAllResults()
        }
    }

    fun saveQuestionCount(count: Int) {
        viewModelScope.launch {
            userPreferences.saveQuestionCount(count)
        }
    }

    fun loadQuestionCount(onLoaded: (Int) -> Unit) {
        viewModelScope.launch {
            onLoaded(userPreferences.getQuestionCount())
        }
    }
}