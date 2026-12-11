/**
 * Given are numbers a, b, c, d. Output in ascending order all the intergers
 * between 0 and 1000 (inclusively) that are the roots of the equation
 * a * x^3 + b * x^2 + c * x + d = 0. The roots of a cubic equation are the
 * values of the variable that satisfy the equation.
 *
 * If a specified interval does not contain any roots of the equation, do not
 * output anything.
 *
 * Sample Input 1:
 * -1
 *  1
 *  -1
 *  1
 *
 *  Sample Output 1:
 *  1
 *
 *  Sample Input 2:
 *  0
 *  1
 *  -6
 *  5
 *
 *  Sample Output 2:
 *  1
 *  5
 *
 *  Sample Input 3:
 *  1
 *  1
 *  1
 *  1
 *
 *  Sampel Output 3:
 *
 */

import java.util.*

fun isAroot(a: Int, b: Int, c: Int, d: Int, x: Int): Boolean {
    return a * (x * x * x) + b * (x * x) + c * x + d == 0
}

fun main() {
    val scanner = Scanner(System.`in`)
    val a = scanner.nextInt()
    val b = scanner.nextInt()
    val c = scanner.nextInt()
    val d = scanner.nextInt()
    val numbers = mutableListOf<Int>()

    for (x in 0..1000) {
        if (isAroot(a, b, c, d, x)) {
            numbers.add(x)
        }
    }

    numbers.sort()
    if (numbers.isEmpty()) {
        println("")
    } else {
        for (element in numbers) {
            println(element)
        }
    } 
}
