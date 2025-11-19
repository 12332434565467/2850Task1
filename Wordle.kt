import java.io.File
import kotlin.random.Random
import kotlin.system.exitProcess

private const val WORD_LENGTH = 5

fun isValid(word: String): Boolean = word.length == WORD_LENGTH && word.all { it.isLetter() }

fun readWordList(filename: String): MutableList<String> = File(filename)
    .readLines()
    .map { it.trim().lowercase() }
    .filter { isValid(it) }
    .toMutableList()

fun pickRandomWord(words: MutableList<String>): String {
    if (words.isEmpty()) {
        println("No more words available.")
        exitProcess(0)
    }
    val index = Random.nextInt(words.size)
    return words.removeAt(index)
}

fun obtainGuess(attempt: Int): String {
    while (true) {
        print("Attempt $attempt: ")
        val input = readLine()?.trim()?.lowercase() ?: ""
        if (isValid(input)) {
            return input
        } else {
            println("Invalid word! Please enter a $WORD_LENGTH-letter word.")
        }
    }
}

fun evaluateGuess(guess: String, target: String): List<Int> = guess.mapIndexed { i, c ->
    if (c == target[i]) 1 else 0
}

fun displayGuess(guess: String, matches: List<Int>) {
    val display = guess
        .mapIndexed { i, c ->
            if (matches[i] == 1) c else '?'
        }.joinToString("")
    println(display)
}
