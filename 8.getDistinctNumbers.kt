fun getDistinctNumbers(arr: IntArray) {
    val distinctNumbers = arr.distinct()

    println("The number of distinct numbers is ${distinctNumbers.size}")
    print("The distinct numbers are: ")

    for (num in distinctNumbers) {
        print("$num ")
    }
}

fun main() {
    val numbers = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(numbers)
}