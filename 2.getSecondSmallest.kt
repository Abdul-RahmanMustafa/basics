fun getSecondSmallest(arr: IntArray): Int {
    return arr.distinct().sorted()[1]
}

fun main() {
    val arr = intArrayOf(1, 9, 0, 5, 4, 2)
    println(getSecondSmallest(arr))
}