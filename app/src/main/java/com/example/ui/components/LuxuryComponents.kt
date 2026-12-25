package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.Difficulty
import com.example.data.QuizCategory
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.AmethystVeryHard
import com.example.ui.theme.AmethystVeryHardBright
import com.example.ui.theme.AmethystVeryHardContainer
import com.example.ui.theme.CosmicUltra
import com.example.ui.theme.CosmicUltraBright
import com.example.ui.theme.CosmicUltraContainer
import com.example.ui.theme.CosmicUltraGlow
import com.example.ui.theme.EmeraldEasy
import com.example.ui.theme.EmeraldEasyBright
import com.example.ui.theme.EmeraldEasyContainer
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.RubyHard
import com.example.ui.theme.RubyHardBright
import com.example.ui.theme.RubyHardContainer
import com.example.ui.theme.SapphireMedium
import com.example.ui.theme.SapphireMediumBright
import com.example.ui.theme.SapphireMediumContainer
import com.example.ui.theme.SovereignMaster
import com.example.ui.theme.SovereignMasterBright
import com.example.ui.theme.SovereignMasterContainer
import com.example.viewmodel.AppScreen
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

data class DifficultyStyle(
    val accent: Color,
    val bright: Color,
    val secondaryGlow: Color,
    val container: Color,
    val icon: ImageVector,
    val imageRes: Int?,
    val descRes: Int,
    val badgeText: String? = null
)

fun difficultyStyle(difficulty: Difficulty): DifficultyStyle = when (difficulty) {
    Difficulty.EASY -> DifficultyStyle(
        accent = EmeraldEasy,
        bright = EmeraldEasyBright,
        secondaryGlow = EmeraldEasyBright,
        container = EmeraldEasyContainer,
        icon = Icons.Rounded.Eco,
        imageRes = R.drawable.img_tier_easy_1798204032862,
        descRes = R.string.tier_easy_desc
    )
    Difficulty.MEDIUM -> DifficultyStyle(
        accent = SapphireMedium,
        bright = SapphireMediumBright,
        secondaryGlow = SapphireMediumBright,
        container = SapphireMediumContainer,
        icon = Icons.Rounded.Explore,
        imageRes = R.drawable.img_tier_medium_1798204034301,
        descRes = R.string.tier_medium_desc
    )
    Difficulty.HARD -> DifficultyStyle(
        accent = RubyHard,
        bright = RubyHardBright,
        secondaryGlow = RoyalGoldLight,
        container = RubyHardContainer,
        icon = Icons.Rounded.WorkspacePremium,
        imageRes = R.drawable.img_tier_hard_1798204034686,
        descRes = R.string.tier_hard_desc
    )
    Difficulty.VERY_HARD -> DifficultyStyle(
        accent = AmethystVeryHard,
        bright = AmethystVeryHardBright,
        secondaryGlow = RubyHardBright,
        container = AmethystVeryHardContainer,
        icon = Icons.Rounded.Whatshot,
        imageRes = null,
        descRes = R.string.tier_very_hard_desc,
        badgeText = "متقدّم"
    )
    Difficulty.MASTER -> DifficultyStyle(
        accent = SovereignMaster,
        bright = SovereignMasterBright,
        secondaryGlow = RoyalGoldLight,
        container = SovereignMasterContainer,
        icon = Icons.Rounded.MilitaryTech,
        imageRes = null,
        descRes = R.string.tier_master_desc,
        badgeText = "نخبة"
    )
    Difficulty.ULTRA -> DifficultyStyle(
        accent = CosmicUltra,
        bright = CosmicUltraBright,
        secondaryGlow = CosmicUltraGlow,
        container = CosmicUltraContainer,
        icon = Icons.Rounded.Diamond,
        imageRes = null,
        descRes = R.string.tier_ultra_desc,
        badgeText = "مستحيل"
    )
}

fun categoryIcon(category: QuizCategory): ImageVector = when (category) {
    QuizCategory.GEOGRAPHY -> Icons.Rounded.Public
    QuizCategory.HISTORY -> Icons.Rounded.HistoryEdu
    QuizCategory.SCIENCE -> Icons.Rounded.Science
    QuizCategory.ISLAMIC -> Icons.Rounded.Mosque
    QuizCategory.LITERATURE -> Icons.Rounded.MenuBook
    QuizCategory.SPORTS -> Icons.Rounded.SportsSoccer
    QuizCategory.SPACE -> Icons.Rounded.RocketLaunch
    QuizCategory.TECH -> Icons.Rounded.Computer
    QuizCategory.NATURE -> Icons.Rounded.Eco
    QuizCategory.ARTS -> Icons.Rounded.Palette
}

fun achievementIcon(key: String): ImageVector = when (key) {
    "rocket" -> Icons.Rounded.RocketLaunch
    "flame" -> Icons.Rounded.LocalFireDepartment
    "crown" -> Icons.Rounded.WorkspacePremium
    "easy" -> Icons.Rounded.Shield
    "medium" -> Icons.Rounded.Explore
    "hard" -> Icons.Rounded.Verified
    "very_hard" -> Icons.Rounded.Whatshot
    "master" -> Icons.Rounded.MilitaryTech
    "ultra" -> Icons.Rounded.Diamond
    "book" -> Icons.Rounded.MenuBook
    "diamond" -> Icons.Rounded.Diamond
    else -> Icons.Rounded.AutoAwesome
}

@Composable
fun TierVisualCrest(
    difficulty: Difficulty,
    modifier: Modifier = Modifier,
    showIcon: Boolean = true
) {
    val style = difficultyStyle(difficulty)
    if (style.imageRes != null) {
        LuxuryDrawableImage(
            resId = style.imageRes,
            contentDescription = stringResource(R.string.cd_tier_art, difficulty.labelAr),
            modifier = modifier
        )
    } else {
        val infinite = rememberInfiniteTransition(label = "crest_${difficulty.key}")
        val rot by infinite.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (difficulty == Difficulty.ULTRA) 14000 else 22000,
                    easing = LinearEasing
                ),
                repeatMode = RepeatMode.Restart
            ),
            label = "crest_rot"
        )
        Box(
            modifier = modifier.background(
                Brush.radialGradient(
                    colors = listOf(
                        style.accent.copy(alpha = 0.45f),
                        style.container,
                        ObsidianDeep
                    )
                )
            ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val r = size.minDimension * 0.42f

                // Ambient secondary halo for Ultra / Master / Very Hard
                drawCircle(
                    brush = Brush.radialGradient(
                        listOf(style.secondaryGlow.copy(alpha = 0.3f), Color.Transparent),
                        center = center,
                        radius = size.minDimension * 0.56f
                    ),
                    radius = size.minDimension * 0.56f,
                    center = center
                )

                // Outer rotating geometric star polygon
                rotate(rot, pivot = center) {
                    val path = Path()
                    val pts = if (difficulty == Difficulty.ULTRA) 8 else 6
                    for (i in 0 until pts * 2) {
                        val rad = if (i % 2 == 0) r else r * 0.62f
                        val ang = i * PI / pts
                        val x = center.x + (cos(ang) * rad).toFloat()
                        val y = center.y + (sin(ang) * rad).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(
                        path = path,
                        color = style.bright.copy(alpha = 0.72f),
                        style = Stroke(width = 1.6.dp.toPx())
                    )
                }

                // Counter-rotating inner ornate octagram
                rotate(-rot * 0.7f, pivot = center) {
                    val path = Path()
                    val pts = 8
                    val innerR = r * 0.76f
                    for (i in 0 until pts * 2) {
                        val rad = if (i % 2 == 0) innerR else innerR * 0.5f
                        val ang = i * PI / pts
                        val x = center.x + (cos(ang) * rad).toFloat()
                        val y = center.y + (sin(ang) * rad).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(
                        path = path,
                        color = style.secondaryGlow.copy(alpha = 0.55f),
                        style = Stroke(width = 1.2.dp.toPx())
                    )
                }

                drawCircle(
                    color = style.bright.copy(alpha = 0.35f),
                    radius = r * 1.12f,
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )
            }
            if (showIcon) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(style.bright.copy(alpha = 0.25f), style.accent.copy(alpha = 0.45f))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = style.icon,
                        contentDescription = stringResource(R.string.cd_tier_art, difficulty.labelAr),
                        tint = if (difficulty == Difficulty.ULTRA) IvoryText else style.bright,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun LuxuryDrawableImage(
    resId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: androidx.compose.ui.layout.ContentScale = androidx.compose.ui.layout.ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(resId) else null
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

@Composable
fun LuxuryBackground(
    accentGlow: Color = RoyalGold,
    content: @Composable () -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "bg_pulse")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bg_drift"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(ObsidianDeep, ObsidianBg, Color(0xFF0E1529), ObsidianDeep)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft radial top ambient glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accentGlow.copy(alpha = 0.14f + drift * 0.04f), Color.Transparent),
                    center = Offset(w * (0.25f + drift * 0.1f), h * 0.08f),
                    radius = w * 0.9f
                ),
                radius = w * 0.9f,
                center = Offset(w * (0.25f + drift * 0.1f), h * 0.08f)
            )

            // Secondary bottom-right sapphire glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SapphireMedium.copy(alpha = 0.07f), Color.Transparent),
                    center = Offset(w * 0.85f, h * 0.85f),
                    radius = w * 0.75f
                ),
                radius = w * 0.75f,
                center = Offset(w * 0.85f, h * 0.85f)
            )

            // Subtle Islamic eight-pointed star lattice pattern
            val cellSize = 110.dp.toPx()
            val cols = (w / cellSize).toInt() + 2
            val rows = (h / cellSize).toInt() + 2
            val strokeColor = RoyalGold.copy(alpha = 0.045f)
            val stroke = Stroke(width = 1.dp.toPx())
            val starRadius = cellSize * 0.24f

            for (r in 0..rows) {
                for (c in 0..cols) {
                    val cx = c * cellSize + if (r % 2 == 0) 0f else cellSize * 0.5f
                    val cy = r * cellSize
                    val path = Path()
                    val points = 8
                    for (i in 0 until points * 2) {
                        val radius = if (i % 2 == 0) starRadius else starRadius * 0.48f
                        val angle = (i * PI / points)
                        val x = cx + (cos(angle) * radius).toFloat()
                        val y = cy + (sin(angle) * radius).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(path = path, color = strokeColor, style = stroke)
                }
            }
        }
        content()
    }
}

@Composable
fun GoldBorderCard(
    modifier: Modifier = Modifier,
    containerColor: Color = ObsidianCard.copy(alpha = 0.92f),
    borderBrush: Brush = Brush.linearGradient(
        colors = listOf(
            RoyalGoldLight.copy(alpha = 0.42f),
            RoyalGold.copy(alpha = 0.16f),
            ObsidianBorder.copy(alpha = 0.4f)
        )
    ),
    cornerRadius: Dp = 22.dp,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor,
        border = BorderStroke(1.dp, borderBrush),
        tonalElevation = 4.dp
    ) {
        content()
    }
}

@Composable
fun AnimatedStarsRow(
    stars: Int,
    maxStars: Int = 3,
    starSize: Dp = 20.dp,
    spacing: Dp = 4.dp,
    animatePop: Boolean = false
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..maxStars) {
            val isEarned = i <= stars
            val popScale = remember(stars, i, animatePop) {
                Animatable(if (animatePop && isEarned) 0.2f else 1f)
            }
            LaunchedEffect(stars, animatePop) {
                if (animatePop && isEarned) {
                    kotlinx.coroutines.delay(i * 180L)
                    popScale.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    )
                }
            }
            Icon(
                imageVector = if (isEarned) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                contentDescription = null,
                tint = if (isEarned) RoyalGoldLight else MutedSlate.copy(alpha = 0.4f),
                modifier = Modifier
                    .size(starSize)
                    .scale(popScale.value)
            )
        }
    }
}

@Composable
fun CircularTimerGauge(
    timeRemaining: Int,
    maxTime: Int,
    modifier: Modifier = Modifier
) {
    val fraction = if (maxTime > 0) (timeRemaining.toFloat() / maxTime.toFloat()).coerceIn(0f, 1f) else 0f
    val animatedFraction by animateFloatAsState(
        targetValue = fraction,
        animationSpec = tween(durationMillis = 450, easing = FastOutSlowInEasing),
        label = "timer_arc"
    )
    val ringColor by animateColorAsState(
        targetValue = when {
            timeRemaining <= 5 -> RubyHardBright
            timeRemaining <= 10 -> AmberWarning
            else -> RoyalGoldLight
        },
        animationSpec = tween(300),
        label = "timer_color"
    )
    val urgentPulse = if (timeRemaining in 1..5) {
        val inf = rememberInfiniteTransition(label = "urgent")
        inf.animateFloat(
            initialValue = 1f,
            targetValue = 1.12f,
            animationSpec = infiniteRepeatable(tween(380), RepeatMode.Reverse),
            label = "urgent_scale"
        ).value
    } else 1f

    Box(
        modifier = modifier
            .size(54.dp)
            .scale(urgentPulse),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 4.5.dp.toPx()
            val inset = strokeWidth / 2f
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
            drawCircle(
                color = ObsidianCard.copy(alpha = 0.9f),
                radius = size.minDimension / 2f - strokeWidth
            )
            drawArc(
                color = ObsidianBorder.copy(alpha = 0.55f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedFraction,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        Text(
            text = timeRemaining.toString(),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = ringColor
        )
    }
}

private data class ConfettiParticle(
    val startX: Float,
    val startY: Float,
    val vx: Float,
    val vy: Float,
    val size: Float,
    val color: Color,
    val rotationSpeed: Float,
    val isCircle: Boolean
)

@Composable
fun ConfettiBurstOverlay(
    trigger: Int,
    modifier: Modifier = Modifier
) {
    if (trigger <= 0) return
    val progress = remember(trigger) { Animatable(0f) }
    val particles = remember(trigger) {
        val rng = Random(trigger * 9973 + 17)
        val palette = listOf(RoyalGoldLight, RoyalGold, EmeraldEasyBright, SapphireMediumBright, IvoryText, RubyHardBright)
        List(46) {
            val angle = rng.nextDouble(0.0, 2 * PI)
            val speed = 0.25f + rng.nextFloat() * 0.72f
            ConfettiParticle(
                startX = 0.5f + (rng.nextFloat() - 0.5f) * 0.16f,
                startY = 0.34f + (rng.nextFloat() - 0.5f) * 0.08f,
                vx = (cos(angle) * speed).toFloat(),
                vy = (sin(angle) * speed).toFloat() - 0.32f,
                size = 7f + rng.nextFloat() * 9f,
                color = palette[rng.nextInt(palette.size)],
                rotationSpeed = (rng.nextFloat() - 0.5f) * 540f,
                isCircle = rng.nextBoolean()
            )
        }
    }

    LaunchedEffect(trigger) {
        progress.snapTo(0f)
        progress.animateTo(1f, animationSpec = tween(durationMillis = 1250, easing = FastOutSlowInEasing))
    }

    if (progress.value < 1f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val t = progress.value
            val alpha = (1f - t * t).coerceIn(0f, 1f)
            particles.forEach { p ->
                val x = (p.startX + p.vx * t * 0.55f) * size.width
                val y = (p.startY + p.vy * t * 0.45f + 0.55f * t * t) * size.height
                if (p.isCircle) {
                    drawCircle(
                        color = p.color.copy(alpha = alpha),
                        radius = p.size * (1f - t * 0.25f),
                        center = Offset(x, y)
                    )
                } else {
                    rotate(degrees = p.rotationSpeed * t, pivot = Offset(x, y)) {
                        drawRect(
                            color = p.color.copy(alpha = alpha),
                            topLeft = Offset(x - p.size, y - p.size * 0.55f),
                            size = Size(p.size * 2f, p.size * 1.1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LuxuryBottomBar(
    currentScreen: AppScreen,
    onSelect: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        Triple(AppScreen.Home, R.string.nav_home, Icons.Rounded.Home to Icons.Outlined.Home),
        Triple(AppScreen.Stages, R.string.nav_stages, Icons.Rounded.Map to Icons.Outlined.Map),
        Triple(AppScreen.Riddles, R.string.nav_riddles, Icons.Rounded.Extension to Icons.Outlined.Extension),
        Triple(AppScreen.Stats, R.string.nav_stats, Icons.Rounded.BarChart to Icons.Outlined.BarChart)
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = ObsidianSurface.copy(alpha = 0.96f),
            border = BorderStroke(
                1.dp,
                Brush.horizontalGradient(
                    listOf(RoyalGold.copy(alpha = 0.25f), RoyalGoldLight.copy(alpha = 0.45f), RoyalGold.copy(alpha = 0.25f))
                )
            ),
            shadowElevation = 14.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { (screen, labelRes, icons) ->
                    val selected = currentScreen == screen
                    val pillColor by animateColorAsState(
                        targetValue = if (selected) RoyalGold.copy(alpha = 0.18f) else Color.Transparent,
                        animationSpec = tween(220),
                        label = "nav_pill"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) RoyalGoldLight else MutedSlate,
                        animationSpec = tween(220),
                        label = "nav_content"
                    )
                    val tag = when (screen) {
                        AppScreen.Home -> "nav_home"
                        AppScreen.Stages -> "nav_stages"
                        AppScreen.Riddles -> "nav_riddles"
                        AppScreen.Stats -> "nav_stats"
                        else -> "nav_other"
                    }

                    Row(
                        modifier = Modifier
                            .testTag(tag)
                            .height(48.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(pillColor)
                            .clickable { onSelect(screen) }
                            .padding(horizontal = if (selected) 14.dp else 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (selected) icons.first else icons.second,
                            contentDescription = stringResource(labelRes),
                            tint = contentColor,
                            modifier = Modifier.size(22.dp)
                        )
                        if (selected) {
                            Text(
                                text = stringResource(labelRes),
                                style = MaterialTheme.typography.labelLarge,
                                color = contentColor
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GoldPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    Surface(
        modifier = modifier
            .height(54.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = Color.Transparent,
        shadowElevation = 8.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(RoyalGoldDark, RoyalGold, RoyalGoldLight)
                    )
                )
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = ObsidianDeep,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.size(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = ObsidianDeep
                )
            }
        }
    }
}
