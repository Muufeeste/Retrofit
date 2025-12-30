package com.example.retrofit

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// This object holds the base URL for the Retrofit instance used in the application.
class RetrofitInstance {
    // The base URL for the JSONPlaceholder API.
    companion object {
        const val BASE_URL = "https://jsonplaceholder.typicode.com"
        // This function creates and returns a Retrofit instance configured with the base URL.
        //The GsonConverterFactory is used to convert JSON responses into Kotlin objects.
        fun getRetrofitInstance(): Retrofit {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
                .build()
        }
    }
}