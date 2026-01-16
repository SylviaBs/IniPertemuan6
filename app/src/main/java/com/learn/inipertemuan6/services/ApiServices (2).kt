package com.learn.inipertemuan6.services

import com.learn.inipertemuan6.model.Quote
import retrofit2.http.GET

interface ApiService {
    @GET("quotes/random")
    suspend fun getRandomQuote(): Quote
}