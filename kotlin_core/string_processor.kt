/**
 * Write a program that emulates a string processor. It reads two strings and
 * an operator and outputs the result.
 *
 * There are three possible operations:
 *   equals returns true if these strings are equals, otherwise false (s1==s2);
 *   plus appends the second line to the first line (s1+s2);
 *   endsWith returns true if the first string ends with the second string,
 *   otherwise false (s1.endsWith(s2)).
 * Output the result as a string. If the operation is unknown, print Unknown operation without quotes.
 *
 */
import java.util.*
fun main() {
    val scanner = Scanner(System.`in`)
    val userInput1 = scanner.nextLine()
    val operation = scanner.nextLine()
    val userInput2 = scanner.nextLine()

    when (operation) {
        "equals" -> println(userInput1 == userInput2)
        "plus" -> println(userInput1 + userInput2)
        "endsWith" -> println(userInput1.endsWith(userInput2))
        else -> println("Unknown operation")
    }
}
