package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day5Test {

    companion object {
        const val EXAMPLE = "[9] [*9] [/2] [1->9] [oct] [bksp]"
    }

    @Nested
    inner class Part1 {

        @Test
        fun test_with_example() {
            assertThat(Day5.part1(EXAMPLE)).isEqualTo(4268)
        }

        @Test
        fun test_with_input() {
            val input = Utils.fileLine("inputs/day5.txt")
            assertThat(Day5.part1(input)).isEqualTo(22118)
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_example() {
            assertThat(Day5.part2(EXAMPLE)).isEqualTo(35332647)
        }

        @Test
        fun test_with_input() {
            val input = Utils.fileLine("inputs/day5.txt")
            assertThat(Day5.part2(input)).isEqualTo(43595896)
        }
    }
}
