package com.tkachenko.recipes.viewmodel

import androidx.lifecycle.ViewModel
import com.tkachenko.recipes.model.Difficulty
import com.tkachenko.recipes.model.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** ViewModel зберігає список рецептів у пам'яті (List). */
class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow(
        listOf(
            Recipe(
                id = 1,
                title = "Борщ український",
                ingredients = "Буряк, капуста, картопля, морква, цибуля, томатна паста, м'ясо",
                instructions = "Зварити бульйон, додати картоплю і капусту, потім засмажку з буряком. Варити 10 хв.",
                cookingTime = 120,
                difficulty = Difficulty.MEDIUM
            ),
            Recipe(
                id = 2,
                title = "Омлет",
                ingredients = "Яйця - 3 шт, молоко - 50 мл, сіль, масло",
                instructions = "Збити яйця з молоком і сіллю, вилити на розігріту сковороду, готувати під кришкою.",
                cookingTime = 10,
                difficulty = Difficulty.EASY
            ),
            Recipe(
                id = 3,
                title = "Вареники з картоплею",
                ingredients = "Борошно, вода, яйце, картопля, цибуля, олія",
                instructions = "Замісити тісто, приготувати начинку, зліпити вареники і зварити у підсоленій воді.",
                cookingTime = 90,
                difficulty = Difficulty.HARD
            )
        )
    )
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private var nextId = (_recipes.value.maxOfOrNull { it.id } ?: 0) + 1

    fun getRecipe(id: Int): Recipe? = _recipes.value.find { it.id == id }

    fun addRecipe(
        title: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: Difficulty
    ) {
        val recipe = Recipe(nextId++, title, ingredients, instructions, cookingTime, difficulty)
        _recipes.update { it + recipe }
    }

    fun updateRecipe(recipe: Recipe) {
        _recipes.update { list -> list.map { if (it.id == recipe.id) recipe else it } }
    }

    fun deleteRecipe(id: Int) {
        _recipes.update { list -> list.filterNot { it.id == id } }
    }
}
