package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Difficulty
import com.example.data.QuestionBank
import com.example.data.StageInfo
import com.example.ui.components.AnimatedStarsRow
import com.example.ui.components.TierVisualCrest
import com.example.ui.components.difficultyStyle
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.PearlText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldLight
import com.example.viewmodel.AppUiState

@Composable
fun StagesScreen(
    state: AppUiState,
    contentPadding: PaddingValues,
    onSelectDifficulty: (Difficulty) -> Unit,
    onStartStage: (Difficulty, Int) -> Unit,
    onBackHome: () -> Unit
) {
    BackHandler { onBackHome() }

    val selectedDiff = state.selectedDifficulty
    val style = difficultyStyle(selectedDiff)
    val stages = state.stagesByDifficulty[selectedDiff].orEmpty()
    val earnedStars = stages.sumOf { it.stars }
    val maxStars = stages.size * 3
    val nextPlayableStage = stages.firstOrNull { it.isUnlocked && it.stars == 0 }?.stageNumber

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 18.dp)
        ) {
            Spacer(Modifier.height(10.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.stages_screen_title),
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = IvoryText
                    )
                    Text(
                        text = stringResource(
                            R.string.questions_count_format,
                            QuestionBank.getQuestionCount(selectedDiff)
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = style.bright
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = ObsidianCard,
                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = RoyalGoldLight,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "$earnedStars / $maxStars",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = RoyalGoldLight
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Scrollable Segmented Difficulty Tabs (supports all 6 tiers comfortably!)
            val tabListState = rememberLazyListState()
            val selectedIndex = Difficulty.entries.indexOf(selectedDiff).coerceAtLeast(0)
            LaunchedEffect(selectedIndex) {
                tabListState.animateScrollToItem(selectedIndex)
            }

            LazyRow(
                state = tabListState,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                itemsIndexed(Difficulty.entries) { _, diff ->
                    val active = diff == selectedDiff
                    val isTierUnlocked = diff in state.unlockedDifficulties
                    val diffStyle = difficultyStyle(diff)
                    val bg by animateColorAsState(
                        targetValue = when {
                            !isTierUnlocked -> ObsidianDeep.copy(alpha = 0.65f)
                            active -> diffStyle.accent.copy(alpha = 0.28f)
                            else -> ObsidianSurface
                        },
                        animationSpec = tween(220),
                        label = "tab_bg_${diff.key}"
                    )
                    val fg by animateColorAsState(
                        targetValue = when {
                            !isTierUnlocked -> MutedSlate.copy(alpha = 0.72f)
                            active -> diffStyle.bright
                            else -> MutedSlate
                        },
                        animationSpec = tween(220),
                        label = "tab_fg_${diff.key}"
                    )
                    val borderBrush = if (active && isTierUnlocked) {
                        Brush.horizontalGradient(listOf(diffStyle.bright, diffStyle.secondaryGlow))
                    } else {
                        Brush.horizontalGradient(listOf(ObsidianBorder.copy(alpha = 0.65f), ObsidianBorder.copy(alpha = 0.45f)))
                    }
                    Surface(
                        modifier = Modifier
                            .testTag("stages_tab_${diff.key}")
                            .height(48.dp)
                            .alpha(if (isTierUnlocked) 1f else 0.72f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectDifficulty(diff) },
                        shape = RoundedCornerShape(18.dp),
                        color = bg,
                        border = BorderStroke(if (active && isTierUnlocked) 1.4.dp else 1.dp, borderBrush)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isTierUnlocked) diffStyle.icon else Icons.Rounded.Lock,
                                contentDescription = if (isTierUnlocked) null else stringResource(R.string.locked_badge),
                                tint = fg,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.size(6.dp))
                            Text(
                                text = diff.labelAr,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = fg
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Stages Grid
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 152.dp),
                contentPadding = PaddingValues(bottom = 112.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Featured Tier Banner inside Grid
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(98.dp),
                        shape = RoundedCornerShape(22.dp),
                        color = style.container,
                        border = BorderStroke(
                            width = if (selectedDiff == Difficulty.ULTRA) 1.5.dp else 1.dp,
                            brush = Brush.horizontalGradient(listOf(style.bright.copy(alpha = 0.65f), style.secondaryGlow.copy(alpha = 0.45f)))
                        )
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            TierVisualCrest(
                                difficulty = selectedDiff,
                                modifier = Modifier.fillMaxSize(),
                                showIcon = false
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                ObsidianDeep.copy(alpha = 0.25f),
                                                ObsidianDeep.copy(alpha = 0.84f)
                                            )
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 18.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "المستوى ${selectedDiff.labelAr}",
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                        color = style.bright
                                    )
                                    Text(
                                        text = stringResource(style.descRes),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PearlText
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = ObsidianDeep.copy(alpha = 0.72f),
                                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
                                ) {
                                    Text(
                                        text = "${selectedDiff.pointsPerCorrect} نقطة / سؤال",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalGoldLight,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                items(stages, key = { "${it.difficulty.key}_${it.stageNumber}" }) { stage ->
                    StageCard(
                        stage = stage,
                        isNextRecommended = stage.stageNumber == nextPlayableStage,
                        onClick = {
                            if (stage.isUnlocked) onStartStage(stage.difficulty, stage.stageNumber)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun StageCard(
    stage: StageInfo,
    isNextRecommended: Boolean,
    onClick: () -> Unit
) {
    val style = difficultyStyle(stage.difficulty)
    val isRoyalStage = stage.stageNumber == stage.difficulty.stageCount
    val infinite = rememberInfiniteTransition(label = "stage_glow")
    val glowAlpha by infinite.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "glow_alpha"
    )

    val borderBrush = when {
        !stage.isUnlocked -> Brush.linearGradient(listOf(ObsidianBorder.copy(alpha = 0.45f), ObsidianBorder.copy(alpha = 0.25f)))
        isNextRecommended -> Brush.linearGradient(
            listOf(RoyalGoldLight.copy(alpha = glowAlpha), style.bright.copy(alpha = glowAlpha))
        )
        isRoyalStage -> Brush.linearGradient(listOf(RoyalGoldLight.copy(alpha = 0.75f), RoyalGold.copy(alpha = 0.35f)))
        stage.stars == 3 -> Brush.linearGradient(listOf(RoyalGoldLight.copy(alpha = 0.6f), style.accent.copy(alpha = 0.35f)))
        else -> Brush.linearGradient(listOf(style.bright.copy(alpha = 0.45f), ObsidianBorder.copy(alpha = 0.4f)))
    }

    Surface(
        modifier = Modifier
            .testTag("stage_${stage.difficulty.key}_${stage.stageNumber}")
            .fillMaxWidth()
            .alpha(if (stage.isUnlocked) 1f else 0.62f)
            .clip(RoundedCornerShape(22.dp))
            .clickable(enabled = stage.isUnlocked, onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = if (isRoyalStage && stage.isUnlocked) {
            ObsidianCard.copy(alpha = 0.98f)
        } else {
            ObsidianCard.copy(alpha = 0.92f)
        },
        border = BorderStroke(if (isNextRecommended || isRoyalStage) 1.6.dp else 1.dp, borderBrush),
        shadowElevation = if (isNextRecommended) 10.dp else 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (isRoyalStage && stage.isUnlocked) {
                        Brush.verticalGradient(listOf(RoyalGold.copy(alpha = 0.14f), Color.Transparent))
                    } else if (stage.stars >= 1) {
                        Brush.verticalGradient(listOf(style.accent.copy(alpha = 0.12f), Color.Transparent))
                    } else {
                        Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                    }
                )
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Top Icon Badge
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            !stage.isUnlocked -> ObsidianDeep.copy(alpha = 0.8f)
                            isRoyalStage -> RoyalGold.copy(alpha = 0.2f)
                            stage.stars >= 1 -> style.accent.copy(alpha = 0.22f)
                            else -> RoyalGold.copy(alpha = 0.14f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                when {
                    !stage.isUnlocked -> Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = stringResource(R.string.locked_badge),
                        tint = MutedSlate,
                        modifier = Modifier.size(22.dp)
                    )
                    isRoyalStage -> Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = null,
                        tint = RoyalGoldLight,
                        modifier = Modifier.size(26.dp)
                    )
                    else -> Text(
                        text = stage.stageNumber.toString(),
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (stage.stars >= 1) style.bright else RoyalGoldLight
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (isRoyalStage) {
                        stringResource(R.string.stage_royal_label)
                    } else {
                        stringResource(R.string.stage_label_format, stage.stageNumber)
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (isRoyalStage && stage.isUnlocked) RoyalGoldLight else IvoryText,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = stringResource(R.string.questions_count_format, stage.questionCount),
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedSlate
                )
            }

            AnimatedStarsRow(stars = stage.stars, starSize = 20.dp, spacing = 3.dp)

            if (stage.isUnlocked) {
                if (stage.bestScore > 0) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = style.bright,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = stringResource(R.string.stage_best_score_format, stage.bestScore),
                            style = MaterialTheme.typography.labelSmall,
                            color = PearlText
                        )
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = if (isNextRecommended) RoyalGold else style.accent.copy(alpha = 0.22f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = if (isNextRecommended) ObsidianDeep else style.bright,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = stringResource(R.string.stage_start),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isNextRecommended) ObsidianDeep else style.bright
                            )
                        }
                    }
                }
            } else {
                Text(
                    text = stringResource(R.string.locked_badge),
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlate
                )
            }
        }
    }
}
