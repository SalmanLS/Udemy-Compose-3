package com.example.udemymealzapplication.model.response

import com.google.gson.annotations.SerializedName

data class MealsCategoriesResponse(
    val categories: List<MealsReponses>
)

data class MealsReponses(
    @SerializedName("idCategory")
    val id: String,

    @SerializedName("strCategory")
    val name: String,

    @SerializedName("strCategoryThumb")
    val imageUrl:  String,

    @SerializedName("strCategoryDescription")
    val description: String
)