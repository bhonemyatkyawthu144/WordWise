package com.example.wordwise.data.repository

import com.example.wordwise.data.model.WordResponse
import com.example.wordwise.data.remote.DictionaryApiService

class WordRepository(
    private val apiService: DictionaryApiService
) {

    suspend fun getWord(word: String): WordResponse {
        return apiService.getWord(word).first()
    }
}