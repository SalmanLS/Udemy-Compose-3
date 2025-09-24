package com.example.udemymealzapplication.ui.detail

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.udemymealzapplication.model.MealsRepository
import com.example.udemymealzapplication.model.response.MealsReponses

class MealDetailViewModel(
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val repository: MealsRepository = MealsRepository.getInstance()
    var mealState = mutableStateOf<MealsReponses?>(null)

    init {
        val mealId = savedStateHandle.get<String>("meal_id") ?: ""

        mealState.value = repository.getMeal(mealId)
    }
}