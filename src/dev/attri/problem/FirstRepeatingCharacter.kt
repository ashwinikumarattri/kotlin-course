package dev.attri.problem

/*
🚀 Day 3 (Slightly Tricky + Interview Level)
🧩 Problem: First Repeating Character
📄 Problem Statement

Given a string s, find the first character that repeats (appears more than once).

👉 Return that character
👉 If none exists → return null

✅ Examples
Input: "abca"
Output: 'a'
Input: "abcdef"
Output: null
Input: "aabbcc"
Output: 'a'
 */

fun firstRepeatingChar(s: String): Char? {
    val seen = mutableSetOf<Char>()

    for (ch in s) {
        if (ch in seen) return ch
        seen.add(ch)
    }

    return null
}

fun main() {
    print("Enter the input: ")
    val input = readln()
    println("Result: ${firstRepeatingChar(s = input)}")
}