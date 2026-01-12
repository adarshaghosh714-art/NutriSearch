package com.example.nutrisearch

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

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

        imgFood=findViewById(R.id.imgFood)
        tvFoodTitle=findViewById(R.id.tvFoodTitle)
        tvCalories=findViewById(R.id.tvCalories)
        tvProtein=findViewById(R.id.tvProtein)
        tvCarbs=findViewById(R.id.tvCarbs)
        tvFat=findViewById(R.id.tvFat)
        tvFiber=findViewById(R.id.tvFiber)

        tvFoodTitle.text = "Apple (Raw)"
        tvCalories.text = "Calories: 52 kcal"
        tvProtein.text = "Protein: 0.3 g"
        tvCarbs.text = "Carbohydrates: 14 g"
        tvFat.text = "Fat: 0.2 g"

        val imageUrl ="https://your-api-server.com/images/apple.jpg"

        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_food_placeholder)
            .error(R.drawable.ic_food_placeholder)
            .into(imgFood)
        }
    }
