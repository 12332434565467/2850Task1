import kotlin.test.Test
import kotlin.test.assertEquals

class WordleTest {
    @Test
    fun testIsValid() {
        assertEquals(true, isValid("apple"))
        assertEquals(false, isValid("appl"))
    }

    @Test
    fun testEvaluateGuess() {
        val target = "apple"
        val guess = "apron"
        val result = evaluateGuess(guess, target)
        assertEquals(listOf(1, 1, 0, 0, 0), result)
    }

    @Test
    fun testPickRandomWord() {
        val words = mutableListOf("apple", "grape")
        val word = pickRandomWord(words)
        assertEquals(true, word == "apple" || word == "grape")
    }

    @Test
    fun testReadWordList() {
        val words = readWordList("data/words.txt")
        assertEquals(true, words.isNotEmpty())
    }
}
