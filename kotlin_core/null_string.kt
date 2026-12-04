/**
 * Write a Kotlin program that reads a line of text and then prints it in
 * reverse order. For example, if the input is 'Hello, World!', the output
 * should be '!dlroW ,olleH'.
 */

// In Kotlin, you can use the standard input/output using the "readLine() method for input and the print/println functions for output.
fun main(args: Array<String>) {
    // Step 1: Read a line of text from the standard input
    val inputString: String? = readLine()

    // TODO: Write a function to reverse the input string
    println(inputString?.reversed() ?: "")
}

