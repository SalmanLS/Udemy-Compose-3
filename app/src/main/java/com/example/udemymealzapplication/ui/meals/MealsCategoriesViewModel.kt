package com.example.udemymealzapplication.ui.meals

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.udemymealzapplication.model.MealsRepository
import com.example.udemymealzapplication.model.response.MealsReponses
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MealsCategoriesViewModel(private val repository: MealsRepository = MealsRepository.getInstance()) : ViewModel() {

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val meals = getMeals()
            mealsState.value = meals
        }
    }

    val mealsState: MutableState<List<MealsReponses>> = mutableStateOf(emptyList())
    suspend fun getMeals(): List<MealsReponses> {
        return repository.getMeals().categories
    }
}