package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day7Test {

    @Nested
    inner class Part1 {

        @Test
        fun test_with_example() {
            assertThat(Day7.part1(Utils.resourceLines("day7/part_1_example.txt"))).isEqualTo("10185,13797")
        }

        @Test
        fun test_with_input() {
            assertThat(Day7.part1(Utils.fileLines("inputs/day7.txt"))).isEqualTo("16570,19483")
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_input() {
            assertThat(Day7.part2(Utils.fileLines("inputs/day7.txt"))).isEqualTo("19764,17662")
        }
    }
}
