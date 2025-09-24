package com.example.udemymealzapplication.model

import com.example.udemymealzapplication.model.api.MealsWebService
import com.example.udemymealzapplication.model.response.MealsCategoriesResponse
import com.example.udemymealzapplication.model.response.MealsReponses

class MealsRepository(private val mealsWebService: MealsWebService = MealsWebService()) {

    private var cachedMeals = listOf<MealsReponses>()
    suspend fun getMeals(): MealsCategoriesResponse{
        val response = mealsWebService.getMeals()
        cachedMeals = response.categories
        return response
    }

    fun getMeal(id: String): MealsReponses? {
        return cachedMeals.firstOrNull {
            it.id == id
        }
    }

    companion object {
        @Volatile
        private var instance: MealsRepository? = null

        fun getInstance() = instance?: synchronized(this) {
            instance ?: MealsRepository().also { instance = it }
        }
    }
}