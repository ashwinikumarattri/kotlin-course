package dev.attri.learning

fun main() {
    print("Enter a number: ")
    val number = readlnOrNull()?.toIntOrNull()

    if (number == null) {
        println("This is not a valid number.")
    } else {
        println("The entered number is $number.")
    }
}