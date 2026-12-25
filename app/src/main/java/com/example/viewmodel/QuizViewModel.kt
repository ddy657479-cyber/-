package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffects
import com.example.data.AchievementInfo
import com.example.data.AnswerReviewItem
import com.example.data.Difficulty
import com.example.data.PlayerProfileEntity
import com.example.data.PlayerRank
import com.example.data.QuestionBank
import com.example.data.QuizDatabase
import com.example.data.QuizQuestion
import com.example.data.QuizRepository
import com.example.data.RiddleBank
import com.example.data.StageInfo
import com.example.data.StageProgressEntity
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface AppScreen {
    data object Home : AppScreen
    data object Stages : AppScreen
    data object Riddles : AppScreen
    data object Stats : AppScreen
    data object Quiz : AppScreen
    data object Result : AppScreen
}

data class ActiveQuizState(
    val difficulty: Difficulty = Difficulty.EASY,
    val stageNumber: Int = 1,
    val isQuickMix: Boolean = false,
    val isRiddle: Boolean = false,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val timeRemaining: Int = 25,
    val maxTimeForQuestion: Int = 25,
    val selectedOptionIndex: Int? = null,
    val isAnswered: Boolean = false,
    val answerRevealed: Boolean = false,
    val isTimedOut: Boolean = false,
    val isSkipped: Boolean = false,
    val currentQuestionRetries: Int = 0,
    val retriedIndices: Set<Int> = emptySet(),
    val eliminatedOptions: Set<Int> = emptySet(),
    val fiftyUsed: Boolean = false,
    val skipUsed: Boolean = false,
    val timeBoostUsed: Boolean = false,
    val roundScore: Int = 0,
    val lastPointsDelta: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val skippedCount: Int = 0,
    val currentStreak: Int = 0,
    val roundBestStreak: Int = 0,
    val reviewItems: List<AnswerReviewItem> = emptyList(),
    val confettiTrigger: Int = 0,
    val shakeTrigger: Int = 0
) {
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val totalQuestions: Int get() = questions.size
    val isLastQuestion: Boolean get() = currentIndex >= questions.lastIndex
    val isCurrentCorrect: Boolean
        get() = currentQuestion != null && selectedOptionIndex == currentQuestion?.correctIndex
    val progressFraction: Float
        get() = if (questions.isEmpty()) 0f else (currentIndex + if (isAnswered && (isCurrentCorrect || answerRevealed)) 1 else 0).toFloat() / questions.size.toFloat()
}

data class ResultSummaryState(
    val difficulty: Difficulty = Difficulty.EASY,
    val stageNumber: Int = 1,
    val isQuickMix: Boolean = false,
    val isRiddle: Boolean = false,
    val score: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val skippedCount: Int = 0,
    val totalQuestions: Int = 10,
    val accuracyPercent: Int = 0,
    val starsEarned: Int = 0,
    val roundBestStreak: Int = 0,
    val unlockedNextStage: Boolean = false,
    val unlockedNextTier: Difficulty? = null,
    val hasNextStage: Boolean = false,
    val reviewItems: List<AnswerReviewItem> = emptyList()
)

data class AppUiState(
    val currentScreen: AppScreen = AppScreen.Home,
    val selectedDifficulty: Difficulty = Difficulty.EASY,
    val selectedRiddleDifficulty: Difficulty = Difficulty.EASY,
    val profile: PlayerProfileEntity = PlayerProfileEntity(),
    val rank: PlayerRank = PlayerRank.fromXp(0),
    val stagesByDifficulty: Map<Difficulty, List<StageInfo>> = emptyMap(),
    val unlockedDifficulties: Set<Difficulty> = setOf(Difficulty.EASY),
    val riddleStagesByDifficulty: Map<Difficulty, List<StageInfo>> = emptyMap(),
    val unlockedRiddleDifficulties: Set<Difficulty> = setOf(Difficulty.EASY),
    val lockMessage: String? = null,
    val totalStarsEarned: Int = 0,
    val totalStarsMax: Int = 180,
    val completedStagesCount: Int = 0,
    val totalStagesCount: Int = 60,
    val totalQuestionCount: Int = QuestionBank.getTotalQuestionCount(),
    val riddleStarsEarned: Int = 0,
    val riddleStarsMax: Int = 180,
    val riddleCompletedStagesCount: Int = 0,
    val riddleTotalStagesCount: Int = 60,
    val totalRiddleCount: Int = RiddleBank.getTotalRiddleCount(),
    val achievements: List<AchievementInfo> = emptyList(),
    val activeQuiz: ActiveQuizState = ActiveQuizState(),
    val lastResult: ResultSummaryState = ResultSummaryState()
)

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = QuizDatabase.getInstance(application).quizDao()
    private val repository = QuizRepository(dao)
    private val soundEffects = SoundEffects()

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var latestStagesMap: Map<String, StageProgressEntity> = emptyMap()
    private var latestProfile: PlayerProfileEntity = PlayerProfileEntity()

    init {
        viewModelScope.launch {
            repository.allStageProgress.collect { list ->
                latestStagesMap = list.associateBy { it.stageKey }
                recomputeDashboard()
            }
        }
        viewModelScope.launch {
            repository.playerProfile.collect { profile ->
                latestProfile = profile
                recomputeDashboard()
            }
        }
        recomputeDashboard()
    }

    private fun isTierCompleted(difficulty: Difficulty): Boolean {
        return (1..difficulty.stageCount).all { stageNum ->
            (latestStagesMap[QuizRepository.stageKey(difficulty, stageNum)]?.stars ?: 0) >= 1
        }
    }

    private fun isRiddleTierCompleted(difficulty: Difficulty): Boolean {
        return (1..RiddleBank.STAGES_PER_TIER).all { stageNum ->
            (latestStagesMap[QuizRepository.riddleStageKey(difficulty, stageNum)]?.stars ?: 0) >= 1
        }
    }

    private fun computeUnlockedDifficulties(): Set<Difficulty> {
        val unlocked = mutableSetOf(Difficulty.EASY)
        for (i in 1 until Difficulty.entries.size) {
            val prev = Difficulty.entries[i - 1]
            val current = Difficulty.entries[i]
            if (prev in unlocked && isTierCompleted(prev)) {
                unlocked.add(current)
            }
        }
        return unlocked
    }

    private fun computeUnlockedRiddleDifficulties(): Set<Difficulty> {
        val unlocked = mutableSetOf(Difficulty.EASY)
        for (i in 1 until Difficulty.entries.size) {
            val prev = Difficulty.entries[i - 1]
            val current = Difficulty.entries[i]
            if (prev in unlocked && isRiddleTierCompleted(prev)) {
                unlocked.add(current)
            }
        }
        return unlocked
    }

    private fun timeLimitForQuestion(question: QuizQuestion, isQuickMix: Boolean, isRiddle: Boolean): Int {
        val base = if (isQuickMix) 24 else question.difficulty.timerSeconds
        return when {
            question.visualPuzzle != null -> base + 12
            isRiddle -> base + 8
            else -> base
        }
    }

    private fun recomputeDashboard() {
        // Trivia stages & sequential unlocks
        val unlockedDifficulties = computeUnlockedDifficulties()
        val stagesByDifficulty = Difficulty.entries.associateWith { diff ->
            val diffQuestions = QuestionBank.getQuestionsForDifficulty(diff)
            val isTierUnlocked = diff in unlockedDifficulties
            (1..diff.stageCount).map { stageNum ->
                val key = QuizRepository.stageKey(diff, stageNum)
                val progress = latestStagesMap[key]
                val prevKey = QuizRepository.stageKey(diff, stageNum - 1)
                val prevStars = latestStagesMap[prevKey]?.stars ?: 0
                val isUnlocked = isTierUnlocked && (stageNum == 1 || prevStars >= 1)
                StageInfo(
                    difficulty = diff,
                    stageNumber = stageNum,
                    questionCount = diffQuestions.count { it.stageNumber == stageNum },
                    isUnlocked = isUnlocked,
                    stars = progress?.stars ?: 0,
                    bestScore = progress?.bestScore ?: 0,
                    bestCorrect = progress?.bestCorrect ?: 0,
                    timesPlayed = progress?.timesPlayed ?: 0
                )
            }
        }

        // Riddles stages & independent sequential unlocks
        val unlockedRiddleDifficulties = computeUnlockedRiddleDifficulties()
        val riddleStagesByDifficulty = Difficulty.entries.associateWith { diff ->
            val diffRiddles = RiddleBank.getRiddlesForDifficulty(diff)
            val isTierUnlocked = diff in unlockedRiddleDifficulties
            (1..RiddleBank.STAGES_PER_TIER).map { stageNum ->
                val key = QuizRepository.riddleStageKey(diff, stageNum)
                val progress = latestStagesMap[key]
                val prevKey = QuizRepository.riddleStageKey(diff, stageNum - 1)
                val prevStars = latestStagesMap[prevKey]?.stars ?: 0
                val isUnlocked = isTierUnlocked && (stageNum == 1 || prevStars >= 1)
                StageInfo(
                    difficulty = diff,
                    stageNumber = stageNum,
                    questionCount = diffRiddles.count { it.stageNumber == stageNum },
                    isUnlocked = isUnlocked,
                    stars = progress?.stars ?: 0,
                    bestScore = progress?.bestScore ?: 0,
                    bestCorrect = progress?.bestCorrect ?: 0,
                    timesPlayed = progress?.timesPlayed ?: 0
                )
            }
        }

        val allStages = stagesByDifficulty.values.flatten()
        val totalStars = allStages.sumOf { it.stars }
        val completedStages = allStages.count { it.stars >= 1 }

        val allRiddleStages = riddleStagesByDifficulty.values.flatten()
        val riddleStars = allRiddleStages.sumOf { it.stars }
        val riddleCompletedStages = allRiddleStages.count { it.stars >= 1 }

        val easyCompleted = stagesByDifficulty[Difficulty.EASY].orEmpty().count { it.stars >= 1 }
        val medCompleted = stagesByDifficulty[Difficulty.MEDIUM].orEmpty().count { it.stars >= 1 }
        val hardCompleted = stagesByDifficulty[Difficulty.HARD].orEmpty().count { it.stars >= 1 }
        val veryHardCompleted = stagesByDifficulty[Difficulty.VERY_HARD].orEmpty().count { it.stars >= 1 }
        val masterCompleted = stagesByDifficulty[Difficulty.MASTER].orEmpty().count { it.stars >= 1 }
        val ultraCompleted = stagesByDifficulty[Difficulty.ULTRA].orEmpty().count { it.stars >= 1 }
        val threeStarStages = allStages.count { it.stars == 3 }
        val accuracy = if (latestProfile.totalAnswered > 0) {
            (latestProfile.totalCorrect * 100) / latestProfile.totalAnswered
        } else 0

        val achievements = listOf(
            AchievementInfo("first_step", "الخطوة الأولى", "أكمل أول مرحلة بنجاح", "rocket", completedStages >= 1, "$completedStages / 1"),
            AchievementInfo("riddle_starter", "حلّال الألغاز", "أكمل أول مرحلة ألغاز بنجاح", "diamond", riddleCompletedStages >= 1, "$riddleCompletedStages / 1"),
            AchievementInfo("streak_5", "شعلة الذكاء", "أجب 5 أسئلة متتالية صحيحة", "flame", latestProfile.bestStreak >= 5, "${latestProfile.bestStreak.coerceAtMost(5)} / 5"),
            AchievementInfo("perfectionist", "تاج الكمال", "احصل على 3 نجوم في مرحلة كاملة", "crown", threeStarStages >= 1, "$threeStarStages / 1"),
            AchievementInfo("easy_master", "فارس البداية", "أكمل 5 مراحل في المستوى السهل", "easy", easyCompleted >= 5, "$easyCompleted / 5"),
            AchievementInfo("medium_master", "سيد المعرفة", "أكمل 5 مراحل في المستوى المتوسط", "medium", medCompleted >= 5, "$medCompleted / 5"),
            AchievementInfo("hard_hero", "قاهر الصعاب", "أكمل 3 مراحل في المستوى الصعب", "hard", hardCompleted >= 3, "$hardCompleted / 3"),
            AchievementInfo("very_hard_ace", "فارس التحدّي", "أكمل مرحلة في «صعب جداً»", "very_hard", veryHardCompleted >= 1, "$veryHardCompleted / 1"),
            AchievementInfo("master_sage", "حكيم الماستر", "أكمل مرحلة في مستوى «ماستر»", "master", masterCompleted >= 1, "$masterCompleted / 1"),
            AchievementInfo("ultra_legend", "أسطورة الأولترا", "اجتز مرحلة من المستحيل في «أولترا»", "ultra", ultraCompleted >= 1, "$ultraCompleted / 1"),
            AchievementInfo("scholar_100", "موسوعة متحركة", "أجب بشكل صحيح على 100 سؤال", "book", latestProfile.totalCorrect >= 100, "${latestProfile.totalCorrect.coerceAtMost(100)} / 100"),
            AchievementInfo("scholar_300", "عقل نادر", "أجب بشكل صحيح على 300 سؤال", "diamond", latestProfile.totalCorrect >= 300, "${latestProfile.totalCorrect.coerceAtMost(300)} / 300"),
            AchievementInfo("sharp_mind", "دقة ملكية", "حقق نسبة دقة 85% مع 30 سؤالاً فأكثر", "crown", latestProfile.totalAnswered >= 30 && accuracy >= 85, if (latestProfile.totalAnswered >= 30) "$accuracy%" else "${latestProfile.totalAnswered}/30")
        )

        _uiState.update { state ->
            val safeSelectedDifficulty = if (state.selectedDifficulty in unlockedDifficulties) state.selectedDifficulty else Difficulty.EASY
            val safeSelectedRiddleDifficulty = if (state.selectedRiddleDifficulty in unlockedRiddleDifficulties) state.selectedRiddleDifficulty else Difficulty.EASY
            state.copy(
                selectedDifficulty = safeSelectedDifficulty,
                selectedRiddleDifficulty = safeSelectedRiddleDifficulty,
                profile = latestProfile,
                rank = PlayerRank.fromXp(latestProfile.totalXp),
                stagesByDifficulty = stagesByDifficulty,
                unlockedDifficulties = unlockedDifficulties,
                riddleStagesByDifficulty = riddleStagesByDifficulty,
                unlockedRiddleDifficulties = unlockedRiddleDifficulties,
                totalStarsEarned = totalStars,
                totalStarsMax = allStages.size * 3,
                completedStagesCount = completedStages,
                totalStagesCount = allStages.size,
                riddleStarsEarned = riddleStars,
                riddleStarsMax = allRiddleStages.size * 3,
                riddleCompletedStagesCount = riddleCompletedStages,
                riddleTotalStagesCount = allRiddleStages.size,
                achievements = achievements
            )
        }
    }

    fun navigateTo(screen: AppScreen) {
        if (screen != AppScreen.Quiz) stopTimer()
        if (latestProfile.soundEnabled) soundEffects.playClick()
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun clearLockMessage() {
        _uiState.update { it.copy(lockMessage = null) }
    }

    fun selectDifficulty(difficulty: Difficulty, openStagesScreen: Boolean = false) {
        if (difficulty !in _uiState.value.unlockedDifficulties) {
            val prev = difficulty.previous()
            val message = if (prev != null) {
                "أكمل جميع مراحل «${prev.labelAr}» لفتح مستوى «${difficulty.labelAr}»"
            } else "هذا المستوى مغلق حالياً"
            if (latestProfile.soundEnabled) soundEffects.playWrong()
            _uiState.update { it.copy(lockMessage = message) }
            return
        }
        if (latestProfile.soundEnabled) soundEffects.playClick()
        _uiState.update {
            it.copy(
                selectedDifficulty = difficulty,
                lockMessage = null,
                currentScreen = if (openStagesScreen) AppScreen.Stages else it.currentScreen
            )
        }
    }

    fun selectRiddleDifficulty(difficulty: Difficulty) {
        if (difficulty !in _uiState.value.unlockedRiddleDifficulties) {
            val prev = difficulty.previous()
            val message = if (prev != null) {
                "أكمل جميع مراحل ألغاز «${prev.labelAr}» لفتح مستوى «${difficulty.labelAr}»"
            } else "مستوى الألغاز هذا مغلق حالياً"
            if (latestProfile.soundEnabled) soundEffects.playWrong()
            _uiState.update { it.copy(lockMessage = message) }
            return
        }
        if (latestProfile.soundEnabled) soundEffects.playClick()
        _uiState.update { it.copy(selectedRiddleDifficulty = difficulty, lockMessage = null) }
    }

    fun continueNextAvailableStage() {
        for (diff in Difficulty.entries) {
            if (diff !in _uiState.value.unlockedDifficulties) continue
            val stages = _uiState.value.stagesByDifficulty[diff].orEmpty()
            val next = stages.firstOrNull { it.isUnlocked && it.stars == 0 }
            if (next != null) {
                startStage(diff, next.stageNumber)
                return
            }
        }
        startQuickMix()
    }

    fun startStage(difficulty: Difficulty, stageNumber: Int) {
        if (difficulty !in _uiState.value.unlockedDifficulties) {
            selectDifficulty(difficulty, openStagesScreen = false)
            return
        }
        val stageInfo = _uiState.value.stagesByDifficulty[difficulty]
            ?.firstOrNull { it.stageNumber == stageNumber }
        if (stageInfo != null && !stageInfo.isUnlocked) return

        val questions = QuestionBank.getQuestionsForStage(difficulty, stageNumber)
        if (questions.isEmpty()) return
        if (latestProfile.soundEnabled) soundEffects.playClick()
        val timeLimit = timeLimitForQuestion(questions.first(), isQuickMix = false, isRiddle = false)
        _uiState.update {
            it.copy(
                selectedDifficulty = difficulty,
                currentScreen = AppScreen.Quiz,
                activeQuiz = ActiveQuizState(
                    difficulty = difficulty,
                    stageNumber = stageNumber,
                    isQuickMix = false,
                    isRiddle = false,
                    questions = questions,
                    currentIndex = 0,
                    timeRemaining = timeLimit,
                    maxTimeForQuestion = timeLimit
                )
            )
        }
        startTimer()
    }

    fun startRiddleStage(difficulty: Difficulty, stageNumber: Int) {
        if (difficulty !in _uiState.value.unlockedRiddleDifficulties) {
            selectRiddleDifficulty(difficulty)
            return
        }
        val stageInfo = _uiState.value.riddleStagesByDifficulty[difficulty]
            ?.firstOrNull { it.stageNumber == stageNumber }
        if (stageInfo != null && !stageInfo.isUnlocked) return

        val riddles = RiddleBank.getRiddlesForStage(difficulty, stageNumber)
        if (riddles.isEmpty()) return
        if (latestProfile.soundEnabled) soundEffects.playClick()
        val timeLimit = timeLimitForQuestion(riddles.first(), isQuickMix = false, isRiddle = true)
        _uiState.update {
            it.copy(
                selectedRiddleDifficulty = difficulty,
                currentScreen = AppScreen.Quiz,
                activeQuiz = ActiveQuizState(
                    difficulty = difficulty,
                    stageNumber = stageNumber,
                    isQuickMix = false,
                    isRiddle = true,
                    questions = riddles,
                    currentIndex = 0,
                    timeRemaining = timeLimit,
                    maxTimeForQuestion = timeLimit
                )
            )
        }
        startTimer()
    }

    fun startQuickMix() {
        val allowed = _uiState.value.unlockedDifficulties.toList()
        val questions = QuestionBank.getQuickMixQuestions(12, allowed)
        if (questions.isEmpty()) return
        if (latestProfile.soundEnabled) soundEffects.playClick()
        val mixDiff = allowed.maxByOrNull { it.ordinal } ?: Difficulty.EASY
        val timeLimit = timeLimitForQuestion(questions.first(), isQuickMix = true, isRiddle = false)
        _uiState.update {
            it.copy(
                currentScreen = AppScreen.Quiz,
                activeQuiz = ActiveQuizState(
                    difficulty = mixDiff,
                    stageNumber = 0,
                    isQuickMix = true,
                    isRiddle = false,
                    questions = questions,
                    currentIndex = 0,
                    timeRemaining = timeLimit,
                    maxTimeForQuestion = timeLimit
                )
            )
        }
        startTimer()
    }

    fun startRiddleQuickMix() {
        val allowed = _uiState.value.unlockedRiddleDifficulties.toList()
        val riddles = RiddleBank.getQuickMixRiddles(8, allowed)
        if (riddles.isEmpty()) return
        if (latestProfile.soundEnabled) soundEffects.playClick()
        val mixDiff = allowed.maxByOrNull { it.ordinal } ?: Difficulty.EASY
        val timeLimit = timeLimitForQuestion(riddles.first(), isQuickMix = true, isRiddle = true)
        _uiState.update {
            it.copy(
                currentScreen = AppScreen.Quiz,
                activeQuiz = ActiveQuizState(
                    difficulty = mixDiff,
                    stageNumber = 0,
                    isQuickMix = true,
                    isRiddle = true,
                    questions = riddles,
                    currentIndex = 0,
                    timeRemaining = timeLimit,
                    maxTimeForQuestion = timeLimit
                )
            )
        }
        startTimer()
    }

    private fun startTimer() {
        stopTimer()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val q = _uiState.value.activeQuiz
                if (_uiState.value.currentScreen != AppScreen.Quiz || q.isAnswered) break
                if (q.timeRemaining <= 1) {
                    onTimeOut()
                    break
                } else {
                    _uiState.update { state ->
                        state.copy(activeQuiz = state.activeQuiz.copy(timeRemaining = state.activeQuiz.timeRemaining - 1))
                    }
                }
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    fun selectAnswer(optionIndex: Int) {
        val quiz = _uiState.value.activeQuiz
        val question = quiz.currentQuestion ?: return
        if (quiz.isAnswered || optionIndex in quiz.eliminatedOptions) return
        stopTimer()

        val isCorrect = optionIndex == question.correctIndex
        val wasRetried = quiz.currentIndex in quiz.retriedIndices

        if (isCorrect) {
            val newStreak = if (wasRetried) quiz.currentStreak else quiz.currentStreak + 1
            val newBestStreak = maxOf(quiz.roundBestStreak, newStreak)
            val basePoints = if (wasRetried) question.difficulty.pointsPerCorrect / 2 else question.difficulty.pointsPerCorrect
            val speedBonus = quiz.timeRemaining * 4
            val streakBonus = if (wasRetried) 0 else (newStreak - 1).coerceAtLeast(0) * 20
            val delta = basePoints + speedBonus + streakBonus

            if (latestProfile.soundEnabled) soundEffects.playCorrect()

            val review = AnswerReviewItem(
                question = question,
                selectedIndex = optionIndex,
                isSkipped = false,
                isCorrect = true
            )

            _uiState.update { state ->
                state.copy(
                    activeQuiz = state.activeQuiz.copy(
                        selectedOptionIndex = optionIndex,
                        isAnswered = true,
                        answerRevealed = true,
                        isTimedOut = false,
                        isSkipped = false,
                        roundScore = state.activeQuiz.roundScore + delta,
                        lastPointsDelta = delta,
                        correctCount = state.activeQuiz.correctCount + 1,
                        currentStreak = newStreak,
                        roundBestStreak = newBestStreak,
                        reviewItems = state.activeQuiz.reviewItems + review,
                        confettiTrigger = state.activeQuiz.confettiTrigger + 1
                    )
                )
            }
        } else {
            // Wrong answer: don't spoil the correct answer yet — let user retry this question/riddle!
            if (latestProfile.soundEnabled) soundEffects.playWrong()
            _uiState.update { state ->
                state.copy(
                    activeQuiz = state.activeQuiz.copy(
                        selectedOptionIndex = optionIndex,
                        isAnswered = true,
                        answerRevealed = false,
                        isTimedOut = false,
                        isSkipped = false,
                        lastPointsDelta = 0,
                        currentStreak = 0,
                        shakeTrigger = state.activeQuiz.shakeTrigger + 1
                    )
                )
            }
        }
    }

    private fun onTimeOut() {
        val quiz = _uiState.value.activeQuiz
        if (quiz.isAnswered || quiz.currentQuestion == null) return
        if (latestProfile.soundEnabled) soundEffects.playWrong()

        _uiState.update { state ->
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    timeRemaining = 0,
                    selectedOptionIndex = null,
                    isAnswered = true,
                    answerRevealed = false,
                    isTimedOut = true,
                    lastPointsDelta = 0,
                    currentStreak = 0,
                    shakeTrigger = state.activeQuiz.shakeTrigger + 1
                )
            )
        }
    }

    /** Repeats the failed question or riddle right away with a fresh timer. */
    fun retryCurrentQuestion() {
        val quiz = _uiState.value.activeQuiz
        val question = quiz.currentQuestion ?: return
        if (!quiz.isAnswered || quiz.isCurrentCorrect) return
        if (latestProfile.soundEnabled) soundEffects.playClick()

        val timeLimit = timeLimitForQuestion(question, quiz.isQuickMix, quiz.isRiddle)
        _uiState.update { state ->
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    selectedOptionIndex = null,
                    isAnswered = false,
                    answerRevealed = false,
                    isTimedOut = false,
                    timeRemaining = timeLimit,
                    maxTimeForQuestion = timeLimit,
                    currentQuestionRetries = state.activeQuiz.currentQuestionRetries + 1,
                    retriedIndices = state.activeQuiz.retriedIndices + state.activeQuiz.currentIndex
                )
            )
        }
        startTimer()
    }

    /** Reveals the correct answer and records the miss so the player is never soft-locked. */
    fun revealAnswerForCurrent() {
        val quiz = _uiState.value.activeQuiz
        val question = quiz.currentQuestion ?: return
        if (!quiz.isAnswered || quiz.isCurrentCorrect || quiz.answerRevealed) return
        if (latestProfile.soundEnabled) soundEffects.playClick()

        val review = AnswerReviewItem(
            question = question,
            selectedIndex = quiz.selectedOptionIndex,
            isSkipped = false,
            isCorrect = false
        )
        _uiState.update { state ->
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    answerRevealed = true,
                    wrongCount = state.activeQuiz.wrongCount + 1,
                    reviewItems = state.activeQuiz.reviewItems + review
                )
            )
        }
    }

    fun useFiftyFifty() {
        val quiz = _uiState.value.activeQuiz
        val question = quiz.currentQuestion ?: return
        if (quiz.fiftyUsed || quiz.isAnswered) return
        if (latestProfile.soundEnabled) soundEffects.playClick()

        val wrongIndices = question.options.indices.filter { it != question.correctIndex }.shuffled().take(2).toSet()
        _uiState.update { state ->
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    fiftyUsed = true,
                    eliminatedOptions = wrongIndices
                )
            )
        }
    }

    fun useTimeBoost() {
        val quiz = _uiState.value.activeQuiz
        if (quiz.timeBoostUsed || quiz.isAnswered) return
        if (latestProfile.soundEnabled) soundEffects.playClick()

        _uiState.update { state ->
            val newTime = state.activeQuiz.timeRemaining + 15
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    timeBoostUsed = true,
                    timeRemaining = newTime,
                    maxTimeForQuestion = maxOf(state.activeQuiz.maxTimeForQuestion, newTime)
                )
            )
        }
    }

    fun useSkip() {
        val quiz = _uiState.value.activeQuiz
        val question = quiz.currentQuestion ?: return
        if (quiz.skipUsed || quiz.isAnswered) return
        stopTimer()
        if (latestProfile.soundEnabled) soundEffects.playClick()

        val review = AnswerReviewItem(
            question = question,
            selectedIndex = null,
            isSkipped = true,
            isCorrect = false
        )

        _uiState.update { state ->
            state.copy(
                activeQuiz = state.activeQuiz.copy(
                    skipUsed = true,
                    skippedCount = state.activeQuiz.skippedCount + 1,
                    reviewItems = state.activeQuiz.reviewItems + review
                )
            )
        }
        advanceToNext()
    }

    fun nextQuestion() {
        val quiz = _uiState.value.activeQuiz
        if (!quiz.isAnswered || (!quiz.isCurrentCorrect && !quiz.answerRevealed)) return
        if (latestProfile.soundEnabled && !quiz.isLastQuestion) soundEffects.playClick()
        advanceToNext()
    }

    private fun advanceToNext() {
        val quiz = _uiState.value.activeQuiz
        if (quiz.isLastQuestion) {
            finishQuiz()
        } else {
            val nextIdx = quiz.currentIndex + 1
            val nextQ = quiz.questions[nextIdx]
            val nextTime = timeLimitForQuestion(nextQ, quiz.isQuickMix, quiz.isRiddle)
            _uiState.update { state ->
                state.copy(
                    activeQuiz = state.activeQuiz.copy(
                        currentIndex = nextIdx,
                        timeRemaining = nextTime,
                        maxTimeForQuestion = nextTime,
                        selectedOptionIndex = null,
                        isAnswered = false,
                        answerRevealed = false,
                        isTimedOut = false,
                        isSkipped = false,
                        currentQuestionRetries = 0,
                        eliminatedOptions = emptySet(),
                        lastPointsDelta = 0
                    )
                )
            }
            startTimer()
        }
    }

    private fun finishQuiz() {
        stopTimer()
        val quiz = _uiState.value.activeQuiz
        val total = quiz.questions.size.coerceAtLeast(1)
        val accuracy = (quiz.correctCount * 100) / total
        val stars = when {
            accuracy >= 90 -> 3
            accuracy >= 70 -> 2
            accuracy >= 50 -> 1
            else -> 0
        }

        val maxStage = if (quiz.isRiddle) RiddleBank.STAGES_PER_TIER else quiz.difficulty.stageCount
        val stageKeyFn: (Difficulty, Int) -> String = if (quiz.isRiddle) QuizRepository::riddleStageKey else QuizRepository::stageKey
        val unlockedSet = if (quiz.isRiddle) _uiState.value.unlockedRiddleDifficulties else _uiState.value.unlockedDifficulties

        val wasStageAlreadyCleared = if (!quiz.isQuickMix && quiz.stageNumber > 0) {
            (latestStagesMap[stageKeyFn(quiz.difficulty, quiz.stageNumber)]?.stars ?: 0) >= 1
        } else true
        val hasNextStage = !quiz.isQuickMix && quiz.stageNumber < maxStage
        val unlockedNext = hasNextStage && stars >= 1 && !wasStageAlreadyCleared

        val unlockedNextTier: Difficulty? = if (!quiz.isQuickMix && stars >= 1) {
            val allOtherCleared = (1..maxStage).all { s ->
                s == quiz.stageNumber ||
                    (latestStagesMap[stageKeyFn(quiz.difficulty, s)]?.stars ?: 0) >= 1
            }
            val nextTier = quiz.difficulty.next()
            if (allOtherCleared && nextTier != null && nextTier !in unlockedSet) nextTier else null
        } else null

        if (stars >= 1 && latestProfile.soundEnabled) soundEffects.playVictory()

        // Optimistically persist in memory for immediate navigation to next stage/tier
        if (!quiz.isQuickMix && quiz.stageNumber > 0 && stars >= 1) {
            val key = stageKeyFn(quiz.difficulty, quiz.stageNumber)
            val prev = latestStagesMap[key]
            val optimistic = StageProgressEntity(
                stageKey = key,
                difficultyKey = if (quiz.isRiddle) "riddle_${quiz.difficulty.key}" else quiz.difficulty.key,
                stageNumber = quiz.stageNumber,
                stars = maxOf(prev?.stars ?: 0, stars),
                bestScore = maxOf(prev?.bestScore ?: 0, quiz.roundScore),
                bestCorrect = maxOf(prev?.bestCorrect ?: 0, quiz.correctCount),
                timesPlayed = (prev?.timesPlayed ?: 0) + 1
            )
            latestStagesMap = latestStagesMap + (key to optimistic)
        }

        viewModelScope.launch {
            repository.recordStageCompletion(
                difficulty = quiz.difficulty,
                stageNumber = quiz.stageNumber,
                score = quiz.roundScore,
                correctCount = quiz.correctCount,
                totalQuestions = total,
                starsEarned = stars,
                roundBestStreak = quiz.roundBestStreak,
                endingStreak = quiz.currentStreak,
                isQuickMix = quiz.isQuickMix,
                isRiddle = quiz.isRiddle
            )
        }

        if (unlockedNextTier != null || (!quiz.isQuickMix && stars >= 1)) {
            recomputeDashboard()
        }

        _uiState.update { state ->
            state.copy(
                unlockedDifficulties = if (!quiz.isRiddle && unlockedNextTier != null) state.unlockedDifficulties + unlockedNextTier else state.unlockedDifficulties,
                unlockedRiddleDifficulties = if (quiz.isRiddle && unlockedNextTier != null) state.unlockedRiddleDifficulties + unlockedNextTier else state.unlockedRiddleDifficulties,
                currentScreen = AppScreen.Result,
                lastResult = ResultSummaryState(
                    difficulty = quiz.difficulty,
                    stageNumber = quiz.stageNumber,
                    isQuickMix = quiz.isQuickMix,
                    isRiddle = quiz.isRiddle,
                    score = quiz.roundScore,
                    correctCount = quiz.correctCount,
                    wrongCount = quiz.wrongCount,
                    skippedCount = quiz.skippedCount,
                    totalQuestions = total,
                    accuracyPercent = accuracy,
                    starsEarned = stars,
                    roundBestStreak = quiz.roundBestStreak,
                    unlockedNextStage = unlockedNext,
                    unlockedNextTier = unlockedNextTier,
                    hasNextStage = hasNextStage,
                    reviewItems = quiz.reviewItems
                )
            )
        }
    }

    fun exitQuizToPrevious() {
        stopTimer()
        val quiz = _uiState.value.activeQuiz
        val dest = when {
            quiz.isRiddle -> AppScreen.Riddles
            quiz.isQuickMix -> AppScreen.Home
            else -> AppScreen.Stages
        }
        _uiState.update { it.copy(currentScreen = dest) }
    }

    fun toggleSound(enabled: Boolean) {
        viewModelScope.launch { repository.setSoundEnabled(enabled) }
    }

    fun toggleHaptics(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
    }

    fun resetAllProgress() {
        _uiState.update {
            it.copy(
                selectedDifficulty = Difficulty.EASY,
                selectedRiddleDifficulty = Difficulty.EASY,
                lockMessage = null
            )
        }
        viewModelScope.launch { repository.resetAllProgress() }
    }

    override fun onCleared() {
        stopTimer()
        soundEffects.release()
        super.onCleared()
    }
}
