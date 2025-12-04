package com.abnamro.kotlinexercises.workshop05

fun main() {
    val storage1 = Storage<Int>(5)
    val storage2 = Storage<String>("my value")
    val storage3 = Storage(null)
    storage1.printContent()
    storage2.printContent()
    storage3.printContent()
}

data class Storage<T : Any?> (val value: T) {
    fun printContent() = println("$value")
}
