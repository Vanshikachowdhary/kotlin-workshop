//package com.abnamro.kotlinexercises.workshop14
//
//import java.time.LocalDateTime
//
//fun main() {
//    val box1 = Box(1)
//    val value1: Int = box1.get()
//
//    val box2 = Box(2.5)
//    val value2 : Double = box2.get()
//
//    val mutablePairOfObjects = MutablePairOfValues("Hello", LocalDateTime.now())
//    val mutablePairOfStrings: MutablePairOfValues<String> = mutablePairOfObjects.withSecond(5)
//    println(mutablePairOfStrings)
//}
//
//open class Box<out T: Number>(val value: T) {
//    fun get(): T = this.value
//}
//
//open class MutablePairOfValues<in T>(private var first: T, private var second: T){
//    fun withFirst(alternative: T): MutablePairOfValues<T> {
//        this.first = alternative
//        return this
//    }
//
//    fun withSecond(alternative: T): MutablePairOfValues<T> {
//        this.second = alternative
//        return this
//    }
//
//}
