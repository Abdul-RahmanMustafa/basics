fun assignGrades(arr: IntArray) {
    val bestScore = arr.max()

    for (i in arr.indices) {
        val grade = when {
            arr[i] >= bestScore - 10 -> "A"
            arr[i] >= bestScore - 20 -> "B"
            arr[i] >= bestScore - 30 -> "C"
            arr[i] >= bestScore - 40 -> "D"
            else -> "F"
        }

        println("Student ${i + 1} score is ${arr[i]} and grade is $grade")
    }
}

fun main() {
    val scores = intArrayOf(40, 55, 70, 58)
    assignGrades(scores)
}