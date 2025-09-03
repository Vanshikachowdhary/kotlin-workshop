package com.abnamro.kotlinexercises.workshop12
val isPositive :(Int) -> Boolean = { x:Int -> x > 0 }
fun List<Int>.filterPositives() = println(this.filter { it > 0 })

fun main(){
    val list = listOf(1,-2,3,4,-5)
    list.filterPositives()
    print(isPositive(5))
}

