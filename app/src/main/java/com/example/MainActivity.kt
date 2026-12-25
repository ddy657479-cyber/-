package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.LuxuryBackground
import com.example.ui.components.LuxuryBottomBar
import com.example.ui.components.difficultyStyle
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.screens.RiddlesScreen
import com.example.ui.screens.StagesScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldLight
import com.example.viewmodel.AppScreen
import com.example.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
        )
        setContent {
            MyApplicationTheme {
                TajAlMarifaApp()
            }
        }
    }
}

@Composable
private fun TajAlMarifaApp(vm: QuizViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.lockMessage) {
        val message = state.lockMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            vm.clearLockMessage()
        }
    }

    val glowColor = when (state.currentScreen) {
        AppScreen.Stages -> difficultyStyle(state.selectedDifficulty).accent
        AppScreen.Riddles -> difficultyStyle(state.selectedRiddleDifficulty).accent
        AppScreen.Quiz -> difficultyStyle(state.activeQuiz.difficulty).accent
        else -> RoyalGold
    }

    val showBottomBar = state.currentScreen in listOf(
        AppScreen.Home,
        AppScreen.Stages,
        AppScreen.Riddles,
        AppScreen.Stats
    )

    LuxuryBackground(accentGlow = glowColor) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(
                        start = 18.dp,
                        end = 18.dp,
                        bottom = if (showBottomBar) 88.dp else 18.dp
                    )
                ) { data ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = ObsidianCard.copy(alpha = 0.98f),
                        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.55f)),
                        shadowElevation = 10.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = RoyalGoldLight,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = data.visuals.message,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = IvoryText
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize()) {
                AnimatedContent(
                    targetState = state.currentScreen,
                    transitionSpec = {
                        fadeIn(tween(240)) togetherWith fadeOut(tween(180))
                    },
                    label = "screen_transition"
                ) { screen ->
                    when (screen) {
                        AppScreen.Home -> HomeScreen(
                            state = state,
                            contentPadding = innerPadding,
                            onContinueClick = { vm.continueNextAvailableStage() },
                            onQuickMixClick = { vm.startQuickMix() },
                            onSelectDifficulty = { diff -> vm.selectDifficulty(diff, openStagesScreen = true) }
                        )

                        AppScreen.Stages -> StagesScreen(
                            state = state,
                            contentPadding = innerPadding,
                            onSelectDifficulty = { diff -> vm.selectDifficulty(diff, openStagesScreen = false) },
                            onStartStage = { diff, stage -> vm.startStage(diff, stage) },
                            onBackHome = { vm.navigateTo(AppScreen.Home) }
                        )

                        AppScreen.Riddles -> RiddlesScreen(
                            state = state,
                            contentPadding = innerPadding,
                            onSelectDifficulty = { diff -> vm.selectRiddleDifficulty(diff) },
                            onStartStage = { diff, stage -> vm.startRiddleStage(diff, stage) },
                            onQuickMixClick = { vm.startRiddleQuickMix() },
                            onBackHome = { vm.navigateTo(AppScreen.Home) }
                        )

                        AppScreen.Stats -> StatsScreen(
                            state = state,
                            contentPadding = innerPadding,
                            onToggleSound = { vm.toggleSound(it) },
                            onToggleHaptics = { vm.toggleHaptics(it) },
                            onResetProgress = { vm.resetAllProgress() },
                            onBackHome = { vm.navigateTo(AppScreen.Home) }
                        )

                        AppScreen.Quiz -> QuizScreen(
                            quiz = state.activeQuiz,
                            hapticsEnabled = state.profile.hapticsEnabled,
                            contentPadding = innerPadding,
                            onSelectAnswer = { vm.selectAnswer(it) },
                            onUseFiftyFifty = { vm.useFiftyFifty() },
                            onUseTimeBoost = { vm.useTimeBoost() },
                            onUseSkip = { vm.useSkip() },
                            onNextQuestion = { vm.nextQuestion() },
                            onRetryCurrentQuestion = { vm.retryCurrentQuestion() },
                            onRevealAnswer = { vm.revealAnswerForCurrent() },
                            onExit = { vm.exitQuizToPrevious() }
                        )

                        AppScreen.Result -> ResultScreen(
                            result = state.lastResult,
                            contentPadding = innerPadding,
                            onNextStage = {
                                if (state.lastResult.isRiddle) {
                                    vm.startRiddleStage(state.lastResult.difficulty, state.lastResult.stageNumber + 1)
                                } else {
                                    vm.startStage(state.lastResult.difficulty, state.lastResult.stageNumber + 1)
                                }
                            },
                            onOpenNextTier = { nextTier ->
                                if (state.lastResult.isRiddle) {
                                    vm.startRiddleStage(nextTier, 1)
                                } else {
                                    vm.startStage(nextTier, 1)
                                }
                            },
                            onRetry = {
                                when {
                                    state.lastResult.isRiddle && state.lastResult.isQuickMix -> vm.startRiddleQuickMix()
                                    state.lastResult.isRiddle -> vm.startRiddleStage(state.lastResult.difficulty, state.lastResult.stageNumber)
                                    state.lastResult.isQuickMix -> vm.startQuickMix()
                                    else -> vm.startStage(state.lastResult.difficulty, state.lastResult.stageNumber)
                                }
                            },
                            onBackStages = {
                                val target = when {
                                    state.lastResult.isRiddle -> AppScreen.Riddles
                                    state.lastResult.isQuickMix -> AppScreen.Home
                                    else -> AppScreen.Stages
                                }
                                vm.navigateTo(target)
                            }
                        )
                    }
                }

                if (showBottomBar) {
                    LuxuryBottomBar(
                        currentScreen = state.currentScreen,
                        onSelect = { vm.navigateTo(it) },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }
    }
}
