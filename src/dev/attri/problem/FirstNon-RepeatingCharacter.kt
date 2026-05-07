package dev.attri.problem

/*
📄 Problem Statement

Given a string, return the first non-repeating character.
If none exists, return null.

✅ Examples
Input: "aabbcde"
Output: 'c'
Input: "aabbcc"
Output: null
🧠 Approach

Use frequency map:

Count occurrences
Traverse again → find first with count = 1
 */

fun firstNonRepeatingChar(s: String): Char? {
    val freq = mutableMapOf<Char, Int>()

    // count frequency
    for (ch in s) {
        freq[ch] = freq.getOrDefault(ch, 0) + 1
    }

    // Find first non-repeating
    for (ch in s) {
        if (freq[ch] == 1) return ch
    }

    return null
}

fun main() {
    print("Enter the input string: ")
    val input = readln()
    println("Result: ${firstNonRepeatingChar(s = input)}")
}