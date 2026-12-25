package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.LocalFireDepartment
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Difficulty
import com.example.data.QuestionBank
import com.example.ui.components.GoldBorderCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.LuxuryDrawableImage
import com.example.ui.components.TierVisualCrest
import com.example.ui.components.difficultyStyle
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.PearlText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.RoyalGoldLight
import com.example.viewmodel.AppUiState

@Composable
fun HomeScreen(
    state: AppUiState,
    contentPadding: PaddingValues,
    onContinueClick: () -> Unit,
    onQuickMixClick: () -> Unit,
    onSelectDifficulty: (Difficulty) -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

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
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Luxury Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(listOf(RoyalGoldLight, RoyalGoldDark))
                                )
                                .padding(2.dp)
                                .clip(CircleShape)
                                .background(ObsidianDeep),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WorkspacePremium,
                                contentDescription = stringResource(R.string.app_name),
                                tint = RoyalGoldLight,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = IvoryText
                            )
                            Text(
                                text = state.rank.titleAr,
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalGoldLight
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatBadgeChip(
                            icon = Icons.Rounded.Star,
                            iconTint = RoyalGoldLight,
                            value = "${state.totalStarsEarned}/${state.totalStarsMax}"
                        )
                        StatBadgeChip(
                            icon = Icons.Rounded.LocalFireDepartment,
                            iconTint = FlameOrange,
                            value = "${state.profile.bestStreak}"
                        )
                    }
                }
            }

            // Hero Banner Card with generated mandala artwork
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(420)) + slideInVertically(initialOffsetY = { 40 })
                ) {
                    GoldBorderCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 26.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(224.dp)
                        ) {
                            LuxuryDrawableImage(
                                resId = R.drawable.img_hero_crown_1798204034479,
                                contentDescription = stringResource(R.string.cd_hero_art),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            // Gradient scrim protecting right-side Arabic text legibility (RTL)
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                ObsidianDeep.copy(alpha = 0.08f),
                                                ObsidianDeep.copy(alpha = 0.55f),
                                                ObsidianDeep.copy(alpha = 0.92f)
                                            )
                                        )
                                    )
                            )

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(20.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50.dp),
                                    color = RoyalGold.copy(alpha = 0.18f),
                                    border = BorderStroke(1.dp, RoyalGoldLight.copy(alpha = 0.45f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = RoyalGoldLight,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = stringResource(R.string.hero_badge),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = RoyalGoldLight
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier.fillMaxWidth(0.74f),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.hero_title),
                                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = IvoryText
                                    )
                                    val masteryFraction = if (state.totalStagesCount > 0) {
                                        state.completedStagesCount.toFloat() / state.totalStagesCount.toFloat()
                                    } else 0f
                                    val animProgress by animateFloatAsState(
                                        targetValue = masteryFraction,
                                        animationSpec = spring(stiffness = Spring.StiffnessVeryLow),
                                        label = "hero_progress"
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "${stringResource(R.string.total_progress_label)}: ${state.completedStagesCount}/${state.totalStagesCount}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PearlText
                                        )
                                        Text(
                                            text = stringResource(R.string.questions_count_format, state.totalQuestionCount),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = RoyalGoldLight
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(50.dp))
                                            .background(Color.White.copy(alpha = 0.14f))
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth(animProgress.coerceAtLeast(0.03f))
                                                .height(7.dp)
                                                .clip(RoundedCornerShape(50.dp))
                                                .background(
                                                    Brush.horizontalGradient(listOf(RoyalGoldDark, RoyalGoldLight))
                                                )
                                        )
                                    }
                                }

                                GoldPrimaryButton(
                                    text = stringResource(R.string.hero_cta_continue),
                                    icon = Icons.Rounded.PlayArrow,
                                    onClick = onContinueClick,
                                    modifier = Modifier
                                        .testTag("hero_continue_button")
                                        .fillMaxWidth(0.68f)
                                        .height(48.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Quick Mixed Challenge Banner
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(520)) + slideInVertically(initialOffsetY = { 50 })
                ) {
                    Surface(
                        modifier = Modifier
                            .testTag("quick_mix_button")
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                            .clickable(onClick = onQuickMixClick),
                        shape = RoundedCornerShape(22.dp),
                        color = ObsidianCard.copy(alpha = 0.94f),
                        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        Brush.linearGradient(
                                            listOf(RoyalGold.copy(alpha = 0.28f), RoyalGoldDark.copy(alpha = 0.14f))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bolt,
                                    contentDescription = null,
                                    tint = RoyalGoldLight,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.quick_mix_title),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = IvoryText
                                )
                                Text(
                                    text = stringResource(
                                        if (state.unlockedDifficulties.size >= Difficulty.entries.size) {
                                            R.string.quick_mix_subtitle
                                        } else {
                                            R.string.quick_mix_subtitle_unlocked
                                        }
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedSlate
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(RoyalGold.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = RoyalGoldLight,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Section Heading
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.choose_level_heading),
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = IvoryText
                    )
                    Text(
                        text = "${state.profile.totalXp} ${stringResource(R.string.points_label)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalGoldLight
                    )
                }
            }

            // Six Luxury Difficulty Tier Cards (sequentially unlocked)
            Difficulty.entries.forEachIndexed { index, difficulty ->
                item {
                    val stages = state.stagesByDifficulty[difficulty].orEmpty()
                    val earnedStars = stages.sumOf { it.stars }
                    val maxStars = stages.size * 3
                    val completedCount = stages.count { it.stars >= 1 }
                    val qCount = QuestionBank.getQuestionCount(difficulty)
                    val isUnlocked = difficulty in state.unlockedDifficulties
                    val previousLabel = difficulty.previous()?.labelAr

                    AnimatedVisibility(
                        visible = visible,
                        enter = fadeIn(tween(450 + index * 120)) +
                            slideInVertically(initialOffsetY = { 60 + index * 20 })
                    ) {
                        DifficultyTierCard(
                            difficulty = difficulty,
                            questionCount = qCount,
                            completedStages = completedCount,
                            totalStages = stages.size,
                            earnedStars = earnedStars,
                            maxStars = maxStars,
                            isUnlocked = isUnlocked,
                            previousTierLabel = previousLabel,
                            onClick = { onSelectDifficulty(difficulty) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBadgeChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    value: String
) {
    Surface(
        shape = RoundedCornerShape(50.dp),
        color = ObsidianCard.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = IvoryText
            )
        }
    }
}

@Composable
private fun DifficultyTierCard(
    difficulty: Difficulty,
    questionCount: Int,
    completedStages: Int,
    totalStages: Int,
    earnedStars: Int,
    maxStars: Int,
    isUnlocked: Boolean,
    previousTierLabel: String?,
    onClick: () -> Unit
) {
    val style = difficultyStyle(difficulty)
    val progress = if (totalStages > 0) completedStages.toFloat() / totalStages.toFloat() else 0f
    val animProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = spring(stiffness = Spring.StiffnessVeryLow),
        label = "tier_prog_${difficulty.key}"
    )

    val isUltra = difficulty == Difficulty.ULTRA
    val isMaster = difficulty == Difficulty.MASTER

    Surface(
        modifier = Modifier
            .testTag("tier_card_${difficulty.key}")
            .fillMaxWidth()
            .alpha(if (isUnlocked) 1f else 0.72f)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = ObsidianCard.copy(alpha = 0.96f),
        border = BorderStroke(
            width = if ((isUltra || isMaster) && isUnlocked) 1.6.dp else 1.2.dp,
            brush = Brush.horizontalGradient(
                when {
                    !isUnlocked -> listOf(MutedSlate.copy(alpha = 0.35f), MutedSlate.copy(alpha = 0.14f))
                    isUltra -> listOf(style.bright, style.secondaryGlow, RoyalGoldLight)
                    else -> listOf(style.bright.copy(alpha = 0.6f), style.accent.copy(alpha = 0.2f))
                }
            )
        ),
        shadowElevation = if (isUltra && isUnlocked) 12.dp else if (isUnlocked) 6.dp else 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        when {
                            !isUnlocked -> listOf(ObsidianDeep.copy(alpha = 0.55f), Color.Transparent)
                            isUltra -> listOf(style.container.copy(alpha = 0.65f), style.secondaryGlow.copy(alpha = 0.08f), Color.Transparent)
                            else -> listOf(style.container.copy(alpha = 0.38f), Color.Transparent)
                        }
                    )
                )
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Jewel 3D Illustration OR Ornate Animated Crest (with centered lock overlay when locked)
            Box(
                modifier = Modifier
                    .size(width = 104.dp, height = 86.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(style.container)
            ) {
                TierVisualCrest(
                    difficulty = difficulty,
                    modifier = Modifier.fillMaxSize().alpha(if (isUnlocked) 1f else 0.36f),
                    showIcon = isUnlocked
                )
                if (!isUnlocked) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(ObsidianDeep.copy(alpha = 0.58f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(ObsidianCard.copy(alpha = 0.92f))
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = stringResource(R.string.locked_badge),
                                tint = RoyalGoldLight.copy(alpha = 0.85f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                } else if (style.imageRes != null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(6.dp)
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(ObsidianDeep.copy(alpha = 0.78f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = style.icon,
                            contentDescription = null,
                            tint = style.bright,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = difficulty.labelAr,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (isUnlocked) style.bright else IvoryText.copy(alpha = 0.65f)
                        )
                        if (isUnlocked && style.badgeText != null) {
                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = style.secondaryGlow.copy(alpha = 0.18f),
                                border = BorderStroke(0.8.dp, style.secondaryGlow.copy(alpha = 0.55f))
                            ) {
                                Text(
                                    text = style.badgeText,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (isUltra) style.secondaryGlow else style.bright,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = if (isUnlocked) style.accent.copy(alpha = 0.16f) else Color.White.copy(alpha = 0.08f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            if (!isUnlocked) {
                                Icon(
                                    imageVector = Icons.Rounded.Lock,
                                    contentDescription = null,
                                    tint = MutedSlate,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = stringResource(R.string.locked_badge),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MutedSlate
                                )
                            } else {
                                Text(
                                    text = stringResource(R.string.questions_count_format, questionCount),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = style.bright
                                )
                            }
                        }
                    }
                }

                Text(
                    text = if (!isUnlocked && previousTierLabel != null) {
                        stringResource(R.string.tier_locked_short_format, previousTierLabel)
                    } else {
                        stringResource(style.descRes)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isUnlocked) PearlText.copy(alpha = 0.85f) else RoyalGoldLight.copy(alpha = 0.72f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Progress track
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(Color.White.copy(alpha = 0.1f))
                ) {
                    if (isUnlocked) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(animProgress.coerceAtLeast(0.04f))
                                .height(6.dp)
                                .clip(RoundedCornerShape(50.dp))
                                .background(Brush.horizontalGradient(listOf(style.accent, style.bright)))
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isUnlocked) {
                            "$completedStages / $totalStages ${stringResource(R.string.nav_stages)}"
                        } else {
                            stringResource(R.string.questions_count_format, questionCount)
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSlate
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = if (isUnlocked) RoyalGoldLight else MutedSlate,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "$earnedStars/$maxStars",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (isUnlocked) RoyalGoldLight else MutedSlate
                        )
                    }
                }
            }
        }
    }
}
