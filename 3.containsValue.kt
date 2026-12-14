fun containsValue(arr: IntArray, target: Int) {
    if (target in arr) {
        println("Yes")
    } else {
        println("No")
    }
}

fun main() {
    val arr = intArrayOf(8, 0, 1, 5)
    val target = 1
    containsValue(arr, target)
}