package dev.attri.learning

fun main() {
    /*
    Byte (8-bit) Min: -128, Max: 127
    Short (16-bit) Min: -32768, Max: 32767
    Integers (32-bit) Min: -2147483648, Max: 2147483647
    Long (64-bit) Min: -9223372036854775808, Max: 9223372036854775807
    Float (32-bit) 6-7 decimal places of precision Min: 1.4E-45, Max: 3.4028235E38
    Double (64-bit) 15-16 decimal places of precision Min: 4.9E-324, Max: 1.7976931348623157E308
     */

//    println("Byte -> Min: ${Byte.MIN_VALUE}, Max: ${Byte.MAX_VALUE}")
//    println("Short -> Min: ${Short.MIN_VALUE}, Max: ${Short.MAX_VALUE}")
//    println("Int -> Min: ${Int.MIN_VALUE}, Max: ${Int.MAX_VALUE}")
//    println("Long -> Min: ${Long.MIN_VALUE}, Max: ${Long.MAX_VALUE}")
//    println("Float -> Min: ${Float.MIN_VALUE}, Max: ${Float.MAX_VALUE}")
//    println("Double -> Min: ${Double.MIN_VALUE}, Max: ${Double.MAX_VALUE}")

    val x = '!'
    val code = x.code
    println(x.code)

    print(code.toChar())

    val email = """
        Hey Ashiwni,
        How are you ,
        Thanks 
    """.trimIndent()

    print(email)






}