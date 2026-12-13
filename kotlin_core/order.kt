/**
 * Write a program that checks if N numbers are sorted according to the
 * ascending order (from the smallest number to the largest one).
 *
 * The first line contains the number N.
 * The other lines contain N numbers.
 * Output "YES" if N numbers are sorted in ascending order, otherwise, output "NO".
 */

import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    val numbers = mutableListOf<Int>()
    val output = mutableListOf<Int>()
    val range = scanner.nextInt()
    
    for (element in 1..range) {
        var userInput = scanner.nextInt()
        numbers.add(userInput)
        output.add(userInput)
    }
    numbers.sort()
    if (output == numbers) {
        println("YES")
    } else {
        println("NO")
    }
}
