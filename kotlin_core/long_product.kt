/**
 * Write a program that prints the product of all the integer numbers from a to b
 * (a < b).
 *
 * Include a and exclude b from your calculation.
 */



import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)

    val userRange1 = scanner.nextInt()
    val userRange2 = scanner.nextInt()
    var output = 1L

    for (element in userRange1 until userRange2) {
        output *= element
    }
    println(output)
}
