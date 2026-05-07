package dev.attri.learning

fun main() {
    println("Welecome to our little calculator!")
    print("Please enter the first number: ")
    val number1 = readln().toIntOrNull() ?: 0 // Elvis operator ?:
    print("Please enter the second number: ")
    val number2 = readln().toIntOrNull() ?: 0

    val sum = number1!! + number2!!
    print("Your sum is $sum")

}