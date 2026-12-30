package org.example

import java.io.BufferedReader
import java.io.InputStreamReader

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val classLoader = ClassLoader.getSystemClassLoader()
    val day = classLoader.getResourceAsStream("org/example")!!.use { stream ->
        BufferedReader(InputStreamReader(stream)).use { reader ->
            reader.lineSequence()
                .filter { it.length >= 10 && it.startsWith("Day") && it.endsWith(".class") }
                .maxOf { it.substring(3, it.length - 6).toInt() }
        }
    }
    val input = classLoader.getResourceAsStream("day$day.txt")!!.use { stream ->
        InputStreamReader(stream).readAllAsString()
    }
    val clazz = classLoader.loadClass("org.example.Day$day")
    val instance = clazz.getDeclaredConstructor(String::class.java).newInstance(input) as Day
    println("Day $day:")
    println("Loaded input, length ${input.length}")
    println("Part 1:")
    println(instance.run(part2 = false))
    println("Part 2:")
    println(instance.run(part2 = true))
}
