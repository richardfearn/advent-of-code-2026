package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day3Test {

    companion object {

        @JvmStatic
        fun part1Examples(): Stream<Arguments> =
            Stream.of(
                arguments(1, 1),
                arguments(2, 1),
                arguments(3, 1),
                arguments(4, 1),
                arguments(5, 2),
                arguments(6, 2),
                arguments(7, 2),
                arguments(8, 2),
                arguments(9, 5),
                arguments(10, 30),
            )

        @JvmStatic
        fun part2Examples(): Stream<Arguments> =
            Stream.of(
                arguments(1, 1),
                arguments(2, 1),
                arguments(3, 1),
                arguments(4, 1),
                arguments(5, 6),
                arguments(6, 6),
                arguments(7, 5),
                arguments(8, 196),
            )
    }

    @Nested
    inner class Part1 {

        @ParameterizedTest(name = "example {0} - {1} squares")
        @MethodSource("aoc2026.Day3Test#part1Examples")
        fun test_with_examples(exampleNum: Int, numSquares: Int) {
            val map = Utils.resourceLines("day3/part_1/example_$exampleNum.txt")
            assertThat(Day3.part1(map)).isEqualTo(numSquares)
        }

        @Test
        fun test_with_input() {
            val map = Utils.fileLines("inputs/day3.txt")
            assertThat(Day3.part1(map)).isEqualTo(327)
        }
    }

    @Nested
    inner class Part2 {

        @ParameterizedTest(name = "example {0} - {1} squares")
        @MethodSource("aoc2026.Day3Test#part2Examples")
        fun test_with_examples(exampleNum: Int, numSquares: Int) {
            val map = Utils.resourceLines("day3/part_2/example_$exampleNum.txt")
            assertThat(Day3.part2(map)).isEqualTo(numSquares)
        }

        @Test
        fun test_with_input() {
            val map = Utils.fileLines("inputs/day3.txt")
            assertThat(Day3.part2(map)).isEqualTo(1242)
        }
    }
}
