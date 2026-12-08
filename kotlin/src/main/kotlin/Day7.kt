package aoc2026

import com.microsoft.z3.Context
import com.microsoft.z3.Expr
import com.microsoft.z3.RealExpr
import com.microsoft.z3.RealSort
import com.microsoft.z3.Status

object Day7 {

    fun part1(input: List<String>): String = findPosition(input, "SHOVEL")

    fun part2(input: List<String>): String = findPosition(input, "X")

    fun findPosition(input: List<String>, location: String): String = PositionSolver(input).getPosition(location)

    class PositionSolver {

        val xSolver: CoordinateSolver = CoordinateSolver()
        val ySolver: CoordinateSolver = CoordinateSolver()

        constructor(input: List<String>) {
            val instructions = parseInstructions(input)
            addConstraints(instructions)
            arrayOf(xSolver, ySolver).forEach { assert(it.solver.check() == Status.SATISFIABLE) }
        }

        fun parseInstructions(input: List<String>): List<Instruction> {

            val instructions = mutableListOf<Instruction>()

            for (line in input) {

                val bits = line.split(" ")
                val location = bits[0]

                if ("is at" in line) {
                    val [x, y] = bits[3].split(",").map { it.toInt() }
                    instructions.add(Instruction.At(location, XY(x, y)))
                }

                if ("from" in line) {
                    val [x, y] = bits[2].split(",").map { it.toInt() }
                    val other = bits[4]
                    instructions.add(Instruction.From(location, XY(x, y), other))
                }

                if ("between" in line) {
                    val other1 = bits[3]
                    val other2 = bits[5]
                    instructions.add(Instruction.Between(location, other1, other2))
                }
            }

            return instructions
        }

        fun addConstraints(instructions: List<Instruction>) {
            for (instruction in instructions) {
                when (instruction) {

                    is Instruction.At -> {
                        val [location, pos] = instruction
                        xSolver.addAtConstraint(location, pos.x)
                        ySolver.addAtConstraint(location, pos.y)
                    }

                    is Instruction.From -> {
                        val [location, offset, other] = instruction
                        xSolver.addFromConstraint(location, offset.x, other)
                        ySolver.addFromConstraint(location, offset.y, other)
                    }

                    is Instruction.Between -> {
                        val [location, other1, other2] = instruction
                        xSolver.addBetweenConstraint(location, other1, other2)
                        ySolver.addBetweenConstraint(location, other1, other2)
                    }
                }
            }
        }

        fun getPosition(location: String): String {
            val [x, y] = arrayOf(xSolver, ySolver).map { it.evaluate(location) }
            return "$x,$y"
        }
    }

    class CoordinateSolver {

        val context = Context()
        val solver = context.mkSolver()!!

        fun addAtConstraint(location: String, pos: Int) {
            val locationVar = variable(location)
            solver.add(context.mkEq(locationVar, context.mkInt(pos)))
        }

        fun addFromConstraint(location: String, offset: Int, other: String) {
            val locationVar = variable(location)
            val otherVar = variable(other)
            solver.add(context.mkEq(locationVar, context.mkAdd(context.mkReal(offset), otherVar)))
        }

        fun addBetweenConstraint(location: String, other1: String, other2: String) {
            val locationVar = variable(location)
            val other1Var = variable(other1)
            val other2Var = variable(other2)
            val two = context.mkReal(2)
            solver.add(context.mkEq(locationVar, context.mkDiv(context.mkAdd(other1Var, other2Var), two)))
        }

        fun evaluate(location: String): Expr<RealSort> = solver.model.evaluate(variable(location), false)

        fun variable(location: String): RealExpr = context.mkRealConst(location)
    }

    abstract class Instruction {

        data class At(
            val location: String,
            val pos: XY,
        ) : Instruction()

        data class From(
            val location: String,
            val offset: XY,
            val other: String,
        ) : Instruction()

        data class Between(
            val location: String,
            val other1: String,
            val other2: String,
        ) : Instruction()
    }

    data class XY(
        val x: Int,
        val y: Int,
    ) {
        operator fun plus(other: XY): XY = XY(x + other.x, y + other.y)
    }
}
