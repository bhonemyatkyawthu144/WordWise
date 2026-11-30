package com.example.wordwise.data.local

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(
    name = "wordwise_settings"
)

class UserPreferences(
    private val context: Context
) {

    private val questionCountKey =
        intPreferencesKey("question_count")

    suspend fun saveQuestionCount(count: Int) {
        context.dataStore.edit { preferences ->
            preferences[questionCountKey] = count
        }
    }
    suspend fun getQuestionCount(): Int {
        return context.dataStore.data.first()[questionCountKey] ?: 10
    }
}