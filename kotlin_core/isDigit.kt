/**
 * Write a program that reads a combination of letters and numbers and prints
 * the first digit in it. It is guaranteed that there is at least one digit in
 * the combination.
 */

fun main() {
    val userInput = readln()

    for (char in userInput) {
        if (char.isDigit()) {
            println(char)
            break
        }
    }
}
