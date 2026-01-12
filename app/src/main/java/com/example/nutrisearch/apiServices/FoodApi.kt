package com.example.nutrisearch.apiServices

import com.example.nutrisearch.Models.FoodResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FoodApi {

    @GET("cgi/search.pl")
    suspend fun searchFood(
        @Query("search_terms") query: String,
        @Query("search_simple") simple: Int = 1,
        @Query("action") action: String = "process",
        @Query("json") json:Int = 1,
    ): FoodResponse
}