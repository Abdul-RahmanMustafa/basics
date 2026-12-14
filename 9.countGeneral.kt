fun countGeneral(arr: IntArray) {
    val numbers = arr.distinct()

    for (num in numbers) {
        var count = 0

        for (element in arr) {
            if (element == num) {
                count++
            }
        }

        println("$num->$count")
    }
}

fun main() {
    val numbers = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(numbers)
}