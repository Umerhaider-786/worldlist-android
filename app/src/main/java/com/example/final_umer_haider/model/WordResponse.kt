package com.example.final_umer_haider.model

data class WordResponse(
    val meanings: List<Meaning>?
)

data class Meaning(
    val partOfSpeech: String?,
    val definitions: List<Definition>?
)

data class Definition(
    val definition: String?
)