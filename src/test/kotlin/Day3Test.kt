package org.example

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Day3Test {

    @Test
    fun part1() {
        assertEquals(1, Day3("""#...#
.....
.....
.....
#...#""").run(false))

        assertEquals(2, Day3("""#...#..
.......
..#...#
.......
#...#..
.......
..#...#""").run(false))

        assertEquals(30, Day3("""#####
#####
#####
#####
#####""").run(false))
    }

    @Test
    fun part2() {
        assertEquals(1, Day3("""#...#
.....
.....
.....
#...#""").run(true))

        assertEquals(1, Day3(""".#...
....#
.....
#....
...#.""").run(true))

        assertEquals(6, Day3("""#..#..#
.......
.......
#..#..#
.......
.......
#..#..#""").run(true))

        assertEquals(5, Day3("""#.###
.##.#
##.##
.#.#.
.##.#""").run(true))

        assertEquals(196, Day3("""#######
#######
#######
#######
#######
#######
#######""").run(true))
    }
}