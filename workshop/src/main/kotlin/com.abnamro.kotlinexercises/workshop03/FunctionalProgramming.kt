package com.abnamro.kotlinexercises.workshop03

fun main() {

//  Exercise 1
    val listOfIntegers = listOf(1, 2, 3, 4, 5)
    println(oddAndDoubleNum(listOfIntegers))

//  Exercise 2
    val listOfStrings = listOf("Kotlin", "is", "functional")
    println(listOfStrings.substringAndCapitalize())
//    println(listOfStrings.substringA())

//  Exercise 3
    val newList = listOf("xyz", "acb", "az")
    println(newList.charsInAscending())

//  Exercise 4
    println(List(20) { it + 1 }.totalSum())

//  Exercise 5
    val kvpairs = mapOf("a" to 1, "b" to 2, "c" to 3, "d" to 4)
    println(kvpairs.invertMap())

//  Exercise 6
    println(kvpairs.usingZipInvert())

//  Exercise 7
    println(listOfStrings.longestString())


//  Exercise 8
    println(curry(3, sum)(12))

    val exmp = curry(56,sum)
    val output = exmp(4)
    println(output)

}

fun oddAndDoubleNum(input: List<Int>) = input.filter { it % 2 != 0 }.map { it * 2 }

fun List<String>.substringAndCapitalize() = this.map { it.take(3).uppercase() }

fun List<String>.charsInAscending() = this.flatMap { it.toList() }.sorted()
//fun List<String>.charsUsingFlatten() =this.map{ it.toList()}.flatten().sorted()

fun List<Int>.totalSum() = this.reduce { sum, it -> sum + it }


fun Map<String, Int>.invertMap() = this.map { it.value to it.key }.toMap()
//fun Map<String, Int>.invertMapUsingAssociate() = entries.associate{ (key, value) -> value to key }

fun Map<String, Int>.usingZipInvert() = this.values.zip(this.keys).toMap()

fun List<String>.longestString() = this.fold("") { max, s ->
    if (s.length > max.length) s else max
}.length


var sum: (Int, Int) -> Int = { a, b -> a + b }

//first what we're doing is we call curry which returns another function
//after we get the method refrence from the output of curry we call the lamda
// that returned in curry with its argument 'it'
fun curry(arg: Int, f: (Int, Int) -> Int): (Int) -> Int =
    { it: Int -> f(it, arg) }

