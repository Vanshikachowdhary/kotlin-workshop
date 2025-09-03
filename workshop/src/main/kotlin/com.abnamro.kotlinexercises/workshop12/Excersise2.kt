package com.abnamro.kotlinexercises.workshop12

fun main() {
    val length = readln()

    val newList = mutableListOf<Int>()

    for (i in 1..length.toInt()) {
        newList.add(readln().toInt())
    }

//        using inbuilt minimum function
        print(newList.min())

//        find minimum using for loop
    var temp = newList[0]
    for (i in 0..length.toInt() - 1) {
        if (newList[i] < temp) {
            temp = newList[i]
        } else {
            temp
        }
    }
    println(temp)
}




