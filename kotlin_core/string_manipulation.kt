/**
 * Write a program that reads the first name and the last name of a person,
 * each on a separate line. Then, print the first letter of the first name with
 * a dot and then the last name (with a single space in between): for example,
 * Arthur Dent would be A. Dent.
 */

import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)

    val firstName: String = scanner.nextLine()
    val secondName: String = scanner.nextLine()

    println("${firstName[0]}. ${secondName}")
}
