package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day2Test {

    companion object {

        @JvmStatic
        fun part1Examples(): Stream<Arguments> =
            Stream.of(
                arguments("obbvb", 16),
                arguments("roygbv", 11),
                arguments("vbgyor", 30),
                arguments("vvvvvv", 35),
            )

        @JvmStatic
        fun part2Examples(): Stream<Arguments> =
            Stream.of(
                arguments("rybryb", 32),
                arguments("vrvbvg", 33),
                arguments("groovyyoyo", 55),
                arguments("roygbvroygbvroygbv", 103),
            )
    }

    @Nested
    inner class Part1 {

        @ParameterizedTest
        @MethodSource("aoc2026.Day2Test#part1Examples")
        fun test_with_examples(program: String, num: Int) {
            assertThat(Day2.part1(program)).isEqualTo(num)
        }

        @Test
        fun test_with_input() {
            val program = Utils.fileLine("inputs/day2.txt")
            assertThat(Day2.part1(program)).isEqualTo(3798)
        }
    }

    @Nested
    inner class Part2 {

        @ParameterizedTest
        @MethodSource("aoc2026.Day2Test#part2Examples")
        fun test_with_examples(program: String, num: Int) {
            assertThat(Day2.part2(program)).isEqualTo(num)
        }

        @Test
        fun test_with_input() {
            val program = Utils.fileLine("inputs/day2.txt")
            assertThat(Day2.part2(program)).isEqualTo(6313)
        }
    }
}
