package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AddAlarm
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Filter2
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material.icons.rounded.TimerOff
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RiddleKind
import com.example.ui.components.CircularTimerGauge
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.GoldBorderCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.VisualPuzzleCard
import com.example.ui.components.categoryIcon
import com.example.ui.components.difficultyStyle
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.PearlText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.RubyHardBright
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import com.example.viewmodel.ActiveQuizState
import kotlin.math.roundToInt

private val arabicLetters = listOf("أ", "ب", "ج", "د")

@Composable
fun QuizScreen(
    quiz: ActiveQuizState,
    hapticsEnabled: Boolean,
    contentPadding: PaddingValues,
    onSelectAnswer: (Int) -> Unit,
    onUseFiftyFifty: () -> Unit,
    onUseTimeBoost: () -> Unit,
    onUseSkip: () -> Unit,
    onNextQuestion: () -> Unit,
    onRetryCurrentQuestion: () -> Unit,
    onRevealAnswer: () -> Unit,
    onExit: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var showExitDialog by remember { mutableStateOf(false) }

    BackHandler { showExitDialog = true }

    // Shake animation for wrong answer / timeout
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(quiz.shakeTrigger) {
        if (quiz.shakeTrigger > 0) {
            if (hapticsEnabled) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            val offsets = listOf(18f, -18f, 14f, -14f, 8f, -8f, 0f)
            offsets.forEach { target ->
                shakeOffset.animateTo(target, tween(45))
            }
        }
    }

    LaunchedEffect(quiz.confettiTrigger) {
        if (quiz.confettiTrigger > 0 && hapticsEnabled) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val question = quiz.currentQuestion ?: return
    val style = difficultyStyle(if (quiz.isQuickMix) question.difficulty else quiz.difficulty)
    val animProgress by animateFloatAsState(
        targetValue = quiz.progressFraction.coerceIn(0f, 1f),
        animationSpec = tween(450),
        label = "quiz_progress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top HUD Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { showExitDialog = true },
                    modifier = Modifier.testTag("quiz_close_button")
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(ObsidianCard),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = PearlText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = style.container,
                        border = BorderStroke(1.dp, style.bright.copy(alpha = 0.45f))
                    ) {
                        Text(
                            text = if (quiz.isQuickMix) {
                                "تحدّي عشوائي • ${question.difficulty.labelAr}"
                            } else {
                                "${quiz.difficulty.labelAr} • المرحلة ${quiz.stageNumber}"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = style.bright,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                        )
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = if (quiz.isRiddle) {
                            "اللغز ${quiz.currentIndex + 1} من ${quiz.totalQuestions}"
                        } else {
                            "السؤال ${quiz.currentIndex + 1} من ${quiz.totalQuestions}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSlate
                    )
                }

                CircularTimerGauge(
                    timeRemaining = quiz.timeRemaining,
                    maxTime = quiz.maxTimeForQuestion
                )
            }

            // Animated Gold Progress Track
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(ObsidianCard)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animProgress.coerceAtLeast(0.03f))
                        .height(7.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(Brush.horizontalGradient(listOf(RoyalGoldDark, RoyalGoldLight)))
                )
            }

            // Score & Streak & Category Pill Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = ObsidianCard,
                        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Stars,
                                contentDescription = null,
                                tint = RoyalGoldLight,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${quiz.roundScore}",
                                style = MaterialTheme.typography.labelLarge,
                                color = RoyalGoldLight
                            )
                            if (quiz.isAnswered && quiz.lastPointsDelta > 0) {
                                Text(
                                    text = "+${quiz.lastPointsDelta}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = CorrectGreen
                                )
                            }
                        }
                    }

                    if (quiz.currentStreak >= 2) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = FlameOrange.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, FlameOrange.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = FlameOrange,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "×${quiz.currentStreak}",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = FlameOrange
                                )
                            }
                        }
                    }
                }

                // Category Pill
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = ObsidianCard,
                    border = BorderStroke(1.dp, ObsidianBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val badgeIcon = when (question.riddleKind) {
                            RiddleKind.VISUAL -> Icons.Rounded.Visibility
                            RiddleKind.LOGIC, RiddleKind.MATH, RiddleKind.WORDPLAY -> Icons.Rounded.Psychology
                            null -> categoryIcon(question.category)
                        }
                        val badgeLabel = question.riddleKind?.labelAr ?: question.category.labelAr
                        Icon(
                            imageVector = badgeIcon,
                            contentDescription = null,
                            tint = RoyalGoldLight,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = badgeLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = PearlText
                        )
                    }
                }
            }

            // Animated Question & Options Container
            AnimatedContent(
                targetState = quiz.currentIndex,
                transitionSpec = {
                    (fadeIn(tween(260)) + slideInHorizontally { -it / 3 }) togetherWith
                        (fadeOut(tween(180)) + slideOutHorizontally { it / 3 })
                },
                label = "question_transition"
            ) { _ ->
                Column(
                    modifier = Modifier.offset { IntOffset(shakeOffset.value.roundToInt(), 0) },
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Luxury Question Card
                    GoldBorderCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 26.dp,
                        containerColor = ObsidianCard.copy(alpha = 0.96f),
                        borderBrush = Brush.linearGradient(
                            listOf(RoyalGoldLight.copy(alpha = 0.6f), style.bright.copy(alpha = 0.35f), RoyalGold.copy(alpha = 0.2f))
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(RoyalGold.copy(alpha = 0.08f), Color.Transparent)
                                    )
                                )
                                .padding(horizontal = 18.dp, vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            if (question.visualPuzzle != null) {
                                VisualPuzzleCard(spec = question.visualPuzzle)
                            }
                            Text(
                                text = question.text,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = IvoryText,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    // 4 Answer Option Cards
                    val revealCorrect = quiz.isAnswered && (quiz.isCurrentCorrect || quiz.answerRevealed)
                    question.options.forEachIndexed { idx, optionText ->
                        val isEliminated = idx in quiz.eliminatedOptions
                        val isSelected = quiz.selectedOptionIndex == idx
                        val isCorrectOption = idx == question.correctIndex

                        AnswerOptionCard(
                            letter = arabicLetters.getOrElse(idx) { "${idx + 1}" },
                            text = optionText,
                            isAnswered = quiz.isAnswered,
                            revealCorrect = revealCorrect,
                            isSelected = isSelected,
                            isCorrectOption = isCorrectOption,
                            isEliminated = isEliminated,
                            tag = "answer_option_$idx",
                            onClick = {
                                if (!isEliminated && !quiz.isAnswered) {
                                    if (hapticsEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelectAnswer(idx)
                                }
                            }
                        )
                    }
                }
            }

            // Explanation / Feedback Card after answering
            AnimatedVisibility(
                visible = quiz.isAnswered,
                enter = fadeIn(tween(260)) + expandVertically(),
                exit = fadeOut()
            ) {
                val isCorrect = quiz.isCurrentCorrect
                val showSolution = isCorrect || quiz.answerRevealed
                val headerColor = if (isCorrect) CorrectGreen else RubyHardBright
                val bg = if (isCorrect) CorrectGreenBg else WrongRedBg
                val titleText = when {
                    isCorrect -> stringResource(R.string.correct_title)
                    quiz.isTimedOut -> stringResource(R.string.timeout_title)
                    else -> stringResource(R.string.wrong_title)
                }
                val titleIcon = when {
                    isCorrect -> Icons.Rounded.CheckCircle
                    quiz.isTimedOut -> Icons.Rounded.TimerOff
                    else -> Icons.Rounded.Cancel
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = bg.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, headerColor.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = titleIcon, contentDescription = null, tint = headerColor, modifier = Modifier.size(22.dp))
                            Text(
                                text = titleText,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = headerColor
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (showSolution) Icons.Rounded.Lightbulb else Icons.Rounded.Replay,
                                contentDescription = null,
                                tint = RoyalGoldLight,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(18.dp)
                            )
                            Text(
                                text = if (showSolution) {
                                    question.fact
                                } else {
                                    stringResource(
                                        if (quiz.isRiddle) R.string.retry_hint_riddle else R.string.retry_hint_question
                                    )
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = IvoryText.copy(alpha = 0.95f)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(4.dp))

            // Bottom Action Area: Lifelines OR Next Question CTA
            if (!quiz.isAnswered) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LifelineButton(
                        icon = Icons.Rounded.Filter2,
                        label = stringResource(R.string.lifeline_fifty),
                        used = quiz.fiftyUsed,
                        tag = "lifeline_fifty",
                        onClick = onUseFiftyFifty,
                        modifier = Modifier.weight(1f)
                    )
                    LifelineButton(
                        icon = Icons.Rounded.AddAlarm,
                        label = stringResource(R.string.lifeline_time),
                        used = quiz.timeBoostUsed,
                        tag = "lifeline_time",
                        onClick = onUseTimeBoost,
                        modifier = Modifier.weight(1f)
                    )
                    LifelineButton(
                        icon = Icons.Rounded.SkipNext,
                        label = stringResource(R.string.lifeline_skip),
                        used = quiz.skipUsed,
                        tag = "lifeline_skip",
                        onClick = onUseSkip,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else if (!quiz.isCurrentCorrect && !quiz.answerRevealed) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GoldPrimaryButton(
                        text = stringResource(
                            if (quiz.isRiddle) R.string.riddle_retry_cta else R.string.question_retry_cta
                        ),
                        icon = Icons.Rounded.Replay,
                        onClick = onRetryCurrentQuestion,
                        modifier = Modifier
                            .testTag("quiz_retry_question_button")
                            .fillMaxWidth()
                    )
                    TextButton(
                        onClick = onRevealAnswer,
                        modifier = Modifier
                            .testTag("quiz_reveal_solution_button")
                            .align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = stringResource(R.string.reveal_solution_continue),
                            style = MaterialTheme.typography.labelLarge,
                            color = PearlText.copy(alpha = 0.85f)
                        )
                    }
                }
            } else {
                GoldPrimaryButton(
                    text = when {
                        quiz.isLastQuestion -> stringResource(R.string.show_results)
                        quiz.isRiddle -> stringResource(R.string.next_riddle)
                        else -> stringResource(R.string.next_question)
                    },
                    icon = Icons.AutoMirrored.Rounded.ArrowForward,
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .testTag("quiz_next_button")
                        .fillMaxWidth()
                )
            }

            Spacer(Modifier.height(20.dp))
        }

        // Confetti Celebration Overlay on Correct Answers
        ConfettiBurstOverlay(trigger = quiz.confettiTrigger)
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            containerColor = ObsidianCard,
            titleContentColor = IvoryText,
            textContentColor = PearlText,
            title = { Text(stringResource(R.string.exit_quiz_title), style = MaterialTheme.typography.titleLarge) },
            text = { Text(stringResource(R.string.exit_quiz_body), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                        onExit()
                    },
                    modifier = Modifier.testTag("confirm_exit_quiz_button")
                ) {
                    Text(stringResource(R.string.confirm_exit), color = RubyHardBright, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(stringResource(R.string.cancel), color = PearlText)
                }
            }
        )
    }
}

@Composable
private fun AnswerOptionCard(
    letter: String,
    text: String,
    isAnswered: Boolean,
    revealCorrect: Boolean,
    isSelected: Boolean,
    isCorrectOption: Boolean,
    isEliminated: Boolean,
    tag: String,
    onClick: () -> Unit
) {
    val showGreen = revealCorrect && isCorrectOption
    val showRed = isAnswered && isSelected && !isCorrectOption
    val targetBg = when {
        showGreen -> CorrectGreenBg
        showRed -> WrongRedBg
        else -> ObsidianCard.copy(alpha = 0.94f)
    }
    val targetBorder = when {
        showGreen -> CorrectGreen
        showRed -> WrongRed
        else -> ObsidianBorder.copy(alpha = 0.85f)
    }
    val bgColor by animateColorAsState(targetBg, tween(250), label = "opt_bg")
    val borderColor by animateColorAsState(targetBorder, tween(250), label = "opt_border")
    val alpha by animateFloatAsState(if (isEliminated) 0.2f else 1f, tween(300), label = "opt_alpha")
    val scale by animateFloatAsState(
        targetValue = if (showGreen) 1.02f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "opt_scale"
    )

    Surface(
        modifier = Modifier
            .testTag(tag)
            .fillMaxWidth()
            .scale(scale)
            .alpha(alpha)
            .clip(RoundedCornerShape(20.dp))
            .clickable(enabled = !isAnswered && !isEliminated, onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(
            width = if (showGreen || showRed) 1.8.dp else 1.dp,
            color = borderColor
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            showGreen -> CorrectGreen
                            showRed -> WrongRed
                            else -> RoyalGold.copy(alpha = 0.16f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                when {
                    showGreen -> Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = ObsidianDeep,
                        modifier = Modifier.size(22.dp)
                    )
                    showRed -> Icon(
                        imageVector = Icons.Rounded.Cancel,
                        contentDescription = null,
                        tint = IvoryText,
                        modifier = Modifier.size(22.dp)
                    )
                    else -> Text(
                        text = letter,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = RoyalGoldLight
                    )
                }
            }

            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                color = if (isEliminated) MutedSlate else IvoryText,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun LifelineButton(
    icon: ImageVector,
    label: String,
    used: Boolean,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .testTag(tag)
            .height(66.dp)
            .alpha(if (used) 0.36f else 1f)
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = !used, onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, if (used) ObsidianBorder else RoyalGold.copy(alpha = 0.42f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (used) MutedSlate else RoyalGoldLight,
                modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = if (used) MutedSlate else IvoryText,
                maxLines = 1
            )
        }
    }
}
