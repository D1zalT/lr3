package com.tkachenko.recipes.navigation

/** Маршрути навігації між трьома екранами. */
sealed class Screen(val route: String) {
    data object RecipesList : Screen("recipes")

    data object Details : Screen("details/{recipeId}") {
        fun createRoute(recipeId: Int) = "details/$recipeId"
    }

    /** recipeId = -1 - новий рецепт, інакше - редагування існуючого. */
    data object AddRecipe : Screen("add?recipeId={recipeId}") {
        fun createRoute(recipeId: Int = -1) = "add?recipeId=$recipeId"
    }
}
