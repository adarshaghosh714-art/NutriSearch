package com.example.nutrisearch.data

import com.example.nutrisearch.Models.Food
import com.example.nutrisearch.apiServices.RetrofitClient

class FoodRepository {

    suspend fun searchFood(query: String): List<Food> {
        val response = RetrofitClient.api.searchFood(query)

        return response.products.map {
            Food(
                name = it.productName ?: "Unknown",
                calories = it.nutriments.calories ?: 0.0,
                carbs = it.nutriments.carbs ?: 0.0,
                protein = it.nutriments.protein ?: 0.0,
                fat = it.nutriments.fat ?: 0.0,
                imageUrl = it.imageUrl ?: ""
            )
        }
    }
}
