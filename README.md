# ЛР3. Мої рецепти - навігація (варіант 5)

Android-додаток на Jetpack Compose з трьома екранами і Navigation Compose:

1. `RecipesListScreen` - список рецептів (назва + час), кнопка «+»
2. `AddRecipeScreen` - додавання / редагування рецепту (назва, інгредієнти, інструкції, час, складність)
3. `DetailsRecipeScreen` - деталі рецепту, маршрут `details/{recipeId}`, кнопки «Редагувати», «Видалити», «Назад»

Дані зберігаються у `RecipeViewModel` (List у `StateFlow`).

Виконав: Ткаченко Д.А., гр. УП-241
