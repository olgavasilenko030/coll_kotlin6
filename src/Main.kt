
fun main() {
    println("Задача 1")
    val numbers = listOf(1, 2, 3, 2, 4, 3)

    val сopy = numbers.toMutableList()

    val unique = сopy.distinct()
    сopy.clear()
    сopy.addAll(unique)

    сopy.add(10)

    val result: List<Int> = сopy.toList()

    println(result)

    println("Задача 2")
    val words = listOf(
        "apple", "banana", "apple",
        "orange", "banana", "apple"
    )
    val (counts, duplicates) = estimation(words)

    println("Повтор: $counts")
    println("Дубликаты: $duplicates")

}
fun estimation(words: List<String>): Pair<Map<String, Int>, Set<String>> {
    val сounts = words.groupingBy { it }.eachCount()

    val duplicates = сounts
        .filterValues { it > 1 }
        .keys

    return Pair(сounts, duplicates)
}