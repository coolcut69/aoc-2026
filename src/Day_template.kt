
fun main() {
    val name = "Day"

    fun part1(input: List<String>): Int {
        return 0
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    val testInput = readInput("${name}_test")
    check(part1(testInput) == 0)
    check(part2(testInput) == 0)

    val input = readInput(name)
    part1(input).println()
    check(part1(input) == 0)
    part2(input).println()
    check(part2(input) == 0)
}

