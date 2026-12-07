import java.util.*
// In Kotlin, you can use the standard input/output using the "readLine() method for input and the print/println functions for output.
fun main(args: Array<String>) {
    // Step 1: Read a line of text from the standard input
    val scanner = Scanner(System.`in`)
    val inputString = scanner.nextLine()

    // TODO: Write a function to reverse the input string
    for (i in inputString.length - 1 downTo 0) {
        print(inputString[i])
    }

    // Step 3: Print the reversed string using the println() function
    print("\n")
}
