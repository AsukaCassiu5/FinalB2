package com.yuepeicheng.a202305100128.finalb2.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class Quote(val content: String, val author: String)

interface QuoteApi {
    @GET("random")
    suspend fun getRandomQuote(): Quote
}

object RetrofitInstance {
    val api: QuoteApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.quotable.io/") // 免费名言API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(QuoteApi::class.java)
    }
}