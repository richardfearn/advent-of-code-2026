package aoc2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day4Test {

    companion object {

        @JvmStatic
        fun part1Examples(): Stream<Arguments> {

            val barcodes = Utils.resourceLines("/day4/part_1_example.txt")
            val minInstructions = listOf(3, 2, 5, 4, 1, 1)

            return (barcodes zip minInstructions)
                .map { (val first, val second) -> (Arguments.of(first, second)) }
                .stream()
        }
    }

    @Nested
    inner class Part1 {

        @ParameterizedTest
        @MethodSource("aoc2026.Day4Test#part1Examples")
        fun test_with_examples(barcode: String, minInstructions: Int) {
            assertThat(Day4.minInstructions(barcode)).isEqualTo(minInstructions)
        }

        @Test
        fun test_with_example() {
            val barcodes = Utils.resourceLines("/day4/part_1_example.txt")
            assertThat(Day4.part1(barcodes)).isEqualTo(16)
        }

        @Test
        fun test_with_input() {
            val barcodes = Utils.fileLines("inputs/day4.txt")
            assertThat(Day4.part1(barcodes)).isEqualTo(8124)
        }
    }

    @Nested
    inner class Part2 {

        @Test
        fun test_with_example() {
            val barcodes = Utils.resourceLines("/day4/part_2_example.txt")
            assertThat(Day4.part2(barcodes)).isEqualTo(16)
        }

        @Test
        fun test_with_input() {
            val barcodes = Utils.fileLines("inputs/day4.txt")
            assertThat(Day4.part2(barcodes)).isEqualTo(1574)
        }
    }
}
