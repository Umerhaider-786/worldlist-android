package com.example.final_umer_haider.network

import com.example.final_umer_haider.model.WordResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface DictionaryApi {
    @GET("entries/en/{word}")
    suspend fun getWordDefinition(@Path("word") word: String): List<WordResponse>
}

object DictionaryApiInstance {
    private const val BASE_URL = "https://api.dictionaryapi.dev/api/v2/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService: DictionaryApi by lazy {
        retrofit.create(DictionaryApi::class.java)
    }
}