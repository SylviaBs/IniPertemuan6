package com.learn.inipertemuan6.repository

import com.learn.inipertemuan6.model.Quote
import com.google.firebase.appdistribution.gradle.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class QuoteRepository {

    val QuoteApiUrl = "https://dummyjson.com/"

    private val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(QuoteApiUrl)
            .addConverterFactory(
                GsonConverterFactory.create())
            .build().create(ApiService::class.java)
    }

    suspend fun getRandomQuote(): Quote {
        return api.getRandomQuote()
    }
}