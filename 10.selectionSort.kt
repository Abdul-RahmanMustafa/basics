fun selectionSort(arr: IntArray) {
    for (i in arr.indices) {
        var minIndex = i

        for (j in i + 1 until arr.size) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j
            }
        }

        val temp = arr[i]
        arr[i] = arr[minIndex]
        arr[minIndex] = temp
    }

    println(arr.contentToString())
}

fun main() {
    val numbers = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(numbers)
}