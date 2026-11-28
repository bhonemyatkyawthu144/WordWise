package com.example.wordwise.di

import androidx.room.Room
import com.example.wordwise.data.RetrofitClient
import com.example.wordwise.data.local.WordWiseDatabase
import com.example.wordwise.data.repository.WordRepository
import com.example.wordwise.viewmodel.WordViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        RetrofitClient.dictionaryApiService
    }

    single {
        WordRepository(get())
    }

    single {
        Room.databaseBuilder(
            get(),
            WordWiseDatabase::class.java,
            "wordwise_database"
        ).build()
    }

    single {
        get<WordWiseDatabase>().quizResultDao()
    }

    viewModel {
        WordViewModel(
            get(),
            get()
        )
    }
}