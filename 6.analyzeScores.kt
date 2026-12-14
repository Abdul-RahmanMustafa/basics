fun analyzeScores(arr: IntArray) {
    val average = arr.average()

    var above = 0
    var below = 0
    var equal = 0

    for (score in arr) {
        when {
            score > average -> above++
            score < average -> below++
            else -> equal++
        }
    }

    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    analyzeScores(scores)
}