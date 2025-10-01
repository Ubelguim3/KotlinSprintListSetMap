fun task2() {
    val receipt = mutableListOf("Яйцо", "Молоко", "Масло")
    println("В рецепте есть базовые ингредиенты: ")
    receipt.forEach {
        println(it)
    }
    println("Желаете добавить еще?")
    val userText = readln()
    when {
        userText.equals("да", ignoreCase = true) -> println("Какой ингредиент вы хотите добавить?")
        else -> return
    }
    val userIngredient = readln()
    receipt.add(userIngredient)
    println("Теперь в рецепте есть следующие ингредиенты:")
    receipt.forEach {
        println(it)
    }
}

fun main() {
    task2()
}