/**
 * Write a program that reads a letter and prints all the preceding letters of
 * the English alphabet.
 *
 *
 * Sample Input 1:
 * z
 *
 * Sample Output 1:
 * abcdefghijklmnopqrstuvwxy
 */

fun main() {
    val ch: Char = System.`in`.read().toChar()

    for (i in 'a'..'z') {
        if (i == ch.lowercaseChar()) {
            print("\n")
            return
        }
        print(i)
    }
}
