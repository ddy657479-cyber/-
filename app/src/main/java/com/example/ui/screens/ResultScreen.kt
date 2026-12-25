package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AnswerReviewItem
import com.example.data.Difficulty
import com.example.ui.components.AnimatedStarsRow
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.GoldBorderCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.EmeraldEasyBright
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
import com.example.viewmodel.ResultSummaryState

@Composable
fun ResultScreen(
    result: ResultSummaryState,
    contentPadding: PaddingValues,
    onNextStage: () -> Unit,
    onOpenNextTier: (Difficulty) -> Unit,
    onRetry: () -> Unit,
    onBackStages: () -> Unit
) {
    BackHandler { onBackStages() }
    var showReview by remember { mutableStateOf(false) }

    val infinite = rememberInfiniteTransition(label = "result_rays")
    val rotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(22000, easing = LinearEasing), RepeatMode.Restart),
        label = "rays_rot"
    )

    val titleRes = when (result.starsEarned) {
        3 -> R.string.result_victory
        2 -> R.string.result_great
        1 -> R.string.result_passed
        else -> R.string.result_try_again
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 16.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                // Trophy & Rotating Golden Sunburst
                Box(
                    modifier = Modifier.size(164.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val maxR = size.minDimension / 2f
                        drawCircle(
                            brush = Brush.radialGradient(
                                listOf(
                                    (if (result.starsEarned >= 1) RoyalGold else RubyHardBright).copy(alpha = 0.25f),
                                    Color.Transparent
                                ),
                                center = center,
                                radius = maxR
                            )
                        )
                        if (result.starsEarned >= 1) {
                            rotate(rotation, pivot = center) {
                                for (i in 0 until 12) {
                                    rotate(i * 30f, pivot = center) {
                                        drawLine(
                                            color = RoyalGoldLight.copy(alpha = 0.18f),
                                            start = center,
                                            end = Offset(center.x, 8f),
                                            strokeWidth = 6f
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    if (result.starsEarned >= 1) listOf(RoyalGoldLight, RoyalGoldDark)
                                    else listOf(ObsidianCard, ObsidianDeep)
                                )
                            )
                            .padding(3.dp)
                            .clip(CircleShape)
                            .background(ObsidianDeep),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = if (result.starsEarned >= 1) RoyalGoldLight else MutedSlate,
                            modifier = Modifier.size(54.dp)
                        )
                    }
                }
            }

            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(titleRes),
                        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (result.starsEarned >= 1) RoyalGoldLight else IvoryText,
                        textAlign = TextAlign.Center
                    )
                    AnimatedStarsRow(
                        stars = result.starsEarned,
                        maxStars = 3,
                        starSize = 38.dp,
                        spacing = 10.dp,
                        animatePop = true
                    )
                    if (result.unlockedNextTier != null) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = RoyalGold.copy(alpha = 0.2f),
                            border = BorderStroke(1.2.dp, RoyalGoldLight.copy(alpha = 0.72f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LockOpen,
                                    contentDescription = null,
                                    tint = RoyalGoldLight,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = stringResource(
                                        if (result.isRiddle) R.string.result_unlocked_riddle_tier_format else R.string.result_unlocked_tier_format,
                                        result.unlockedNextTier.labelAr
                                    ),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = RoyalGoldLight
                                )
                            }
                        }
                    } else if (result.unlockedNextStage) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = EmeraldEasyBright.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, EmeraldEasyBright.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LockOpen,
                                    contentDescription = null,
                                    tint = EmeraldEasyBright,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = stringResource(R.string.result_unlocked_next),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = EmeraldEasyBright
                                )
                            }
                        }
                    }
                }
            }

            // Stats Summary Card
            item {
                GoldBorderCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ResultStatColumn(
                                value = "${result.score}",
                                label = stringResource(R.string.result_score),
                                color = RoyalGoldLight
                            )
                            ResultStatColumn(
                                value = "${result.accuracyPercent}%",
                                label = stringResource(R.string.result_accuracy),
                                color = IvoryText
                            )
                            ResultStatColumn(
                                value = "${result.roundBestStreak}",
                                label = stringResource(R.string.result_streak),
                                color = FlameOrange
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(ObsidianBorder.copy(alpha = 0.6f))
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = CorrectGreen, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "${result.correctCount} ${stringResource(R.string.result_correct)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = CorrectGreen
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Cancel, contentDescription = null, tint = RubyHardBright, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "${result.wrongCount} ${stringResource(R.string.result_wrong)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = RubyHardBright
                                )
                            }
                        }
                    }
                }
            }

            // Actions
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (result.unlockedNextTier != null) {
                        GoldPrimaryButton(
                            text = stringResource(
                                if (result.isRiddle) R.string.result_open_next_riddle_tier_format else R.string.result_open_next_tier_format,
                                result.unlockedNextTier.labelAr
                            ),
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            onClick = { onOpenNextTier(result.unlockedNextTier) },
                            modifier = Modifier
                                .testTag("result_open_next_tier_button")
                                .fillMaxWidth()
                        )
                    } else if (result.hasNextStage && result.starsEarned >= 1) {
                        GoldPrimaryButton(
                            text = stringResource(
                                if (result.isRiddle) R.string.result_next_riddle_stage else R.string.result_next_stage
                            ),
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            onClick = onNextStage,
                            modifier = Modifier
                                .testTag("result_next_stage_button")
                                .fillMaxWidth()
                        )
                    } else {
                        GoldPrimaryButton(
                            text = stringResource(
                                if (result.isRiddle) R.string.result_retry_riddles else R.string.result_retry_quiz
                            ),
                            icon = Icons.Rounded.Replay,
                            onClick = onRetry,
                            modifier = Modifier
                                .testTag("result_retry_button")
                                .fillMaxWidth()
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if ((result.unlockedNextTier != null) || (result.hasNextStage && result.starsEarned >= 1)) {
                            SecondaryActionButton(
                                text = stringResource(R.string.result_retry),
                                icon = Icons.Rounded.Replay,
                                onClick = onRetry,
                                modifier = Modifier
                                    .testTag("result_retry_secondary")
                                    .weight(1f)
                            )
                        }
                        SecondaryActionButton(
                            text = stringResource(
                                if (result.isRiddle) R.string.result_back_riddles else R.string.result_back_stages
                            ),
                            onClick = onBackStages,
                            modifier = Modifier
                                .testTag("result_back_stages_button")
                                .weight(1f)
                        )
                    }
                }
            }

            // Review Toggle Header
            item {
                Surface(
                    modifier = Modifier
                        .testTag("toggle_review_button")
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { showReview = !showReview },
                    shape = RoundedCornerShape(18.dp),
                    color = ObsidianCard,
                    border = BorderStroke(1.dp, ObsidianBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${stringResource(R.string.result_review_answers)} (${result.reviewItems.size})",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = IvoryText
                        )
                        Icon(
                            imageVector = if (showReview) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = RoyalGoldLight
                        )
                    }
                }
            }

            if (showReview) {
                itemsIndexed(result.reviewItems) { index, item ->
                    ReviewAnswerCard(index = index + 1, item = item)
                }
            }
        }

        if (result.starsEarned >= 1) {
            ConfettiBurstOverlay(trigger = result.score + result.starsEarned * 7 + 1)
        }
    }
}

@Composable
private fun ResultStatColumn(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MutedSlate
        )
    }
}

@Composable
private fun SecondaryActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    Surface(
        modifier = modifier
            .height(50.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(imageVector = icon, contentDescription = null, tint = RoyalGoldLight, modifier = Modifier.size(18.dp))
                Spacer(Modifier.size(6.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = IvoryText
            )
        }
    }
}

@Composable
private fun ReviewAnswerCard(index: Int, item: AnswerReviewItem) {
    val accent = when {
        item.isCorrect -> CorrectGreen
        item.isSkipped -> RoyalGoldLight
        else -> RubyHardBright
    }
    val icon = when {
        item.isCorrect -> Icons.Rounded.CheckCircle
        item.isSkipped -> Icons.Rounded.SkipNext
        else -> Icons.Rounded.Cancel
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianCard.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                Text(
                    text = "$index. ${item.question.text}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = IvoryText,
                    modifier = Modifier.weight(1f)
                )
            }
            if (!item.isCorrect) {
                val yourText = when {
                    item.isSkipped -> stringResource(R.string.result_skipped)
                    item.selectedIndex != null -> item.question.options.getOrElse(item.selectedIndex) { "" }
                    else -> stringResource(R.string.timeout_title)
                }
                Text(
                    text = "${stringResource(R.string.result_your_answer)} $yourText",
                    style = MaterialTheme.typography.bodySmall,
                    color = accent
                )
            }
            Text(
                text = "${stringResource(R.string.result_correct_answer)} ${item.question.options[item.question.correctIndex]}",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = CorrectGreen
            )
            Text(
                text = item.question.fact,
                style = MaterialTheme.typography.bodySmall,
                color = PearlText.copy(alpha = 0.8f)
            )
        }
    }
}
