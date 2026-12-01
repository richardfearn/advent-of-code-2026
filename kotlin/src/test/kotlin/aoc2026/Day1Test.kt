package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day1Test {

    @Nested
    inner class Part1 {

        @Test
        fun test_with_example() {
            val lines = Utils.resourceLines("/day1/part_1_example.txt")
            assertThat(Day1.part1(lines)).isEqualTo(186276)
        }

        @Test
        fun test_with_input() {
            val lines = Utils.fileLines("inputs/day1.txt")
            assertThat(Day1.part1(lines)).isEqualTo(136963232)
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_example() {
            val lines = Utils.resourceLines("/day1/part_1_example.txt")
            assertThat(Day1.part2(lines)).isEqualTo(193050)
        }

        @Test
        fun test_with_input() {
            val lines = Utils.fileLines("inputs/day1.txt")
            assertThat(Day1.part2(lines)).isEqualTo(482478000)
        }
    }
}
