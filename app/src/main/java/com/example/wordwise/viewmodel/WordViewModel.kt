package com.example.wordwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordwise.data.model.WordResponse
import com.example.wordwise.data.repository.WordRepository
import kotlinx.coroutines.launch

class WordViewModel(
    private val repository: WordRepository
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

            try {
                word = repository.getWord(wordText)
            } catch (e: Exception) {
                errorMessage = e.message
                e.printStackTrace()
            }

            isLoading = false
        }
    }
}