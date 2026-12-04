/**
 * Write a program that capitalizes all letters after the last u symbol in a
 * word (all letters after last 'u' should be uppercase) and prints the
 * resulting string.
 */

fun main() {
    val string = readln()
    val uIndex = string.lastIndexOf('u')

    val stringBeforeU = string.substring(0, uIndex + 1)
    val stringAfterU = string.substring(uIndex + 1)

    println(stringBeforeU + stringAfterU.uppercase())
}
