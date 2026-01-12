package com.example.nutrisearch.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nutrisearch.Models.Food
import kotlinx.coroutines.launch

class FoodViewModel : ViewModel() {

    private val repository = FoodRepository()

    private val _foods = MutableLiveData<List<Food>>()
    val foods: LiveData<List<Food>> = _foods

    fun searchFood(query: String) {
        viewModelScope.launch {
            try {
                _foods.value = repository.searchFood(query)
            } catch (e: Exception) {
                _foods.value = emptyList()
            }
        }
    }
}
