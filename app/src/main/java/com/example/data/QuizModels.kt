package com.example.data

enum class Difficulty(
    val key: String,
    val labelAr: String,
    val pointsPerCorrect: Int,
    val timerSeconds: Int,
    val stageCount: Int = 10
) {
    EASY("easy", "سهل", 100, 25, 10),
    MEDIUM("medium", "متوسط", 150, 22, 10),
    HARD("hard", "صعب", 220, 20, 10),
    VERY_HARD("very_hard", "صعب جداً", 300, 18, 10),
    MASTER("master", "ماستر", 420, 16, 10),
    ULTRA("ultra", "أولترا", 600, 15, 10);

    fun previous(): Difficulty? = if (ordinal > 0) entries[ordinal - 1] else null

    fun next(): Difficulty? = if (ordinal < entries.lastIndex) entries[ordinal + 1] else null

    companion object {
        fun fromKey(key: String): Difficulty = entries.firstOrNull { it.key == key } ?: EASY
    }
}

enum class QuizCategory(val labelAr: String) {
    GEOGRAPHY("جغرافيا"),
    HISTORY("تاريخ"),
    SCIENCE("علوم"),
    ISLAMIC("ثقافة إسلامية"),
    LITERATURE("أدب ولغة"),
    SPORTS("رياضة"),
    SPACE("فضاء وفلك"),
    TECH("تقنية"),
    NATURE("طبيعة"),
    ARTS("فنون ومعارف")
}

data class QuizQuestion(
    val id: String,
    val difficulty: Difficulty,
    val stageNumber: Int,
    val category: QuizCategory,
    val text: String,
    val options: List<String>,
    val correctIndex: Int,
    val fact: String,
    val visualPuzzle: VisualPuzzleSpec? = null,
    val riddleKind: RiddleKind? = null
)

data class StageInfo(
    val difficulty: Difficulty,
    val stageNumber: Int,
    val questionCount: Int,
    val isUnlocked: Boolean,
    val stars: Int,
    val bestScore: Int,
    val bestCorrect: Int,
    val timesPlayed: Int
)

data class AnswerReviewItem(
    val question: QuizQuestion,
    val selectedIndex: Int?,
    val isSkipped: Boolean,
    val isCorrect: Boolean
)

data class AchievementInfo(
    val id: String,
    val titleAr: String,
    val descriptionAr: String,
    val iconKey: String,
    val isUnlocked: Boolean,
    val progressText: String
)

data class PlayerRank(
    val titleAr: String,
    val nextRankTitleAr: String?,
    val minXp: Int,
    val nextXp: Int?,
    val progress: Float
) {
    companion object {
        private val ranks = listOf(
            0 to "مبتدئ المعرفة",
            1500 to "باحث طموح",
            4500 to "مفكّر لامع",
            9000 to "حكيم العصر",
            16000 to "عالم متمرّس",
            28000 to "أسطورة التاج",
            48000 to "سيد الماستر",
            78000 to "عبقري الأولترا",
            120000 to "إمبراطور المعرفة"
        )

        fun fromXp(xp: Int): PlayerRank {
            var currentIndex = 0
            for (i in ranks.indices) {
                if (xp >= ranks[i].first) currentIndex = i
            }
            val current = ranks[currentIndex]
            val next = ranks.getOrNull(currentIndex + 1)
            val progress = if (next == null) {
                1f
            } else {
                ((xp - current.first).toFloat() / (next.first - current.first).toFloat()).coerceIn(0f, 1f)
            }
            return PlayerRank(
                titleAr = current.second,
                nextRankTitleAr = next?.second,
                minXp = current.first,
                nextXp = next?.first,
                progress = progress
            )
        }
    }
}
