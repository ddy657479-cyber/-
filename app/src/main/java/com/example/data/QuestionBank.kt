package com.example.data

object QuestionBank {
    private fun normalizeTier(items: List<QuizQuestion>): List<QuizQuestion> =
        items.take(100).mapIndexed { index, q -> q.copy(stageNumber = (index / 10) + 1) }

    private val allEasy: List<QuizQuestion> = normalizeTier(easyQuestions)
    private val allMedium: List<QuizQuestion> = normalizeTier(mediumQuestions)
    private val allHard: List<QuizQuestion> = normalizeTier(hardQuestions)
    private val allVeryHard: List<QuizQuestion> = normalizeTier(veryHardQuestions)
    private val allMaster: List<QuizQuestion> = normalizeTier(masterQuestions)
    private val allUltra: List<QuizQuestion> = normalizeTier(ultraQuestions)

    val allQuestions: List<QuizQuestion> =
        allEasy + allMedium + allHard + allVeryHard + allMaster + allUltra

    fun getQuestionsForDifficulty(difficulty: Difficulty): List<QuizQuestion> = when (difficulty) {
        Difficulty.EASY -> allEasy
        Difficulty.MEDIUM -> allMedium
        Difficulty.HARD -> allHard
        Difficulty.VERY_HARD -> allVeryHard
        Difficulty.MASTER -> allMaster
        Difficulty.ULTRA -> allUltra
    }

    fun getQuestionsForStage(difficulty: Difficulty, stageNumber: Int): List<QuizQuestion> {
        return getQuestionsForDifficulty(difficulty)
            .filter { it.stageNumber == stageNumber }
            .map { shuffleOptions(it) }
    }

    fun getQuickMixQuestions(
        count: Int = 12,
        allowedDifficulties: List<Difficulty> = Difficulty.entries
    ): List<QuizQuestion> {
        val poolDiffs = allowedDifficulties.ifEmpty { listOf(Difficulty.EASY) }
        val perDiff = maxOf(1, (count + poolDiffs.size - 1) / poolDiffs.size)
        val picked = poolDiffs.flatMap { diff ->
            getQuestionsForDifficulty(diff).shuffled().take(perDiff)
        }.toMutableList()
        if (picked.size < count) {
            val existingIds = picked.map { it.id }.toSet()
            val extra = poolDiffs
                .flatMap { getQuestionsForDifficulty(it) }
                .filterNot { it.id in existingIds }
                .shuffled()
                .take(count - picked.size)
            picked.addAll(extra)
        }
        return picked.shuffled().take(count).map { shuffleOptions(it) }
    }

    fun getQuestionCount(difficulty: Difficulty): Int = getQuestionsForDifficulty(difficulty).size

    fun getTotalQuestionCount(): Int = allQuestions.size

    private fun shuffleOptions(question: QuizQuestion): QuizQuestion {
        val correctText = question.options[question.correctIndex]
        val shuffled = question.options.shuffled()
        val newCorrectIndex = shuffled.indexOf(correctText)
        return question.copy(options = shuffled, correctIndex = newCorrectIndex)
    }
}
