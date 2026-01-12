package com.example.nutrisearch.Models

import com.google.gson.annotations.SerializedName


data class FoodResponse(
    @SerializedName("products")
    val products: List<Product>
)

data class Product(
    @SerializedName("product_name")
    val productName: String?,
    @SerializedName("image_front_url")
    val imageUrl: String?,
    @SerializedName("nutriments")
    val nutriments: Nutriments
)

data class Nutriments(
    @SerializedName("energy-kcal_100g")
    val calories: Double?,
    @SerializedName("carbohydrates_100g")
    val carbs: Double?,
    @SerializedName("proteins_100g")
    val protein: Double?,
    @SerializedName("fat_100g")
    val fat: Double?
)
