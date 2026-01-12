package com.example.nutrisearch.recyclerViewComponents

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nutrisearch.R

class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    val foodImage: ImageView = itemView.findViewById(R.id.imgFood)
    val foodName: TextView = itemView.findViewById(R.id.tvFoodName)
    val calories: TextView = itemView.findViewById(R.id.tvCalories)
}
