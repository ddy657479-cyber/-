package com.example.data

object RiddleBank {
    const val RIDDLES_PER_TIER = 100
    const val STAGES_PER_TIER = 10

    private fun buildTier(diff: Difficulty, curated: List<QuizQuestion>): List<QuizQuestion> {
        val needed = (RIDDLES_PER_TIER - curated.size).coerceAtLeast(0)
        val combined = (curated + RiddleGenerator.generateForTier(diff, needed)).take(RIDDLES_PER_TIER)
        return combined.mapIndexed { index, q -> q.copy(stageNumber = (index / 10) + 1) }
    }

    val allRiddles: List<QuizQuestion> = buildList {
        addAll(buildTier(Difficulty.EASY, easyRiddles))
        addAll(buildTier(Difficulty.MEDIUM, mediumRiddles))
        addAll(buildTier(Difficulty.HARD, hardRiddles))
        addAll(buildTier(Difficulty.VERY_HARD, veryHardRiddles))
        addAll(buildTier(Difficulty.MASTER, masterRiddles))
        addAll(buildTier(Difficulty.ULTRA, ultraRiddles))
    }

    private val byDifficulty: Map<Difficulty, List<QuizQuestion>> = allRiddles.groupBy { it.difficulty }

    fun getRiddlesForDifficulty(difficulty: Difficulty): List<QuizQuestion> =
        byDifficulty[difficulty].orEmpty()

    fun getRiddleCount(difficulty: Difficulty): Int = byDifficulty[difficulty]?.size ?: 0

    fun getTotalRiddleCount(): Int = allRiddles.size

    fun getRiddlesForStage(difficulty: Difficulty, stageNumber: Int): List<QuizQuestion> =
        getRiddlesForDifficulty(difficulty)
            .filter { it.stageNumber == stageNumber }
            .map { shuffleOptionsKeepingAnswer(it) }

    fun getQuickMixRiddles(
        count: Int = 10,
        allowedDifficulties: Collection<Difficulty> = Difficulty.entries
    ): List<QuizQuestion> {
        val pool = allRiddles.filter { it.difficulty in allowedDifficulties }
        if (pool.isEmpty()) return emptyList()
        return pool.shuffled().take(count).map { shuffleOptionsKeepingAnswer(it) }
    }

    private fun shuffleOptionsKeepingAnswer(q: QuizQuestion): QuizQuestion {
        if (q.visualPuzzle is VisualPuzzleSpec.OddOneOut) return q
        val indexed = q.options.mapIndexed { idx, value -> idx to value }.shuffled()
        val newCorrectIndex = indexed.indexOfFirst { it.first == q.correctIndex }
        return q.copy(
            options = indexed.map { it.second },
            correctIndex = newCorrectIndex
        )
    }

    /** Exact mathematical count for NestedSquaresGrid (sum of k^2 for k=1..n). */
    fun countNestedSquares(gridSize: Int): Int =
        (1..gridSize).sumOf { it * it }

    /** Exact mathematical count for DividedTriangle. */
    fun countDividedTriangles(verticalSlices: Int, horizontalLevels: Int): Int =
        horizontalLevels * verticalSlices * (verticalSlices + 1) / 2
}
