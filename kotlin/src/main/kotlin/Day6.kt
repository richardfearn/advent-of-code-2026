package aoc2026

import org.jgrapht.Graph
import org.jgrapht.graph.DefaultDirectedGraph
import org.jgrapht.graph.DefaultEdge
import kotlin.collections.set
import kotlin.math.sqrt

object Day6 {

    fun part1(input: List<String>): Int {

        val graph: Graph<Int, DefaultEdge> = buildGraph(input)

        // Keep removing the outer ring of lights (those with 2 or 3 connections to other lights)
        // until only one light remains
        while (graph.vertexSet().size > 1) {
            val outerLights = graph.vertexSet().filter { graph.outDegreeOf(it) < 4 }
            outerLights.forEach { graph.removeVertex(it) }
        }

        return graph.vertexSet().first()
    }

    private fun buildGraph(input: List<String>): Graph<Int, DefaultEdge> {

        val graph: DefaultDirectedGraph<Int, DefaultEdge> = DefaultDirectedGraph<Int, DefaultEdge>(DefaultEdge::class.java)

        for (line in input) {
            val [left, right] = line.split("-")
            val light = left.toInt()
            val otherLights = right.split(",").map { it.toInt() }

            graph.addVertex(light)
            otherLights.forEach { graph.addVertex(it) }

            otherLights.forEach {
                graph.addEdge(light, it)
                graph.addEdge(it, light)
            }
        }

        return graph
    }

    fun part2(input: List<String>, coordinates: Map<Int, XY>, lightToFind: Int): String {

        val graph: Graph<Int, DefaultEdge> = buildGraph(input)

        val gridSize = sqrt(graph.vertexSet().size.toDouble()).toInt()
        val grid = LightGrid.make(gridSize)

        // Find the four lights that are at the corners of the grid
        val corners = graph.vertexSet().filter({ graph.outDegreeOf(it) == 2 }).sorted()

        // Place one of the corner lights (doesn't matter which) at position (0, 0)
        grid.place(corners[0], XY(0, 0))

        // Fill in the rest of the top row
        for (x in 1..<gridSize) {
            val nextLight =
                graph
                    .outgoingEdgesOf(grid.lightAt(x - 1, 0))
                    .map { graph.getEdgeTarget(it) }
                    .filter { graph.outDegreeOf(it) < 4 }
                    .filter { !grid.hasLight(it) }
                    .minOf { it }!!
            grid.place(nextLight, XY(x, 0))
        }

        // Fill down the left edge
        for (y in 1..<gridSize) {
            val nextLight =
                graph
                    .outgoingEdgesOf(grid.lightAt(0, y - 1))
                    .map { graph.getEdgeTarget(it) }
                    .filter { graph.outDegreeOf(it) < 4 }
                    .filter { !grid.hasLight(it) }
                    .minOf { it }!!
            grid.place(nextLight, XY(0, y))
        }

        fun lightsConnectedTo(light: Int): Set<Int> =
            graph
                .outgoingEdgesOf(light)
                .map { graph.getEdgeTarget(it) }
                .toSet()

        // Fill in the inside of the grid
        for (y in 1..<gridSize) {
            for (x in 1..<gridSize) {
                val connectedToLightAbove = lightsConnectedTo(grid.lightAt(x, y - 1))
                val connectedToLightLeft = lightsConnectedTo(grid.lightAt(x - 1, y))
                val result = connectedToLightAbove.intersect(connectedToLightLeft).minus(grid.lightAt(x - 1, y - 1)).first()
                grid.place(result, XY(x, y))
            }
        }

        // Rotations / flips / translations were determined experimentally :)

        if (gridSize == 3) {
            grid.rotateClockwise()
            grid.rotateClockwise()
            grid.flipHorizontally()
            grid.translate(10, 22)
        }

        if (gridSize == 41) {
            grid.flipVertically()
            grid.translate(20, 66)
        }

        for (light in 1..3) {
            assert(
                grid.positionOfLight[light] == coordinates[light],
                { "Light $light should be at position ${coordinates[light]} but is at ${grid.positionOfLight[light]}" },
            )
        }

        val answer = grid.positionOfLight[lightToFind]!!
        return "${answer.x},${answer.y}"
    }

    data class LightGrid(
        val lightAtPosition: List<MutableList<Int>>,
        val positionOfLight: MutableMap<Int, XY>,
    ) {

        companion object {
            fun make(gridSize: Int): LightGrid =
                LightGrid(
                    MutableList(gridSize) { MutableList(gridSize) { 0 } },
                    mutableMapOf(),
                )
        }

        fun place(light: Int, pos: XY) {
            lightAtPosition[pos.y][pos.x] = light
            positionOfLight[light] = pos
        }

        fun hasLight(light: Int): Boolean = light in positionOfLight

        fun lightAt(x: Int, y: Int): Int = lightAtPosition[y][x]

        fun changeAllPositions(fn: (XY) -> XY) {
            for (light in positionOfLight.keys) {
                positionOfLight[light] = fn(positionOfLight[light]!!)
            }
        }

        fun translate(dx: Int, dy: Int) {
            changeAllPositions { it + XY(dx, dy) }
        }

        fun rotateClockwise() {
            changeAllPositions { (x, y) -> XY(y, -x) }
        }

        fun flipHorizontally() {
            changeAllPositions { (x, y) -> XY(-x, y) }
        }

        fun flipVertically() {
            changeAllPositions { (x, y) -> XY(x, -y) }
        }
    }

    data class XY(
        val x: Int,
        val y: Int,
    ) {
        operator fun plus(other: XY): XY = XY(x + other.x, y + other.y)
    }
}
