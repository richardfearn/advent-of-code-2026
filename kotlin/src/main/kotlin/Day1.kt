package aoc2026

object Day1 {

    fun part1(lines: List<String>): Int =
        lines
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce(Int::times)

    fun part2(lines: List<String>): Int =
        lines
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce(Int::times)
}
