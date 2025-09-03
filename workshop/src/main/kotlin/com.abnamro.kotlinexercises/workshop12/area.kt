package com.abnamro.kotlinexercises.workshop12

class Rectangle(val height: Int, val width: Int)

 fun printArea(rect: Rectangle) = println(rect.height*rect.width)


fun main(){

    printArea(Rectangle(3,4))
}
