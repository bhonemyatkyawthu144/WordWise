package com.example.wordwise.di

import com.example.wordwise.data.RetrofitClient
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

    viewModel {
        WordViewModel(get())
    }
}