package aoc2026

import kotlin.math.abs

object Day3 {

    fun part1(map: List<String>): Int {

        val mapSize = XY(map[0].length, map.size)

        var squares = 0

        for (ty in 0..<mapSize.y) {
            for (tlx in 0..<mapSize.x) {
                if (map[ty][tlx] == '#') {
                    for (trx in tlx + 1..<mapSize.x) {
                        if (map[ty][trx] == '#') {
                            val squareWidth = trx - tlx
                            val by = ty + squareWidth
                            if ((by < mapSize.y) && (map[by][tlx] == '#') && (map[by][trx] == '#')) {
                                squares++
                            }
                        }
                    }
                }
            }
        }

        return squares
    }

    fun part2(map: List<String>): Int {

        val treeList = findTrees(map)
        val trees = treeList.toSet()

        var squares = 0

        treeList.forEachIndexed { i, t1 ->
            for (j in i + 1..<treeList.size) {
                val t2 = treeList[j]

                if (t1.x == t2.x) {

                    // trees make a vertical line
                    val height = abs(t2.y - t1.y)
                    val offset = XY(height, 0)

                    // check left
                    squares += checkOtherSide(trees, t1, t2, -offset)

                    // check right
                    squares += checkOtherSide(trees, t1, t2, offset)
                } else if (t1.y == t2.y) {

                    // trees make a horizontal line
                    val width = abs(t2.x - t1.x)
                    val offset = XY(0, width)

                    // check above
                    squares += checkOtherSide(trees, t1, t2, -offset)

                    // check below
                    squares += checkOtherSide(trees, t1, t2, offset)
                } else {

                    // #.  or  .#
                    // .#      #.

                    // Find which tree is on the left, and which is on the right
                    val [left, right] = listOf(t1, t2).sortedBy { it.x }

                    val diff = XY((right.x - left.x), abs(right.y - left.y))

                    if (left.y < right.y) {

                        // #.
                        // .#

                        // check up and right
                        val upAndRightOffset = XY(diff.y, -diff.x)
                        squares += checkOtherSide(trees, left, right, upAndRightOffset)

                        // check down and left
                        val downAndLeftOffset = XY(-diff.y, diff.x)
                        squares += checkOtherSide(trees, left, right, downAndLeftOffset)
                    }

                    if (left.y > right.y) {

                        // .#
                        // #.

                        // check up and left
                        val upAndLeftOffset = XY(-diff.y, -diff.x)
                        squares += checkOtherSide(trees, left, right, upAndLeftOffset)

                        // check down and right
                        val downAndRightOffset = XY(diff.y, diff.x)
                        squares += checkOtherSide(trees, left, right, downAndRightOffset)
                    }
                }
            }
        }

        // Each square will have been counted 4 times (once per side)
        return squares / 4
    }

    @JvmStatic
    fun checkOtherSide(trees: Set<XY>, t1: XY, t2: XY, offset: XY): Int {
        val otherTrees = setOf(t1 + offset, t2 + offset)
        return if (trees.containsAll(otherTrees)) 1 else 0
    }

    @JvmStatic
    fun findTrees(map: List<String>): List<XY> {

        val size = XY(map[0].length, map.size)

        val trees = mutableListOf<XY>()

        for (y in 0..<size.y) {
            for (x in 0..<size.x) {
                if (map[y][x] == '#') {
                    trees.add(XY(x, y))
                }
            }
        }

        return trees
    }

    data class XY(
        val x: Int,
        val y: Int,
    ) {
        operator fun plus(other: XY): XY = XY(x + other.x, y + other.y)

        operator fun minus(other: XY): XY = XY(x - other.x, y - other.y)

        operator fun unaryMinus(): XY = XY(-x, -y)
    }
}
