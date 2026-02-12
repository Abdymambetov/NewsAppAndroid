package com.example.newsinshort.data.api
import com.example.newsinshort.data.entity.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query



interface ApiService {

    @GET("v2/top-headlines")
    suspend fun getNewsHeadline(
        @Query("country") country: String,
        @Query("apiKey") apiKey: String = "49dc9798882d46c3a04c51af340d70ef"

    ): Response<NewsResponse>
}

// https://newsapi.org/v2/top-headlines?country=us&apiKey=49dc9798882d46c3a04c51af340d70ef