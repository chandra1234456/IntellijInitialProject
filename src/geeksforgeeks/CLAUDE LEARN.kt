package geeksforgeeks

import kotlin.math.sqrt

fun main() {
    //reverse("Hello World")
    //fizzBuzz(30)
    pyramid(5)
    //print(numberIsPrime(1))
    //secondLargest(arrayListOf(12, 35, 1, 10, 34, 1))
    sumOfDigits(arrayListOf(12, 35, 1, 10, 34, 1))
    //countWords("I love Kotlin")
    //countWords(" hello   world ")
    //countWords("")
    countVowels("hello kotlin")
    multiplicationTable(2)
}

fun reverse(input: String) {
    var tempReverse = ""
    for (i in input.length - 1 downTo 0) {
        tempReverse += input[i]
    }
    println(tempReverse)
}

fun fizzBuzz(int: Int) {
    for (i in 1..int) {
        if (i % 3 == 0) {
            println("$i Value Fizz")
        }
        if (i % 5 == 0) {
            println("$i Value Buzz")
        }
        if (i % 3 == 0 && i % 5 == 0) {
            println("$i Value FizzBuzz")
        }
    }
}

fun numberIsPrime(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}
fun secondLargest(list :ArrayList<Int>) {
    var firstLargest =Int.MIN_VALUE
    var secondLargest =Int.MIN_VALUE
    for (i in list) {
        if (i>firstLargest) {
            secondLargest = firstLargest
            firstLargest = i
        }else if (i<firstLargest && i>secondLargest){
            secondLargest = i
        }
    }
}

fun pyramid(row :Int) {
    println("*".repeat(3))
    println("$1 Value FizzBuzz")
    println(" ".repeat(3) + "*")
    println("$2 Value FizzBuzz")
    for (i in 1..3) {
        println("*".repeat(i))
    }
    println("$3 Value FizzBuzz")
    for (i in 1..row) {
        println(" ".repeat(row-i) + "*".repeat(2*i-1))
    }
    println("======================================================")
    for (i in 1..row step 2) {
        println(" ".repeat((row - i) / 2) + "*".repeat(i))
    }
    println("======================================================")

    for (i in row downTo 1) {
        println(" ".repeat(row - i) + "*".repeat(2 * i - 1))
    }
    println("======================================================")

    for (i in 1..row) {
        println(" ".repeat(row - i) + "$i".repeat(2 * i - 1))
    }
    println("======================================================")


}

fun countWords(values: String){
    var inWord = false
    var count = 0
    for (ch in values) {
        if (ch == ' '){
            inWord = false
        }else{
            if (!inWord) {
                count ++
                inWord = true
            }
        }
    }
    println("$count Words")
}

fun sumOfDigits(list: ArrayList<Int>){
    var sum = 0
    for (num  in list) {
        sum += num
    }
    println("$sum")
}
fun countVowels(input : String){
    var count = 0
    val vowels = "aeiou"
    for (num in input){
        if (vowels.contains(num)){
            count++
        }
    }
    println("$count Vowels")
}

fun multiplicationTable(table :Int){
    for (i in 1..10){
        println("$table * $i = ${table*i}")
    }
}
