package aoc2026

import aoc2026.Day6.XY
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day6Test {

    @Nested
    inner class Part1 {

        @Test
        fun test_with_example() {
            assertThat(Day6.part1(Utils.resourceLines("/day6/part_1_example.txt"))).isEqualTo(6)
        }

        @Test
        fun test_with_input() {
            assertThat(Day6.part1(Utils.fileLines("inputs/day6.txt"))).isEqualTo(1538)
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_example() {

            val coordinates =
                hashMapOf(
                    1 to XY(11, 20),
                    2 to XY(10, 22),
                    3 to XY(12, 20),
                )

            assertThat(Day6.part2(Utils.resourceLines("/day6/part_1_example.txt"), coordinates, 7))
                .isEqualTo("12,22")
        }

        @Test
        fun test_with_input() {

            val coordinates =
                hashMapOf(
                    1 to XY(47, 30),
                    2 to XY(29, 59),
                    3 to XY(56, 35),
                )

            assertThat(Day6.part2(Utils.fileLines("inputs/day6.txt"), coordinates, 2026))
                .isEqualTo("43,38")
        }
    }
}
