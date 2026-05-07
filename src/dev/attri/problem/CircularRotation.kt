package dev.attri.problem


/*
📄 Problem Statement

Given two strings s1 and s2 provided by the user, determine whether s2 is a circular rotation of s1.

A string is considered a circular rotation of another string if it can be obtained by rotating the characters of the original string while maintaining their relative order.

📌 Rules / Constraints
Both strings must have the same length.
If lengths differ → return false.
Rotation means:
Characters shifted from front to end (or vice versa).
Order must remain consistent.

✅ Examples
Example 1
Input:
s1 = "abcde"
s2 = "cdeab"

Output:
true

Explanation:
s2 is obtained by rotating s1 to the left.

Example 2
Input:
s1 = "abcde"
s2 = "acdeb"

Output:
false
 */

fun isCircularRotation(s1: String, s2: String): Boolean {
    if (s1.length != s2.length) return false
    return (s1 + s1).contains(s2)
}

fun main() {
    print("Enter first input: ")
    val s1 = readlnOrNull() ?: "abc"
    print("Enter the second input: ")
    val s2 = readlnOrNull() ?: "abc"

    println("Result: ${isCircularRotation(s1, s2)}")
}