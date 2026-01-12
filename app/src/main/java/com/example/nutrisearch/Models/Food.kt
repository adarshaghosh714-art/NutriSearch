package com.example.nutrisearch.Models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Food(
    val name: String,
    val calories: Double,
    val carbs: Double,
    val protein: Double,
    val fat: Double,
    val imageUrl: String
) : Parcelable
