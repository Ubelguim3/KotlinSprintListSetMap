fun receipt() {
    val recipe = listOf("Капуста", "Яйцо", "Тесто", "Зелень")
    println("В рецепте есть следующие ингредиенты:")
    recipe.forEach {
        println(it)
    }
}

fun main() {
    receipt()
}