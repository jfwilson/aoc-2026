package org.example

import kotlin.math.min

class Day3(input: String): Day {
    private val lines = input.lines()
    private val lastY: Int get() = lines.size - 1
    private val lastX: Int = lines.first().length - 1

    override fun run(part2: Boolean): Int {
        var count = 0
        for (y in 0..< lastY) {
            val row = lines[y]
            for (x in 0..< lastX) {
                if (row[x] == '#') {
                    count += if (part2) countRotatedSquaresFrom(x,y) else countSquaresFrom(x, y)
                }
            }
        }

        return count
    }

    private fun countSquaresFrom(x: Int, y: Int): Int {
        val s = min(lastX - x, lastY - y)
        val topRow = lines[y]
        return (1..s).count { i ->
            val bottomRow = lines[y + i]
            topRow[x + i] == '#' && bottomRow[x] == '#' && bottomRow[x + i] == '#'
        }
    }

    private fun countRotatedSquaresFrom(x: Int, y: Int): Int {
        val my = min(lastY - y - 1, x)
        var count = 0
        for (dy in 0..my) {
            val mx = min(lastY - y - dy,lastX - x)
            for (dx in 1..mx) {
                val tr = lines[y + dy][x + dx]
                val br = lines[y + dy + dx][x + dx - dy]
                val bl = lines[y + dx][x - dy]
                if (tr == '#' && br == '#' && bl == '#') {
                    count++
                }
            }
        }
        return count
    }
}