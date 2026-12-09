/**
 * Write a program that finds the minimum value of N numbers.
 * The first line contains the number N.
 * The other lines contain N numbers.
 * Output an integer number which is the minimum of N numbers.
 *
 *
 * Sample Input 1:
 * 5
 * 5
 * 1
 * 4
 * 2
 * 3
 *
 * Sample Output 1:
 * 1
 */

import java.util.*

fun findMinimum(numbers: IntArray): Int {
    var min = numbers[0]
    for (num in numbers) {
        if (num < min) {
            min = num
        }
    }
    return min
}

fun main() {
    val n = readln().toInt()
    val numbers = IntArray(n) { readln().toInt() }

    println(findMinimum(numbers))
}
