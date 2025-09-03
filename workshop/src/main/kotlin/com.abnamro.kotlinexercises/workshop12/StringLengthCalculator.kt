package com.abnamro.kotlinexercises.workshop12

fun calculate(input: String?): Int {
    return input?.length?:-1
}

fun main() {
    val data = listOf("Hello", null, "Hola")

    for (input in data) {
        println("$input has length ${calculate(input)}")
    }

    val line =readlnOrNull()?.takeIf { it.isNotEmpty() }?: throw IllegalArgumentException()
    println("Zarathustra spoke: $line")

}
