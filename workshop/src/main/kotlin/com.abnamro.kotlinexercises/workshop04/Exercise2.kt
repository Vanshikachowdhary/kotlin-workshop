package com.abnamro.kotlinexercises.workshop04

fun main() {
// Exercise 7
    val input = listOf(4, 1, 2, 0, 1, 2, 3, 1, 1, 2)
    println(input.sortedDescending().take(4).joinToString(","))

// Exercise 8
    val inputList = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    println(inputList.windowed(size = 4, step = 4, partialWindows = false) { it.sum() } )

// Exercise 9

}
