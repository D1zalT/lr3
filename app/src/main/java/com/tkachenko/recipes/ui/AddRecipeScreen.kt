package com.tkachenko.recipes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.tkachenko.recipes.model.Difficulty
import com.tkachenko.recipes.model.Recipe
import com.tkachenko.recipes.viewmodel.RecipeViewModel

/**
 * Екран додавання (recipeId = -1) або редагування рецепту.
 */
@Composable
fun AddRecipeScreen(
    recipeId: Int,
    viewModel: RecipeViewModel,
    onSaved: () -> Unit,
    onCancel: () -> Unit
) {
    val existing = if (recipeId != -1) viewModel.getRecipe(recipeId) else null

    RecipeForm(
        initial = existing,
        onSave = { title, ingredients, instructions, time, difficulty ->
            if (existing == null) {
                viewModel.addRecipe(title, ingredients, instructions, time, difficulty)
            } else {
                viewModel.updateRecipe(
                    existing.copy(
                        title = title,
                        ingredients = ingredients,
                        instructions = instructions,
                        cookingTime = time,
                        difficulty = difficulty
                    )
                )
            }
            onSaved()
        },
        onCancel = onCancel
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeForm(
    initial: Recipe?,
    onSave: (String, String, String, Int, Difficulty) -> Unit,
    onCancel: () -> Unit
) {
    var title by rememberSaveable { mutableStateOf(initial?.title ?: "") }
    var ingredients by rememberSaveable { mutableStateOf(initial?.ingredients ?: "") }
    var instructions by rememberSaveable { mutableStateOf(initial?.instructions ?: "") }
    var time by rememberSaveable { mutableStateOf(initial?.cookingTime?.toString() ?: "") }
    var difficulty by rememberSaveable { mutableStateOf(initial?.difficulty ?: Difficulty.EASY) }

    val timeValue = time.toIntOrNull()
    val isValid = title.isNotBlank() && timeValue != null && timeValue > 0

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (initial == null) "Новий рецепт" else "Редагування") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Назва рецепту") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = ingredients,
                onValueChange = { ingredients = it },
                label = { Text("Інгредієнти") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Інструкції приготування") },
                minLines = 4,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = time,
                onValueChange = { value -> time = value.filter { it.isDigit() } },
                label = { Text("Час приготування, хв") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Text("Складність:")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Difficulty.entries.forEach { level ->
                    Row(
                        modifier = Modifier.selectable(
                            selected = difficulty == level,
                            onClick = { difficulty = level }
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = difficulty == level, onClick = { difficulty = level })
                        Text(level.label)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                    Text("Скасувати")
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = {
                        onSave(title.trim(), ingredients.trim(), instructions.trim(), timeValue ?: 0, difficulty)
                    },
                    enabled = isValid,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Зберегти")
                }
            }
        }
    }
}
