/**
 * reusable kotling functions to collect user input safely
 */

object Input {

    // for strings
    fun readString(prompt: String): String {
        while (true) {
            print(prompt)
            val input = readLine()?.trim()

            if (input != null && input.isNotEmpty()) {
                return input
            }

            println("Invalid input. Please enter some text.")
        }
    }

    // for integers
    fun readInt(prompt: String): Int {
        return readValue(prompt, "a valid integer") {
            it.toIntOrNull()
        }
    }

    // for long integers
    fun readLong(prompt: String): Long {
        return readValue(prompt, "a valid long integer") {
            it.toLongOrNull()
        }
    }

    // for double floating point inputs
    fun readDouble(prompt: String): Double {
        return readValue(prompt, "a valid decimal number") {
            it.toDoubleOrNull()
        }
    }

    // for floating point numbers
    fun readFloat(prompt: String): Float {
        return readValue(prompt, "a valid decimal number") {
            it.toFloatOrNull()
        }
    }

    // for characters
    fun readChar(prompt: String): Char {
        return readValue(prompt, "a single character") {
            if (it.length == 1) it[0] else null
        }
    }

    // for a true or false statement
    fun readBoolean(prompt: String): Boolean {
        return readValue(prompt, "true or false") {
            when (it.lowercase()) {
                "true", "yes", "y" -> true
                "false", "no", "n" -> false
                else -> null
            }
        }
    }

    // REUSABLE INPUT HANDLER
    private fun <T : Any> readValue(
        prompt: String,
        expected: String,
        parser: (String) -> T?
    ): T {
        while (true) {
            print(prompt)

            val input = readLine()
                ?: throw IllegalStateException("Input stream closed.")

            val result = parser(input.trim())

            if (result != null) {
                return result
            }

            println("Invalid input. Please enter $expected.")
        }
    }
}
