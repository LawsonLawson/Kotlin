/**
 * Write a program that reads one string and one number N and prints the N-th
 * symbol of the input string. Here the N refers to the position of the symbol
 * not its index. The examples below show how the result should look like.
 * Input: one string and one number of type Int in separate lines.
 * Output: single string. Use the following template:
 *
 * "Symbol # N of the string "input string" is 'character', where N is the input
 * number, input string — the string your read, and character — the N-th
 * symbol of the input string."
 */
import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)

    val userString = scanner.nextLine()
    val nthSymbol = scanner.nextInt()
    val nthChar = userString[nthSymbol - 1]

    println("Symbol # ${nthSymbol} of the string \"${userString}\" is '${nthChar}'")
}
