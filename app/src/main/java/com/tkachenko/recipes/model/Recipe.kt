package com.tkachenko.recipes.model

/** Рейтинг складності рецепту. */
enum class Difficulty(val label: String) {
    EASY("Легко"),
    MEDIUM("Середньо"),
    HARD("Складно")
}

/** Основна сутність варіанту 5 - рецепт. */
data class Recipe(
    val id: Int,
    val title: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,          // хвилини
    val difficulty: Difficulty
)
