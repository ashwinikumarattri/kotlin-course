package dev.attri.problem

/*
📄 Problem Statement

Given a string s, reverse the order of words in the sentence.

Words are separated by spaces
Remove extra spaces
Maintain only single spaces between words

✅ Examples
Input:  "hello world kotlin"
Output: "kotlin world hello"

Input:  "  hello   world  "
Output: "world hello"
 */

fun reverseWords(s: String): String {
    val result = StringBuilder()

    var i = s.length - 1

    while (i >= 0) {
        // Skip spaces
        while (i >= 0 && s[i] == ' ') i--
        if (i < 0) break

        val end = i

        // find start of the word
        while (i >= 0 && s[i] != ' ') i--

        val start = i + 1

        // Append word
        if (result.isNotEmpty()) result.append(" ")
        result.append(s.substring(start, end + 1))
    }

    return result.toString()
}

fun reverseWordsShortCut(s: String) : String {
    return s.trim()
        .split("\\s+".toRegex())
        .reversed()
        .joinToString(" ")
}
fun main() {
    print("Enter the input: ")
    val input = readlnOrNull() ?: "How are you?"
    println("Result : ${reverseWords(s = input)}")
    print("Result Shortcut: ${reverseWordsShortCut(s = input)}")
}