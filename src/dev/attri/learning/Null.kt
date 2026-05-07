package dev.attri.learning

fun main() {
    println("Welecome to our little calculator!")
    print("Please enter the first number: ")
    val number1 = readln().toIntOrNull()
    print("Please enter the second number: ")
    val number2 = readln().toIntOrNull()

    val sum = number1!! + number2!!
    print("Your sum is $sum")

}