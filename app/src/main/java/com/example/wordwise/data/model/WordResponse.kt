package com.example.wordwise.data.model

import kotlinx.serialization.Serializable

@Serializable
data class WordResponse(
    val word: String,
    val phonetic: String? = null,
    val meanings: List<Meaning>
)

@Serializable
data class Meaning(
    val partOfSpeech: String? = null,
    val definitions: List<Definition>
)

@Serializable
data class Definition(
    val definition: String,
    val example: String? = null
)