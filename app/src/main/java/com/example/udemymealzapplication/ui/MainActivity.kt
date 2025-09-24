package com.example.udemymealzapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.udemymealzapplication.ui.detail.MealDetailScreen
import com.example.udemymealzapplication.ui.detail.MealDetailViewModel
import com.example.udemymealzapplication.ui.meals.MealsCategoriesScreen
import com.example.udemymealzapplication.ui.theme.UdemyMealzApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UdemyMealzApplicationTheme {
                MyApplication()
            }
        }
    }
}

@Composable
private fun MyApplication() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "dest_meal_list") {
        composable(route = "dest_meal_list") {
            MealsCategoriesScreen(){mealId ->
                navController.navigate("dest_meal_details/$mealId")
            }
        }
        composable(route = "dest_meal_details/{meal_id}", arguments = listOf(navArgument("meal_id") {
            type = NavType.StringType
        })) {
            val viewModel: MealDetailViewModel = viewModel()
            MealDetailScreen(meal = viewModel.mealState.value)
        }
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UdemyMealzApplicationTheme {
        MealsCategoriesScreen({})
    }
}