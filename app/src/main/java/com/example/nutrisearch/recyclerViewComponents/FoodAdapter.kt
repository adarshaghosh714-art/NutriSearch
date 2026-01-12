package com.example.nutrisearch.recyclerViewComponents

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nutrisearch.Models.Food
import com.example.nutrisearch.R


class FoodAdapter(
    private val onItemClick: (Food) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    private var foodList: List<Food> = emptyList()


    inner class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val foodImage: ImageView = itemView.findViewById(R.id.imgFood)
        val foodName: TextView = itemView.findViewById(R.id.tvFoodName)
        val foodCalories: TextView = itemView.findViewById(R.id.tvCalories)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }


    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foodList[position]

        holder.foodName.text = food.name
        holder.foodCalories.text = "${food.calories} kcal"

        Glide.with(holder.itemView.context)
            .load(food.imageUrl)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .centerCrop()
            .into(holder.foodImage)

        holder.itemView.setOnClickListener {
            onItemClick(food)
        }
    }


    override fun getItemCount(): Int = foodList.size


    fun submitList(list: List<Food>) {
        foodList = list
        notifyDataSetChanged()
    }
}
