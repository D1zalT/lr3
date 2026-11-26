package com.tkachenko.recipes.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tkachenko.recipes.ui.AddRecipeScreen
import com.tkachenko.recipes.ui.DetailsRecipeScreen
import com.tkachenko.recipes.ui.RecipesListScreen
import com.tkachenko.recipes.viewmodel.RecipeViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    // Одна спільна ViewModel для всіх екранів (рівень Activity)
    val recipeViewModel: RecipeViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.RecipesList.route) {

        composable(Screen.RecipesList.route) {
            RecipesListScreen(
                viewModel = recipeViewModel,
                onAddClick = { navController.navigate(Screen.AddRecipe.createRoute()) },
                onRecipeClick = { id -> navController.navigate(Screen.Details.createRoute(id)) }
            )
        }

        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: -1
            DetailsRecipeScreen(
                recipeId = recipeId,
                viewModel = recipeViewModel,
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate(Screen.AddRecipe.createRoute(id)) },
                onDeleted = {
                    navController.popBackStack(Screen.RecipesList.route, inclusive = false)
                }
            )
        }

        composable(
            route = Screen.AddRecipe.route,
            arguments = listOf(navArgument("recipeId") {
                type = NavType.IntType
                defaultValue = -1
            })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: -1
            AddRecipeScreen(
                recipeId = recipeId,
                viewModel = recipeViewModel,
                onSaved = {
                    // Після збереження повертаємось на Екран 1
                    navController.popBackStack(Screen.RecipesList.route, inclusive = false)
                },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}
