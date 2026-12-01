/**
 * Write a program that reads three characters and checks if they are ordered
 * according to the Unicode table, and if each next character immediately
 * follows the previous one (i.e. 'a', 'b', 'c' or 'x', 'y', 'z') according
 * to the alphabet. The program must print either true or false.
 */



fun main() {
    val userChars = mutableListOf<Char>()

    for (i in 1 until 4) {
        userChars.add(readln().first())
    }

    println(++userChars[0] == userChars[1] && ++userChars[1] == userChars[2])
}
