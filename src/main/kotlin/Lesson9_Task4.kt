fun task4() {
    println("Введите список ингредиентов состоящих из 5 позиций:")
    val userText = readln()
    val receipt = userText.split(", ")
    if (receipt.size != 5) {
        println("Рецепт должен строго состоять из 5 позиций")
    }
    val sortedReceipt = receipt.sorted()
    println("Вот итоговый список ингредиентов:")
    sortedReceipt.forEach {
        println(it)
    }
}

fun main() {
    task4()
}