package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class QuizRepository(private val dao: QuizDao) {
    val allStageProgress: Flow<List<StageProgressEntity>> = dao.observeAllStages()
    val playerProfile: Flow<PlayerProfileEntity> = dao.observeProfile().map { it ?: PlayerProfileEntity() }

    suspend fun recordStageCompletion(
        difficulty: Difficulty,
        stageNumber: Int,
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
        starsEarned: Int,
        roundBestStreak: Int,
        endingStreak: Int,
        isQuickMix: Boolean,
        isRiddle: Boolean = false
    ) {
        val currentProfile = dao.getProfile() ?: PlayerProfileEntity()
        val updatedProfile = currentProfile.copy(
            totalXp = currentProfile.totalXp + score,
            totalAnswered = currentProfile.totalAnswered + totalQuestions,
            totalCorrect = currentProfile.totalCorrect + correctCount,
            bestStreak = maxOf(currentProfile.bestStreak, roundBestStreak),
            currentStreak = endingStreak,
            quickMixPlayed = currentProfile.quickMixPlayed + if (isQuickMix) 1 else 0
        )
        dao.upsertProfile(updatedProfile)

        if (!isQuickMix && stageNumber > 0) {
            val key = if (isRiddle) riddleStageKey(difficulty, stageNumber) else stageKey(difficulty, stageNumber)
            val diffKey = if (isRiddle) "riddle_${difficulty.key}" else difficulty.key
            val existing = dao.getStage(key)
            val updatedStage = StageProgressEntity(
                stageKey = key,
                difficultyKey = diffKey,
                stageNumber = stageNumber,
                stars = maxOf(existing?.stars ?: 0, starsEarned),
                bestScore = maxOf(existing?.bestScore ?: 0, score),
                bestCorrect = maxOf(existing?.bestCorrect ?: 0, correctCount),
                timesPlayed = (existing?.timesPlayed ?: 0) + 1
            )
            dao.upsertStage(updatedStage)
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        val current = dao.getProfile() ?: PlayerProfileEntity()
        dao.upsertProfile(current.copy(soundEnabled = enabled))
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        val current = dao.getProfile() ?: PlayerProfileEntity()
        dao.upsertProfile(current.copy(hapticsEnabled = enabled))
    }

    suspend fun resetAllProgress() {
        val current = dao.getProfile() ?: PlayerProfileEntity()
        dao.clearStages()
        dao.upsertProfile(
            PlayerProfileEntity(
                soundEnabled = current.soundEnabled,
                hapticsEnabled = current.hapticsEnabled
            )
        )
    }

    companion object {
        fun stageKey(difficulty: Difficulty, stageNumber: Int): String = "${difficulty.key}_$stageNumber"
        fun riddleStageKey(difficulty: Difficulty, stageNumber: Int): String = "riddle_${difficulty.key}_$stageNumber"
    }
}
