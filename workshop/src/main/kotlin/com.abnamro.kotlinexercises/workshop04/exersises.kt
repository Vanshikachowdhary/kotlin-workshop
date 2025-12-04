fun main() {
//    Exersise 1
    val input = readln().split(" ")

    println(input.maxByOrNull { it.length })
    println(input.fold("") { acc, s -> if (s.length > acc.length) s else acc })

//    Exersise 2
    val products = readln().split(",")
    val itemToFind = "Eggs"

    products.forEachIndexed { index, value ->
        if (value == itemToFind) print(index)
    }

//    Exercise 3
    val inputString = readln().split(":")
    println(inputString.map { it.length }.joinToString(","))

//    Exercise 4
    val numbers = readln().split(" ")
    println(numbers.filter { it.length>3 }.joinToString(" "))

//    Exercise 5
    val sentence = readln().split(" ")
    val removeWord = readln()
    println(sentence.filter{ it!=removeWord}.joinToString(" "))
    println((sentence-removeWord).joinToString(" "))

//    Exercise 6
    val vowelList = listOf('a', 'e', 'i', 'o', 'u')
    val sentencelist = readln().split(" ")
    val result = sentencelist.map { it ->
        it.count{ it in vowelList }
    }.joinToString(" ")
    print(result)
}
