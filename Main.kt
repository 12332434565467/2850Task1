fun main() {
    val words = readWordList("data/words.txt")
    val target = pickRandomWord(words)
    val maxAttempts = 10

    println("Welcome to Wordle!")
    println("Guess the 5-letter word. You have $maxAttempts attempts.")
    println()

    for (attempt in 1..maxAttempts) {
        val guess = obtainGuess(attempt)
        val matches = evaluateGuess(guess, target)
        displayGuess(guess, matches)

        if (guess == target) {
            println("Congratulations! You guessed the word '$target' in $attempt attempts!")
            return
        }
        println()
    }

    println("Sorry, you've run out of guesses. The word was '$target'.")
}
