fun findRepeatedValuesUsingHashMap(value: Int, list: List<Int>): Int {
    val map = HashMap<Int, Int>()
    for (element in list) {
        map[element] = map.getOrDefault(element, 0) + 1
    }
    return if (!list.contains(value)) 0 else map.getValue(value)
}

fun main() {
    fun part1(input: List<String>): Int {
        val map = HashMap<Int, Int>()
        for (number in input.distinct()) {
            val count = findRepeatedValuesUsingHashMap(number.toInt(), input.map { it.toInt() })
            map[number.toInt()] = count
        }

        val sortedMap = map.toList()
            .sortedBy { (key, value) -> value }
            .toMap()

        val highestValues = sortedMap.keys.toList()
            .subList(sortedMap.size - 3, sortedMap.size)
        return highestValues.fold(1) { acc, n -> acc * n }
    }

    fun part2(input: List<String>): Int {
        val map = HashMap<Int, Int>()
        for (number in input.distinct()) {
            val count = findRepeatedValuesUsingHashMap(number.toInt(), input.map { it.toInt() })
            map[number.toInt()] = count
        }

        val sortedMap = map.toList()
            .sortedBy { (key, value) -> value }
            .toMap()

        val highestValues = sortedMap.keys.toList()
            .subList(0, 3)
        return highestValues.fold(1) { acc, n -> acc * n }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    check(part1(input) == 26547168)
    part2(input).println()
    check(part2(input) == 44242704)
}