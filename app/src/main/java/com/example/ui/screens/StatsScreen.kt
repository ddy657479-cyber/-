package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AchievementInfo
import com.example.data.Difficulty
import com.example.ui.components.GoldBorderCard
import com.example.ui.components.achievementIcon
import com.example.ui.components.difficultyStyle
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
import com.example.ui.theme.SapphireMediumBright
import com.example.viewmodel.AppUiState

@Composable
fun StatsScreen(
    state: AppUiState,
    contentPadding: PaddingValues,
    onToggleSound: (Boolean) -> Unit,
    onToggleHaptics: (Boolean) -> Unit,
    onResetProgress: () -> Unit,
    onBackHome: () -> Unit
) {
    BackHandler { onBackHome() }
    var showResetDialog by remember { mutableStateOf(false) }

    val accuracy = if (state.profile.totalAnswered > 0) {
        (state.profile.totalCorrect * 100f) / state.profile.totalAnswered.toFloat()
    } else 0f
    val animAccuracy by animateFloatAsState(
        targetValue = (accuracy / 100f).coerceIn(0f, 1f),
        animationSpec = tween(900, easing = FastOutSlowInEasing),
        label = "accuracy_ring"
    )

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
            item {
                Text(
                    text = stringResource(R.string.stats_title),
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = IvoryText
                )
            }

            // Rank & Accuracy Showcase Card
            item {
                GoldBorderCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 26.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(104.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val stroke = 10.dp.toPx()
                                val inset = stroke / 2f
                                val s = Size(size.width - stroke, size.height - stroke)
                                drawArc(
                                    color = ObsidianBorder.copy(alpha = 0.45f),
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    topLeft = Offset(inset, inset),
                                    size = s,
                                    style = Stroke(stroke, cap = StrokeCap.Round)
                                )
                                drawArc(
                                    brush = Brush.sweepGradient(
                                        listOf(RoyalGoldDark, RoyalGoldLight, RoyalGold)
                                    ),
                                    startAngle = -90f,
                                    sweepAngle = 360f * animAccuracy,
                                    useCenter = false,
                                    topLeft = Offset(inset, inset),
                                    size = s,
                                    style = Stroke(stroke, cap = StrokeCap.Round)
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${accuracy.toInt()}%",
                                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = RoyalGoldLight
                                )
                                Text(
                                    text = stringResource(R.string.result_accuracy),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MutedSlate
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.WorkspacePremium,
                                    contentDescription = null,
                                    tint = RoyalGoldLight,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = state.rank.titleAr,
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = IvoryText
                                )
                            }

                            if (state.rank.nextRankTitleAr != null && state.rank.nextXp != null) {
                                Text(
                                    text = "الرتبة التالية: ${state.rank.nextRankTitleAr}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PearlText
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(50.dp))
                                        .background(Color.White.copy(alpha = 0.1f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(state.rank.progress.coerceAtLeast(0.04f))
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(50.dp))
                                            .background(Brush.horizontalGradient(listOf(RoyalGoldDark, RoyalGoldLight)))
                                    )
                                }
                                Text(
                                    text = "${state.profile.totalXp} / ${state.rank.nextXp} ${stringResource(R.string.points_label)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = RoyalGoldLight
                                )
                            } else {
                                Text(
                                    text = "بلغت أعلى رتبة في تاج المعرفة!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = RoyalGoldLight
                                )
                            }
                        }
                    }
                }
            }

            // 2x2 Key Metrics
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricTile(
                            icon = Icons.Rounded.AutoGraph,
                            tint = RoyalGoldLight,
                            value = state.profile.totalXp.toString(),
                            label = stringResource(R.string.stats_total_xp),
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            icon = Icons.Rounded.Star,
                            tint = RoyalGold,
                            value = "${state.totalStarsEarned}/${state.totalStarsMax}",
                            label = stringResource(R.string.stats_stars_earned),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricTile(
                            icon = Icons.Rounded.Quiz,
                            tint = SapphireMediumBright,
                            value = state.profile.totalAnswered.toString(),
                            label = stringResource(R.string.stats_answered),
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            icon = Icons.Rounded.LocalFireDepartment,
                            tint = FlameOrange,
                            value = state.profile.bestStreak.toString(),
                            label = stringResource(R.string.stats_best_streak),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Tier Mastery Breakdown
            item {
                GoldBorderCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.stats_mastery_heading),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = IvoryText
                        )
                        Difficulty.entries.forEach { diff ->
                            val style = difficultyStyle(diff)
                            val stages = state.stagesByDifficulty[diff].orEmpty()
                            val earned = stages.sumOf { it.stars }
                            val max = (stages.size * 3).coerceAtLeast(1)
                            val frac = earned.toFloat() / max.toFloat()
                            val animFrac by animateFloatAsState(
                                targetValue = frac,
                                animationSpec = tween(700),
                                label = "mastery_${diff.key}"
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = style.icon,
                                            contentDescription = null,
                                            tint = style.bright,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = diff.labelAr,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = IvoryText
                                        )
                                    }
                                    Text(
                                        text = "$earned / $max ★",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = style.bright
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50.dp))
                                        .background(Color.White.copy(alpha = 0.08f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(animFrac.coerceAtLeast(0.02f))
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(50.dp))
                                            .background(Brush.horizontalGradient(listOf(style.accent, style.bright)))
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Achievements Heading
            item {
                Text(
                    text = stringResource(R.string.stats_achievements_heading),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = IvoryText
                )
            }

            // 2-column Achievement Rows
            val chunked = state.achievements.chunked(2)
            items(chunked.size) { rowIdx ->
                val pair = chunked[rowIdx]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pair.forEach { ach ->
                        AchievementCard(ach, modifier = Modifier.weight(1f))
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            // Settings Card
            item {
                GoldBorderCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.stats_settings_heading),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = IvoryText,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        SettingSwitchRow(
                            icon = Icons.Rounded.VolumeUp,
                            label = stringResource(R.string.setting_sound),
                            checked = state.profile.soundEnabled,
                            onCheckedChange = onToggleSound,
                            tag = "setting_sound_switch"
                        )
                        SettingSwitchRow(
                            icon = Icons.Rounded.Vibration,
                            label = stringResource(R.string.setting_haptics),
                            checked = state.profile.hapticsEnabled,
                            onCheckedChange = onToggleHaptics,
                            tag = "setting_haptics_switch"
                        )
                        Row(
                            modifier = Modifier
                                .testTag("reset_progress_button")
                                .fillMaxWidth()
                                .height(52.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { showResetDialog = true }
                                .padding(horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = null,
                                tint = RubyHardBright,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = stringResource(R.string.setting_reset),
                                style = MaterialTheme.typography.titleSmall,
                                color = RubyHardBright
                            )
                        }
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = ObsidianCard,
            titleContentColor = IvoryText,
            textContentColor = PearlText,
            title = { Text(stringResource(R.string.reset_dialog_title), style = MaterialTheme.typography.titleLarge) },
            text = { Text(stringResource(R.string.reset_dialog_body), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    modifier = Modifier.testTag("confirm_reset_button")
                ) {
                    Text(stringResource(R.string.reset_confirm), color = RubyHardBright, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(stringResource(R.string.cancel), color = PearlText)
                }
            }
        )
    }
}

@Composable
private fun MetricTile(
    icon: ImageVector,
    tint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = ObsidianCard.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, ObsidianBorder.copy(alpha = 0.65f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(tint.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            }
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = IvoryText
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlate,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun AchievementCard(
    info: AchievementInfo,
    modifier: Modifier = Modifier
) {
    val borderColor = if (info.isUnlocked) RoyalGoldLight.copy(alpha = 0.55f) else ObsidianBorder.copy(alpha = 0.5f)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = if (info.isUnlocked) ObsidianCard else ObsidianDeep.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            if (info.isUnlocked) RoyalGold.copy(alpha = 0.22f) else ObsidianBorder.copy(alpha = 0.25f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = achievementIcon(info.iconKey),
                        contentDescription = null,
                        tint = if (info.isUnlocked) RoyalGoldLight else MutedSlate,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Text(
                    text = if (info.isUnlocked) stringResource(R.string.unlocked_badge) else info.progressText,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (info.isUnlocked) RoyalGoldLight else MutedSlate
                )
            }
            Text(
                text = info.titleAr,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = if (info.isUnlocked) IvoryText else PearlText.copy(alpha = 0.75f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = info.descriptionAr,
                style = MaterialTheme.typography.bodySmall,
                color = MutedSlate,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SettingSwitchRow(
    icon: ImageVector,
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = RoyalGoldLight, modifier = Modifier.size(22.dp))
            Text(text = label, style = MaterialTheme.typography.titleSmall, color = IvoryText)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(tag),
            colors = SwitchDefaults.colors(
                checkedThumbColor = ObsidianDeep,
                checkedTrackColor = RoyalGold,
                uncheckedThumbColor = MutedSlate,
                uncheckedTrackColor = ObsidianDeep
            )
        )
    }
}
