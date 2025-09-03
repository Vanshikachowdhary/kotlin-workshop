package com.abnamro.kotlinexercises.workshop12

fun main() {
    val n = readln()

    when (n.first().lowercaseChar()) {
        'i' -> print(n.drop(1).toInt().plus(1))
        's' -> print(n.drop(1).reversed())
        else -> print(n)
    }
}
