val fixed = "roygbvroygbv"


fun main() {

    //roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv

//    A robot with program obbvb would travel a total distance of 16.
//    A robot with program roygbv would travel a total distance of 11.
//    A robot with program vbgyor would travel a total distance of 30.
//    A robot with program vvvvvv would travel a total distance of 35.

    fun part1(input: List<String>): Int {
        var distance = fixed.indexOf(input[0][0])

        input[0].substring(0).windowed(2).forEach {
            distance += distance(it[0], it[1])
        }
        return distance
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 16)
    check(part2(testInput) == 0)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    check(part1(input) == 3958)
//    part2(input).println()
//    check(part2(input) == 0)
}

fun distance(start: Char, end: Char): Int {
    if (end == start) {
        return 6
    } else {
        val startPos = fixed.indexOf(start)
        val endPos = fixed.indexOf(end, startPos)
        return endPos - startPos
    }
}
