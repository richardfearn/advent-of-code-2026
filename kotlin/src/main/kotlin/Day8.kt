package aoc2026

import kotlin.math.sqrt

object Day8 {

    fun part1(input: List<String>): String {
        val [seed, start, length] = parse(input)
        return findPassword(seed, start.toLong(), length)
    }

    fun part2(input: List<String>): String {
        val [seed, start, length] = parse(input)
        return findPassword(seed, start + 100000000000000, length)
    }

    fun findPassword(seed: String, start: Long, length: Int): String =
        IntRange(0, length - 1)
            .map { findCharacter(seed, (start - 1) + it) }
            .joinToString("")

    fun findCharacter(seed: String, position: Long): Char {

        if (position < seed.length) {
            return seed[position.toInt()]
        }

        val step = findStepThatAddsPosition(position, seed.length)
        val stringLengthBeforeStep = stringLengthAfterStep(step, seed.length) - step
        val offsetOfPositionInAddedSection = position - stringLengthBeforeStep

        // Deals with reversal
        val positionOfSourceCharacterInWholeString = (step - 1) + step - (offsetOfPositionInAddedSection + 1)

        return findCharacter(seed, positionOfSourceCharacterInWholeString)
    }

    fun findStepThatAddsPosition(position: Long, seedLength: Int): Int {

        var adjustmentsNeeded = 0

        // Initial guess. Based on solving (seedLength + triangular(n)) = position, using quadratic formula
        var step = (sqrt(8 * (position.toDouble() - seedLength)) / 2).toInt()

        // Decrease until position is not in string
        while (position <= (stringLengthAfterStep(step, seedLength) - 1)) {
            step--
            adjustmentsNeeded++
        }

        // Increase until position is in string
        while (position > stringLengthAfterStep(step, seedLength) - 1) {
            step++
            adjustmentsNeeded++
        }

        assert(adjustmentsNeeded <= 2)

        return step
    }

    fun stringLengthAfterStep(step: Int, seedLength: Int): Long = seedLength + triangular(step)

    fun triangular(n: Int): Long = n.toLong() * (n + 1) / 2

    fun parse(input: List<String>): SeedAndParameters {
        val seed = input[0].split(" ")[1]
        val start = input[1].split(" ")[2].toInt()
        val length = input[2].split(" ")[2].toInt()
        return SeedAndParameters(seed, start, length)
    }

    data class SeedAndParameters(
        val seed: String,
        val start: Int,
        val length: Int,
    )
}
