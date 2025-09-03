Rewrite Java method 'MessageUtil.sendMessageToClient' in Kotlin in 2-3 lines
===
Preparations:
1. create the `StringLengthCalculator.kt` file in the `com.abnamro.workshop.kotlin.ex02.nullability` package 
(in the `src/main/kotlin` folder) with the following content:
```kotlin
package com.abnamro.workshop.kotlin.ex02.nullability

fun calculate(input: String?): Int {
    TODO()
}

fun main() {
    val data = listOf("Hello", null, "Hola")

    for (input in data) {
        println("$input has length ${calculate(input)}")
    }
}
```

Execution:
2. Implement the `calculate` function which would return the string length or `-1` if the value is `null`

Verification:
3. Run the `main` function and verify that the calculated lengths are `5`, `-1`, `4`
