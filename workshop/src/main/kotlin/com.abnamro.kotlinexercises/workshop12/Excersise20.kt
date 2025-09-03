package com.abnamro.kotlinexercises.workshop12

fun main(){
    val result = tripler(55)
    println(result)
    val list = listOf(1, 2, 3)
    println(mapList(list, tripler).toNegatives())

    val facInt = createMultipler(5)
    val intRes = facInt(2)
    println(intRes)

    val facDou = createMultipler(5.toDouble())
    val douRes = facDou(2.toDouble())
    val newish = createMultipler(4)(3)
    println(douRes)
    println(newish)

}

var tripler : (Int) -> Int = { it * 3 }

fun List<Int>.toNegatives() = mapList(this, { it -> it * -1 })

fun createMultipler(factor: Int): (Int) -> Int {
    fun multiply(a: Int): Int {
        return a * factor
    }
    return ::multiply
}

fun createMultipler(factor: Double): (Double) -> Double = { a:Double -> a * factor }

fun mapList(target: List<Int>, transform: (Int) -> Int): List<Int> = target.map { transform(it) }

//Extension function and also using with standard map function
//fun List<Int>.mapList(transform: (Int) -> Int): List<Int> {
//    val templist = mutableListOf<Int>()
//    for(a in this) {
//        templist.add(transform(a))
//    }
//    return templist
//}
