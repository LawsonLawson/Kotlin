/**
 * Write a program that reads the first name, the last name and the age of a
 * person and then prints the information as in the examples below.
 *
 * Sample Input 1:
 * John Smith 30
 *
 * Sample Output 1:
 * J. Smith, 30 years old
 */

import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    val userInput = scanner.nextLine()
    val userToken = userInput.split(" ")
    val firstName = userToken[0]

    println("${userToken[0][0]}. ${userToken[1]}, ${userToken[2].toInt()} years old")

}
