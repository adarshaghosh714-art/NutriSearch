package com.example.nutrisearch



import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nutrisearch.data.FoodViewModel
import com.example.nutrisearch.recyclerViewComponents.FoodAdapter


class MainActivity : AppCompatActivity() {

    private val viewModel: FoodViewModel by viewModels()
    private lateinit var foodAdapter: FoodAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val searchEditText = findViewById<EditText>(R.id.etSearch)
        val searchButton = findViewById<Button>(R.id.btnSearch)


        foodAdapter = FoodAdapter { selectedFood ->
            val intent = Intent(this, FoodDetailActivity::class.java)
            intent.putExtra("food", selectedFood)
            startActivity(intent)
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = foodAdapter
            setHasFixedSize(true)
        }


        viewModel.foods.observe(this) { foodList ->
            foodAdapter.submitList(foodList)
        }


        searchButton.setOnClickListener {
            val query = searchEditText.text.toString().trim()
            if (query.isNotEmpty()) {
                viewModel.searchFood(query)
            }
        }
    }
}
