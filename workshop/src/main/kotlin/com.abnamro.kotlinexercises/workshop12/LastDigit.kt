package com.abnamro.kotlinexercises.workshop12

fun main(){
    val inputString = readln().toInt()
    println(inputString.lastDigit())
}

fun Int.lastDigit():Int = this % 10


