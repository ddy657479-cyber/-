package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Visibility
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
import com.example.data.RiddleBank
import com.example.data.StageInfo
import com.example.ui.components.AnimatedStarsRow
import com.example.ui.components.GoldBorderCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.difficultyStyle
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.PearlText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.RoyalGoldLight
import com.example.viewmodel.AppUiState

@Composable
fun RiddlesScreen(
    state: AppUiState,
    contentPadding: PaddingValues,
    onSelectDifficulty: (Difficulty) -> Unit,
    onStartStage: (Difficulty, Int) -> Unit,
    onQuickMixClick: () -> Unit,
    onBackHome: () -> Unit
) {
    BackHandler { onBackHome() }

    val selectedDiff = state.selectedRiddleDifficulty
    val style = difficultyStyle(selectedDiff)
    val stages = state.riddleStagesByDifficulty[selectedDiff].orEmpty()
    val visualCount = RiddleBank.getRiddlesForDifficulty(selectedDiff).count { it.visualPuzzle != null }
    val classicCount = RiddleBank.getRiddleCount(selectedDiff) - visualCount

    val tabListState = rememberLazyListState()
    val selectedIndex = Difficulty.entries.indexOf(selectedDiff).coerceAtLeast(0)
    LaunchedEffect(selectedIndex) {
        tabListState.animateScrollToItem(selectedIndex)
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
                .widthIn(max = 680.dp)
                .padding(horizontal = 18.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.riddles_screen_title),
                            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = IvoryText
                        )
                        Text(
                            text = stringResource(R.string.riddles_count_format, state.totalRiddleCount),
                            style = MaterialTheme.typography.bodySmall,
                            color = RoyalGoldLight.copy(alpha = 0.85f)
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
                                text = "${state.riddleStarsEarned} / ${state.riddleStarsMax}",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = RoyalGoldLight
                            )
                        }
                    }
                }
            }

            // Hero Card for Riddles & Quick Mix
            item {
                GoldBorderCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 24.dp,
                    borderBrush = Brush.linearGradient(
                        listOf(RoyalGoldLight.copy(alpha = 0.7f), style.bright.copy(alpha = 0.45f), RoyalGoldDark.copy(alpha = 0.35f))
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(RoyalGold.copy(alpha = 0.14f), ObsidianCard, ObsidianSurface)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            Brush.linearGradient(listOf(RoyalGoldLight, RoyalGoldDark))
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Extension,
                                        contentDescription = null,
                                        tint = ObsidianDeep,
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.riddles_hero_title),
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                        color = IvoryText
                                    )
                                    Text(
                                        text = stringResource(R.string.riddles_hero_subtitle),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PearlText.copy(alpha = 0.85f)
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                RiddleStatPill(
                                    icon = Icons.Rounded.Visibility,
                                    label = stringResource(R.string.riddles_visual_pill),
                                    accent = RoyalGoldLight
                                )
                                RiddleStatPill(
                                    icon = Icons.Rounded.Psychology,
                                    label = stringResource(R.string.riddles_classic_pill),
                                    accent = style.bright
                                )
                            }

                            GoldPrimaryButton(
                                text = stringResource(R.string.riddles_quick_mix_cta),
                                icon = Icons.Rounded.Shuffle,
                                onClick = onQuickMixClick,
                                modifier = Modifier
                                    .testTag("riddles_quick_mix_button")
                                    .fillMaxWidth()
                            )
                        }
                    }
                }
            }

            // Difficulty Tier Tabs (6 sequentially locked tiers)
            item {
                LazyRow(
                    state = tabListState,
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    itemsIndexed(Difficulty.entries) { _, diff ->
                        val isSelected = diff == selectedDiff
                        val isUnlocked = diff in state.unlockedRiddleDifficulties
                        val diffStyle = difficultyStyle(diff)
                        val bg by animateColorAsState(
                            targetValue = when {
                                !isUnlocked -> ObsidianDeep.copy(alpha = 0.7f)
                                isSelected -> diffStyle.accent.copy(alpha = 0.24f)
                                else -> ObsidianSurface
                            },
                            animationSpec = tween(220),
                            label = "riddle_tab_bg"
                        )
                        val borderColor by animateColorAsState(
                            targetValue = when {
                                !isUnlocked -> ObsidianBorder.copy(alpha = 0.45f)
                                isSelected -> diffStyle.bright
                                else -> ObsidianBorder
                            },
                            animationSpec = tween(220),
                            label = "riddle_tab_border"
                        )

                        Surface(
                            modifier = Modifier
                                .testTag("riddle_tier_tab_${diff.key}")
                                .height(48.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onSelectDifficulty(diff) },
                            shape = RoundedCornerShape(16.dp),
                            color = bg,
                            border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (!isUnlocked) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lock,
                                        contentDescription = stringResource(R.string.locked_badge),
                                        tint = MutedSlate,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Text(
                                    text = diff.labelAr,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold
                                    ),
                                    color = when {
                                        !isUnlocked -> MutedSlate
                                        isSelected -> diffStyle.bright
                                        else -> PearlText
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Selected Tier Banner
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = style.container.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, style.bright.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "ألغاز مستوى ${selectedDiff.labelAr}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = style.bright
                            )
                            Text(
                                text = "$visualCount مصوّر • $classicCount منطقي وحسابي ولغوي",
                                style = MaterialTheme.typography.bodySmall,
                                color = IvoryText.copy(alpha = 0.88f)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = ObsidianDeep.copy(alpha = 0.7f),
                            border = BorderStroke(1.dp, style.bright.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = "${stages.count { it.stars >= 1 }}/${stages.size}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = style.bright,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // 3 Stage Cards for the selected tier
            items(stages, key = { "${it.difficulty.key}_${it.stageNumber}" }) { stage ->
                RiddleStageCard(
                    stage = stage,
                    isRoyal = stage.stageNumber == RiddleBank.STAGES_PER_TIER,
                    accent = style.bright,
                    container = style.container,
                    onClick = { onStartStage(stage.difficulty, stage.stageNumber) }
                )
            }

            // All 6 Tiers Progress Strip
            item {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.riddles_all_tiers_heading),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = IvoryText
                )
            }

            items(Difficulty.entries, key = { "overview_${it.key}" }) { diff ->
                val isUnlocked = diff in state.unlockedRiddleDifficulties
                val diffStages = state.riddleStagesByDifficulty[diff].orEmpty()
                val done = diffStages.count { it.stars >= 1 }
                val total = diffStages.size.coerceAtLeast(1)
                val diffStyle = difficultyStyle(diff)
                val prev = diff.previous()

                Surface(
                    modifier = Modifier
                        .testTag("riddle_overview_tier_${diff.key}")
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onSelectDifficulty(diff) },
                    shape = RoundedCornerShape(18.dp),
                    color = if (isUnlocked) ObsidianCard else ObsidianDeep.copy(alpha = 0.68f),
                    border = BorderStroke(
                        1.dp,
                        if (isUnlocked) diffStyle.accent.copy(alpha = 0.42f) else ObsidianBorder.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isUnlocked) diffStyle.container else ObsidianSurface
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isUnlocked) Icons.Rounded.AutoAwesome else Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = if (isUnlocked) diffStyle.bright else MutedSlate,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = diff.labelAr,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (isUnlocked) IvoryText else MutedSlate
                            )
                            Text(
                                text = if (isUnlocked) {
                                    "$done من $total مراحل مكتملة"
                                } else {
                                    stringResource(R.string.tier_locked_short_format, prev?.labelAr.orEmpty())
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isUnlocked) PearlText.copy(alpha = 0.78f) else MutedSlate
                            )
                        }

                        Text(
                            text = if (isUnlocked) "${(done * 100) / total}%" else stringResource(R.string.locked_badge),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (isUnlocked) diffStyle.bright else MutedSlate
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RiddleStatPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    accent: Color
) {
    Surface(
        shape = RoundedCornerShape(50.dp),
        color = ObsidianDeep.copy(alpha = 0.6f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(14.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = IvoryText
            )
        }
    }
}

@Composable
private fun RiddleStageCard(
    stage: StageInfo,
    isRoyal: Boolean,
    accent: Color,
    container: Color,
    onClick: () -> Unit
) {
    val visualCount = RiddleBank.getRiddlesForDifficulty(stage.difficulty)
        .count { it.stageNumber == stage.stageNumber && it.visualPuzzle != null }
    val textCount = (stage.questionCount - visualCount).coerceAtLeast(0)

    Surface(
        modifier = Modifier
            .testTag("riddle_stage_card_${stage.difficulty.key}_${stage.stageNumber}")
            .fillMaxWidth()
            .alpha(if (stage.isUnlocked) 1f else 0.58f)
            .clip(RoundedCornerShape(22.dp))
            .clickable(enabled = stage.isUnlocked, onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = if (stage.isUnlocked) ObsidianCard else ObsidianDeep,
        border = BorderStroke(
            if (isRoyal && stage.isUnlocked) 1.5.dp else 1.dp,
            when {
                !stage.isUnlocked -> ObsidianBorder.copy(alpha = 0.45f)
                isRoyal -> RoyalGoldLight.copy(alpha = 0.72f)
                stage.stars >= 1 -> accent.copy(alpha = 0.55f)
                else -> ObsidianBorder
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(if (stage.isUnlocked) container else ObsidianSurface),
                contentAlignment = Alignment.Center
            ) {
                when {
                    !stage.isUnlocked -> Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = stringResource(R.string.locked_badge),
                        tint = MutedSlate,
                        modifier = Modifier.size(22.dp)
                    )
                    isRoyal -> Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = stringResource(R.string.stage_royal_label),
                        tint = RoyalGoldLight,
                        modifier = Modifier.size(26.dp)
                    )
                    stage.stars >= 1 -> Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(24.dp)
                    )
                    else -> Text(
                        text = "${stage.stageNumber}",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = accent
                    )
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (isRoyal) {
                        "${stringResource(R.string.stage_label_format, stage.stageNumber)} • ${stringResource(R.string.stage_royal_label)}"
                    } else {
                        stringResource(R.string.stage_label_format, stage.stageNumber)
                    },
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (stage.isUnlocked) IvoryText else MutedSlate
                )
                Text(
                    text = if (stage.isUnlocked) {
                        "$visualCount مصوّر • $textCount ذكاء وحساب" +
                            if (stage.bestScore > 0) " • ${stringResource(R.string.stage_best_score_format, stage.bestScore)}" else ""
                    } else {
                        stringResource(R.string.stage_locked_hint)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (stage.isUnlocked) PearlText.copy(alpha = 0.8f) else MutedSlate
                )
                if (stage.isUnlocked && stage.stars > 0) {
                    AnimatedStarsRow(stars = stage.stars, maxStars = 3, starSize = 18.dp, spacing = 3.dp)
                }
            }

            if (stage.isUnlocked) {
                Surface(
                    shape = CircleShape,
                    color = RoyalGold.copy(alpha = 0.18f),
                    border = BorderStroke(1.dp, RoyalGoldLight.copy(alpha = 0.5f)),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = stringResource(R.string.stage_start),
                            tint = RoyalGoldLight,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}
