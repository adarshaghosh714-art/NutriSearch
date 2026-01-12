package com.example.nutrisearch.apiServices

import retrofit2.Call
import com.example.nutrisearch.Models.Food
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService{
    @GET("api/food/Search")
    fun searchFood(
        @Query("query") foodName: String,
    ): Call<List<Food>>
}