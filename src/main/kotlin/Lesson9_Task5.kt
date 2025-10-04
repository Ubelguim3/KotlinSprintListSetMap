fun task5() {
    val receipt = mutableListOf<String>()
    println("Введите по отдельности 5 неповторяющихся ингредиентов для рецепта:")
    var count = 0
    while(count < 5) {
        val input = readln().trim()
        if (receipt.contains(input) == false) {
            receipt.add(input)
        count += 1
    }
        else
            println("Введён повторяющийся ингредент.")

    }
    receipt.sort()
    if (receipt.isNotEmpty()) {
        receipt[0] = receipt[0].replaceFirstChar {it.uppercase() }
    }

    val result = receipt.joinToString(", ")
    println(result)
}

fun main() {
    task5()
}