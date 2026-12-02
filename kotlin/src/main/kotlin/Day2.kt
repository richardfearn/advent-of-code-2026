package aoc2026

object Day2 {

    enum class Waypoint {
        R,
        O,
        Y,
        G,
        B,
        V,
        ;

        companion object {

            fun parseInput(input: String): List<Waypoint> =
                input
                    .toCharArray()
                    .map { valueOf(it.uppercase()) }
                    .toList()
        }
    }

    val DISTANCES = calculateWaypointDistances()

    fun part1(program: String): Int {

        val instructions = Waypoint.parseInput(program)

        var currentWaypoint = Waypoint.R
        var distanceTravelled = 0

        for (nextWaypoint in instructions) {
            distanceTravelled += DISTANCES[Pair(currentWaypoint, nextWaypoint)]!!
            currentWaypoint = nextWaypoint
        }

        return distanceTravelled
    }

    fun part2(program: String): Int {

        val instructionCounts =
            Waypoint
                .parseInput(program)
                .groupingBy { it }
                .eachCount()

        val coloursRemaining = instructionCounts.keys.toMutableSet()

        var currentWaypoint = Waypoint.R
        var distanceTravelled = 0

        while (coloursRemaining.isNotEmpty()) {

            val bestChoice =
                Waypoint.entries
                    .filter { it in coloursRemaining }
                    .map { Pair(it, DISTANCES[Pair(currentWaypoint, it)]!!) }
                    .maxByOrNull { it.second }!!

            val bestInstruction = bestChoice.first
            val bestDistance = bestChoice.second

            // Move from previous waypoint colour to new waypoint colour
            currentWaypoint = bestInstruction
            distanceTravelled += bestDistance

            // Use remaining instructions of the same colour - distance 6 for each
            distanceTravelled += (instructionCounts[bestInstruction]!! - 1) * 6

            coloursRemaining.remove(bestInstruction)
        }

        return distanceTravelled
    }

    @JvmStatic
    fun calculateWaypointDistances(): Map<Pair<Waypoint, Waypoint>, Int> {

        val distances = mutableMapOf<Pair<Waypoint, Waypoint>, Int>()

        Waypoint.entries.forEachIndexed { i, a ->
            Waypoint.entries.forEachIndexed { j, b ->
                distances[Pair(a, b)] = if (j <= i) (j + 6 - i) else (j - i)
            }
        }

        return distances
    }
}
