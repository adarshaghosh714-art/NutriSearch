package com.example.nutrisearch

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.nutrisearch.Models.Food

class FoodDetailActivity : AppCompatActivity() {

    private lateinit var imgFood: ImageView
    private lateinit var tvFoodTitle: TextView
    private lateinit var tvCalories: TextView
    private lateinit var tvProtein: TextView
    private lateinit var tvCarbs: TextView
    private lateinit var tvFat: TextView
    private lateinit var tvFiber: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_details)

        imgFood = findViewById(R.id.imgFood)
        tvFoodTitle = findViewById(R.id.tvFoodTitle)
        tvCalories = findViewById(R.id.tvCalories)
        tvProtein = findViewById(R.id.tvProtein)
        tvCarbs = findViewById(R.id.tvCarbs)
        tvFat = findViewById(R.id.tvFat)
        tvFiber = findViewById(R.id.tvFiber)


        val food = intent.getParcelableExtra<Food>("food")


        if (food != null) {

            tvFoodTitle.text = food.name
            tvCalories.text = "Calories: ${food.calories} kcal"
            tvProtein.text = "Protein: ${food.protein} g"
            tvCarbs.text = "Carbohydrates: ${food.carbs} g"
            tvFat.text = "Fat: ${food.fat} g"



            Glide.with(this)
                .load(food.imageUrl)
                .placeholder(R.drawable.ic_food_placeholder)
                .error(R.drawable.ic_food_placeholder)
                .into(imgFood)
        }
    }
}
