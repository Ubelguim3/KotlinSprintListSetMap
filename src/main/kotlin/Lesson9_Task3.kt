fun task3() {
    val receipt: MutableList<Int> = mutableListOf(2, 50, 15)
    println("Сколько порций омлета Вы бы хотели приготовить?")
    val userPortion = readln().toInt()
    val userReceipt = receipt.map {
        it * userPortion
    }
    val portionText = when(userPortion){
        1 -> "порция"
        2, 3, 4 -> "порции"
        else -> "порций"
    }
    println("На $userPortion $portionText вам понадобится: Яиц – ${userReceipt[0]}, " +
            "молока – ${userReceipt[1]} , сливочного масла – ${userReceipt[2]} ")
}

fun main() {
    task3()
}