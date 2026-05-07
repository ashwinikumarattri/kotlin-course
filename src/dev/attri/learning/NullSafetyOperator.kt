package dev.attri.learning

fun main() {
    println("Welecome to our little calculator!")
    print("Please enter the first number: ")
    val number1 = readlnOrNull()?.toIntOrNull() ?: 0
    println("Please enter the second number: ")
    val number2 = readlnOrNull()?.toIntOrNull() ?: 0

    val sum = number1 + number2
    print("Your sum is $sum")

}