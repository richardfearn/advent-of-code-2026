package aoc2026

import java.util.stream.IntStream

object Day4 {

    fun part1(barcodes: List<String>): Int = barcodes.sumOf { minInstructions(it) }

    fun part2(barcodes: List<String>): Int = minInstructions(barcodes.joinToString(""))

    fun minInstructions(barcode: String): Int =
        // Check sequence of length 1, 2, ... until the solution is found
        IntStream
            .range(1, barcode.length + 1)
            .filter { checkSequenceLength(barcode, it) }
            .findFirst()
            .asInt

    /**
     * Check the given barcode could be produced with an instruction sequence
     * of the given length.
     */
    fun checkSequenceLength(barcode: String, sequenceLength: Int): Boolean {

        // e.g. for sequence length = 3:
        //
        //  - 1st character in the minimum sequence must match characters 0, 3, 6, ...
        //    in the barcode - so those characters must all be the same colour (or '?')
        //
        //  - likewise for barcode characters 1, 4, 7, ... (2nd character in the sequence)
        //
        //  - and for barcode characters 2, 5, 8, ... (3rd character in the sequence)

        for (start in 0..<sequenceLength) {
            val slice = barcode.slice(start..<barcode.length step sequenceLength)
            val uniqueColours = slice.toSet() - '?'
            if (uniqueColours.size > 1) {
                return false
            }
        }

        return true
    }
}
