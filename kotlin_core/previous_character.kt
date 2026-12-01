/**
 * Write a program that reads four characters and prints the previous character
 * in the Unicode table for each of them.
 */

fun main() {
    val userChars = mutableListOf<Char>()

    for (i in 1 until 5) {
        userChars.add(readln().first())
    }

    for (i in 0 until 4) {
        println(--userChars[i])
    }
}
