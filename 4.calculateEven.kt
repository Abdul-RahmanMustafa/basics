fun calculateEven(arr: IntArray): Int {
    return arr.filter { it % 2 == 0 }.sum()
}

fun main() {
    val arr = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(arr))
}