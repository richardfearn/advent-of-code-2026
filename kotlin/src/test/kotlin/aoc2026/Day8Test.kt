package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day8Test {

    @Nested
    inner class Part1 {

        @Test
        fun test_with_example() {
            assertThat(Day8.part1(Utils.resourceLines("day8/example.txt"))).isEqualTo("dceacbed")
        }

        @Test
        fun test_with_input() {
            assertThat(Day8.part1(Utils.fileLines("inputs/day8.txt"))).isEqualTo("jcmdfshfthmdftjc")
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_example() {
            assertThat(Day8.part2(Utils.resourceLines("day8/example.txt"))).isEqualTo("edebcaac")
        }

        @Test
        fun test_with_input() {
            assertThat(Day8.part2(Utils.fileLines("inputs/day8.txt"))).isEqualTo("htfshjcfdfshjcmd")
        }
    }
}
