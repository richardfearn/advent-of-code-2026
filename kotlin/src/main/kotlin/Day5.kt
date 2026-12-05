package aoc2026

import com.google.common.collect.Lists.cartesianProduct
import java.util.Collections.nCopies

object Day5 {

    fun part1(input: String): Int {

        val buttons = input.split(" ")
        val actions = buttonActions(buttons)

        val reachableNumbers = mutableSetOf(0)

        for (numPresses in 1..3) {
            for (sequence in cartesianProduct(nCopies(numPresses, buttons))) {
                val display = sequence.fold("0") { display, button -> actions[button]!!(display) }
                reachableNumbers.add(display.toInt())
            }
        }

        return reachableNumbers.sum()
    }

    fun part2(input: String): Int {

        val buttons = input.split(" ")
        val actions = buttonActions(buttons)

        val reachableNumbers = mutableSetOf(0)

        val toCheck = mutableListOf(0)
        while (toCheck.isNotEmpty()) {
            val startNumber = toCheck.removeAt(0)
            val display = startNumber.toString()
            for (button in buttons) {
                val action = actions[button]!!
                val newDisplay = action(display)
                if (newDisplay.length <= 4) {
                    val newNumber = newDisplay.toInt()
                    if (newNumber !in reachableNumbers) {
                        reachableNumbers.add(newNumber)
                        toCheck.add(newNumber)
                    }
                }
            }
        }

        return reachableNumbers.sum()
    }

    fun buttonActions(buttons: List<String>) = buttons.associateWith { buttonAction(it) }

    fun buttonAction(button: String): (String) -> String {

        val inside = button.trimStart('[').trimEnd(']')

        when {

            inside == "oct" -> {
                return { display: String -> display.toInt().toString(8) }
            }

            inside == "bksp" -> {
                return { display: String -> display.toInt().div(10).toString() }
            }

            inside.startsWith("*") -> {
                val a = inside.drop(1).toInt()
                return { display: String -> display.toInt().times(a).toString() }
            }

            inside.startsWith("/") -> {
                val a = inside.drop(1).toInt()
                return { display: String -> display.toInt().div(a).toString() }
            }

            "->" in inside -> {
                val [a, b] = inside.split("->")
                return { display: String -> display.replace(a, b) }
            }

            else -> {
                val a = inside.toInt()
                // ktlint wants this one on multiple lines, for some reason...
                return { display: String ->
                    display
                        .toInt()
                        .times(10)
                        .plus(a)
                        .toString()
                }
            }
        }
    }
}
