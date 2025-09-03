package com.abnamro.kotlinexercises.workshop12
fun main(){
    var n =readln().toInt()

//    while(n!=1){
//        if (n%2==0){
//           n= n/2
//            print("$n ")
//        }
//        else{
//            n= n*3 + 1
//            print("$n ")
//        }
//    }
    print("$n ")
    while(n != 1) {
        if (n % 2 == 0) n = n / 2
        else n = n * 3 + 1
        print("$n ")
    }
}
