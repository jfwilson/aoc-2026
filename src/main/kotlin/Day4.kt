package org.example

class Day4(input: String) : Day {
    private val lines = input.lines()

    override fun run(part2: Boolean): Int {
        val barcodes = if (part2) listOf(lines.joinToString("")) else lines
        return barcodes.sumOf { line ->
            val colours = line.asSequence().map {
                when (it) {
                    'r' -> 1 shl 0
                    'o' -> 1 shl 1
                    'y' -> 1 shl 2
                    'g' -> 1 shl 3
                    'b' -> 1 shl 4
                    'v' -> 1 shl 5
                    '?' -> Int.MAX_VALUE
                    else -> error("Invalid input")
                }
            }.toList()
            val len = (1..<colours.size).firstOrNull { i ->
                val windows = colours.windowed(i, i, true)
                val allAllowed = List(i) { Int.MAX_VALUE }
                windows.fold(allAllowed) { acc, w ->
                    acc.zip(w + allAllowed).map { (lhs, rhs) -> lhs and rhs }
                }.all { it != 0 }
            } ?: colours.size
            println("Shortest sequence for $line = $len")
            len
        }
    }
}