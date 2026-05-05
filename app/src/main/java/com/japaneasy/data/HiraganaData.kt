package com.japaneasy.data

data class HiraganaChar(
    val symbol: String,
    val romaji: String,
    val group: String
)

val ALL_HIRAGANA = listOf(
    HiraganaChar("あ", "a", "Vocales"),
    HiraganaChar("い", "i", "Vocales"),
    HiraganaChar("う", "u", "Vocales"),
    HiraganaChar("え", "e", "Vocales"),
    HiraganaChar("お", "o", "Vocales"),
    HiraganaChar("か", "ka", "K"),
    HiraganaChar("き", "ki", "K"),
    HiraganaChar("く", "ku", "K"),
    HiraganaChar("け", "ke", "K"),
    HiraganaChar("こ", "ko", "K"),
    HiraganaChar("さ", "sa", "S"),
    HiraganaChar("し", "shi", "S"),
    HiraganaChar("す", "su", "S"),
    HiraganaChar("せ", "se", "S"),
    HiraganaChar("そ", "so", "S"),
    HiraganaChar("た", "ta", "T"),
    HiraganaChar("ち", "chi", "T"),
    HiraganaChar("つ", "tsu", "T"),
    HiraganaChar("て", "te", "T"),
    HiraganaChar("と", "to", "T"),
    HiraganaChar("な", "na", "N"),
    HiraganaChar("に", "ni", "N"),
    HiraganaChar("ぬ", "nu", "N"),
    HiraganaChar("ね", "ne", "N"),
    HiraganaChar("の", "no", "N"),
    HiraganaChar("は", "ha", "H"),
    HiraganaChar("ひ", "hi", "H"),
    HiraganaChar("ふ", "fu", "H"),
    HiraganaChar("へ", "he", "H"),
    HiraganaChar("ほ", "ho", "H"),
    HiraganaChar("ま", "ma", "M"),
    HiraganaChar("み", "mi", "M"),
    HiraganaChar("む", "mu", "M"),
    HiraganaChar("め", "me", "M"),
    HiraganaChar("も", "mo", "M"),
    HiraganaChar("や", "ya", "Y"),
    HiraganaChar("ゆ", "yu", "Y"),
    HiraganaChar("よ", "yo", "Y"),
    HiraganaChar("ら", "ra", "R"),
    HiraganaChar("り", "ri", "R"),
    HiraganaChar("る", "ru", "R"),
    HiraganaChar("れ", "re", "R"),
    HiraganaChar("ろ", "ro", "R"),
    HiraganaChar("わ", "wa", "W"),
    HiraganaChar("を", "wo", "W"),
    HiraganaChar("ん", "n", "N-final")
)

enum class Difficulty(
    val label: String,
    val symbolCount: Int,
    val questionCount: Int,
    val timeLimitSeconds: Int,
    val description: String
) {
    EASY("Fácil", 3, 7, 120, "3 símbolos · 7 preguntas"),
    MEDIUM("Medio", 6, 10, 180, "6 símbolos · 10 preguntas"),
    HARD("Difícil", 9, 10, 240, "9 símbolos · 10 preguntas")
}

data class Question(
    val correct: HiraganaChar,
    val options: List<HiraganaChar>
)

fun buildQuestions(difficulty: Difficulty): Pair<List<HiraganaChar>, List<Question>> {
    val pool = ALL_HIRAGANA.shuffled().take(difficulty.symbolCount)
    val questions = mutableListOf<Question>()
    val repeated = (pool * ((difficulty.questionCount / pool.size) + 1)).shuffled().take(difficulty.questionCount)
    for (correct in repeated) {
        val wrong = (pool - correct).shuffled().take(2)
        val options = (wrong + correct).shuffled()
        questions.add(Question(correct, options))
    }
    return Pair(pool, questions)
}

private operator fun <T> List<T>.times(n: Int): List<T> {
    val result = mutableListOf<T>()
    repeat(n) { result.addAll(this) }
    return result
}
