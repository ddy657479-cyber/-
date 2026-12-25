package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PatternTile
import com.example.data.PuzzleShape
import com.example.data.PuzzleTone
import com.example.data.ScaleItem
import com.example.data.VisualPuzzleSpec
import com.example.ui.theme.AmethystVeryHardBright
import com.example.ui.theme.CosmicUltraBright
import com.example.ui.theme.EmeraldEasyBright
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianCardElevated
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.RubyHardBright
import com.example.ui.theme.SapphireMediumBright
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private fun puzzleColor(tone: PuzzleTone): Color = when (tone) {
    PuzzleTone.GOLD -> RoyalGoldLight
    PuzzleTone.EMERALD -> EmeraldEasyBright
    PuzzleTone.SAPPHIRE -> SapphireMediumBright
    PuzzleTone.RUBY -> RubyHardBright
    PuzzleTone.AMETHYST -> AmethystVeryHardBright
    PuzzleTone.CYAN -> CosmicUltraBright
    PuzzleTone.IVORY -> IvoryText
    PuzzleTone.MUTED -> MutedSlate
}

@Composable
fun VisualPuzzleCard(
    spec: VisualPuzzleSpec,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = spec.caption ?: "لغز بصري تفاعلي"
            },
        shape = RoundedCornerShape(20.dp),
        color = ObsidianDeep.copy(alpha = 0.86f),
        border = BorderStroke(
            1.dp,
            Brush.linearGradient(
                listOf(RoyalGoldLight.copy(alpha = 0.5f), ObsidianBorder, RoyalGold.copy(alpha = 0.35f))
            )
        )
    ) {
        // Use LTR inside numeric/geometric visual puzzles so equations & matrices read naturally
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                when (spec) {
                    is VisualPuzzleSpec.ShapeCountGrid -> ShapeCountGridView(spec)
                    is VisualPuzzleSpec.NestedSquaresGrid -> NestedSquaresView(spec)
                    is VisualPuzzleSpec.DividedTriangle -> DividedTriangleView(spec)
                    is VisualPuzzleSpec.ClockHands -> ClockHandsView(spec)
                    is VisualPuzzleSpec.BalanceScale -> BalanceScaleView(spec)
                    is VisualPuzzleSpec.LogicMatrix -> LogicMatrixView(spec)
                    is VisualPuzzleSpec.NumberSequence -> NumberSequenceView(spec)
                    is VisualPuzzleSpec.NumberPyramid -> NumberPyramidView(spec)
                    is VisualPuzzleSpec.FractionPie -> FractionPieView(spec)
                    is VisualPuzzleSpec.OddOneOut -> OddOneOutView(spec)
                    is VisualPuzzleSpec.DiceRow -> DiceRowView(spec)
                    is VisualPuzzleSpec.ShadedGrid -> ShadedGridView(spec)
                    is VisualPuzzleSpec.NumberWheel -> NumberWheelView(spec)
                }

                if (!spec.caption.isNullOrBlank()) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Text(
                            text = spec.caption!!,
                            style = MaterialTheme.typography.labelSmall,
                            color = RoyalGoldLight.copy(alpha = 0.88f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ShapeCountGridView(spec: VisualPuzzleSpec.ShapeCountGrid) {
    val rows = spec.items.chunked(spec.columns)
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        rows.forEach { rowItems ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                rowItems.forEach { token ->
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(ObsidianSurface),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(30.dp)) {
                            drawPuzzleShape(
                                shape = token.shape,
                                color = puzzleColor(token.tone),
                                center = Offset(size.width / 2f, size.height / 2f),
                                radius = size.minDimension * 0.44f
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NestedSquaresView(spec: VisualPuzzleSpec.NestedSquaresGrid) {
    Canvas(
        modifier = Modifier
            .size(168.dp)
            .padding(6.dp)
    ) {
        val n = spec.gridSize.coerceAtLeast(1)
        val step = size.minDimension / n
        drawRoundRect(
            color = ObsidianSurface,
            topLeft = Offset.Zero,
            size = Size(step * n, step * n),
            cornerRadius = CornerRadius(8f, 8f)
        )
        for (i in 0..n) {
            val pos = i * step
            val isOuter = i == 0 || i == n
            val stroke = if (isOuter) 4.5f else 2.6f
            val color = if (isOuter) RoyalGoldLight else RoyalGold.copy(alpha = 0.72f)
            drawLine(color, Offset(pos, 0f), Offset(pos, step * n), strokeWidth = stroke)
            drawLine(color, Offset(0f, pos), Offset(step * n, pos), strokeWidth = stroke)
        }
    }
}

@Composable
private fun DividedTriangleView(spec: VisualPuzzleSpec.DividedTriangle) {
    Canvas(
        modifier = Modifier
            .widthIn(max = 220.dp)
            .fillMaxWidth()
            .height(152.dp)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        val top = Offset(size.width / 2f, 4f)
        val left = Offset(10f, size.height - 6f)
        val right = Offset(size.width - 10f, size.height - 6f)

        val triPath = Path().apply {
            moveTo(top.x, top.y)
            lineTo(left.x, left.y)
            lineTo(right.x, right.y)
            close()
        }
        drawPath(triPath, color = ObsidianSurface)

        val slices = spec.verticalSlices.coerceAtLeast(1)
        val levels = spec.horizontalLevels.coerceAtLeast(1)

        // Internal rays from apex to base
        for (i in 1 until slices) {
            val t = i.toFloat() / slices.toFloat()
            val bx = left.x + (right.x - left.x) * t
            val by = left.y + (right.y - left.y) * t
            drawLine(
                color = RoyalGold.copy(alpha = 0.85f),
                start = top,
                end = Offset(bx, by),
                strokeWidth = 3f
            )
        }

        // Horizontal dividing lines
        for (l in 1 until levels) {
            val t = l.toFloat() / levels.toFloat()
            val lx = top.x + (left.x - top.x) * t
            val ly = top.y + (left.y - top.y) * t
            val rx = top.x + (right.x - top.x) * t
            val ry = top.y + (right.y - top.y) * t
            drawLine(
                color = CosmicUltraBright.copy(alpha = 0.85f),
                start = Offset(lx, ly),
                end = Offset(rx, ry),
                strokeWidth = 3f
            )
        }

        drawPath(triPath, color = RoyalGoldLight, style = Stroke(width = 4.5f))
    }
}

@Composable
private fun ClockHandsView(spec: VisualPuzzleSpec.ClockHands) {
    val textMeasurer = rememberTextMeasurer()
    Canvas(modifier = Modifier.size(168.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * 0.45f

        // Dial background & bezel
        drawCircle(
            brush = Brush.radialGradient(
                listOf(ObsidianCardElevated, ObsidianDeep),
                center = center,
                radius = radius
            ),
            radius = radius,
            center = center
        )
        drawCircle(
            color = RoyalGoldLight.copy(alpha = 0.85f),
            radius = radius,
            center = center,
            style = Stroke(width = 5f)
        )

        // Tick marks & hour numerals
        for (i in 1..12) {
            val angleRad = (i * 30.0 - 90.0) * PI / 180.0
            val outer = Offset(
                center.x + (radius * 0.90f) * cos(angleRad).toFloat(),
                center.y + (radius * 0.90f) * sin(angleRad).toFloat()
            )
            val inner = Offset(
                center.x + (radius * 0.82f) * cos(angleRad).toFloat(),
                center.y + (radius * 0.82f) * sin(angleRad).toFloat()
            )
            drawLine(RoyalGold.copy(alpha = 0.65f), inner, outer, strokeWidth = 2.5f, cap = StrokeCap.Round)

            if (i % 3 == 0 || spec.showMinuteNumbers) {
                val tx = center.x + (radius * 0.68f) * cos(angleRad).toFloat()
                val ty = center.y + (radius * 0.68f) * sin(angleRad).toFloat()
                val measured = textMeasurer.measure(
                    text = "$i",
                    style = TextStyle(color = IvoryText, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                )
                drawText(
                    measured,
                    topLeft = Offset(tx - measured.size.width / 2f, ty - measured.size.height / 2f)
                )
            }
        }

        // Exact hand angles
        val minuteDeg = spec.minute * 6.0 - 90.0
        val hourDeg = ((spec.hour % 12) * 30.0 + spec.minute * 0.5) - 90.0
        val minRad = minuteDeg * PI / 180.0
        val hourRad = hourDeg * PI / 180.0

        // Hour hand
        drawLine(
            color = RoyalGoldLight,
            start = center,
            end = Offset(
                center.x + (radius * 0.48f) * cos(hourRad).toFloat(),
                center.y + (radius * 0.48f) * sin(hourRad).toFloat()
            ),
            strokeWidth = 7f,
            cap = StrokeCap.Round
        )
        // Minute hand
        drawLine(
            color = CosmicUltraBright,
            start = center,
            end = Offset(
                center.x + (radius * 0.72f) * cos(minRad).toFloat(),
                center.y + (radius * 0.72f) * sin(minRad).toFloat()
            ),
            strokeWidth = 4.5f,
            cap = StrokeCap.Round
        )
        drawCircle(color = RoyalGoldLight, radius = 6f, center = center)
    }
}

@Composable
private fun BalanceScaleView(spec: VisualPuzzleSpec.BalanceScale) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        spec.equations.forEach { eq ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = if (eq.isQuestion) RoyalGold.copy(alpha = 0.12f) else ObsidianSurface,
                border = BorderStroke(
                    1.dp,
                    if (eq.isQuestion) RoyalGoldLight.copy(alpha = 0.65f) else ObsidianBorder
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    ScaleItemGroup(eq.left, Modifier.weight(1f))
                    Text(
                        text = "=",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = RoyalGoldLight,
                        modifier = Modifier.padding(horizontal = 10.dp)
                    )
                    ScaleItemGroup(eq.right, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ScaleItemGroup(items: List<ScaleItem>, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Canvas(modifier = Modifier.size(26.dp)) {
                    drawPuzzleShape(
                        shape = item.shape,
                        color = puzzleColor(item.tone),
                        center = Offset(size.width / 2f, size.height / 2f),
                        radius = size.minDimension * 0.44f
                    )
                }
                if (item.label != null) {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = RoyalGoldLight
                    )
                }
            }
        }
    }
}

@Composable
private fun LogicMatrixView(spec: VisualPuzzleSpec.LogicMatrix) {
    val accent = puzzleColor(spec.tone)
    val rows = spec.cells.chunked(spec.columns)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        rows.forEachIndexed { r, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEachIndexed { c, value ->
                    val index = r * spec.columns + c
                    val isQuestion = index == spec.questionIndex
                    Surface(
                        modifier = Modifier.size(56.dp),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isQuestion) accent.copy(alpha = 0.22f) else ObsidianSurface,
                        border = BorderStroke(
                            if (isQuestion) 1.6.dp else 1.dp,
                            if (isQuestion) accent else ObsidianBorder
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = value,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (isQuestion) RoyalGoldLight else IvoryText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberSequenceView(spec: VisualPuzzleSpec.NumberSequence) {
    val accent = puzzleColor(spec.tone)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        spec.values.forEachIndexed { idx, value ->
            val isMissing = value.contains("؟") || value == "?"
            Surface(
                modifier = Modifier.size(46.dp),
                shape = CircleShape,
                color = if (isMissing) accent.copy(alpha = 0.24f) else ObsidianSurface,
                border = BorderStroke(
                    if (isMissing) 2.dp else 1.dp,
                    if (isMissing) accent else RoyalGold.copy(alpha = 0.45f)
                )
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = value,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (isMissing) RoyalGoldLight else IvoryText
                    )
                }
            }
            if (idx < spec.values.lastIndex) {
                Text(
                    text = "→",
                    style = MaterialTheme.typography.labelMedium,
                    color = accent.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
private fun NumberPyramidView(spec: VisualPuzzleSpec.NumberPyramid) {
    val accent = puzzleColor(spec.tone)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        spec.rows.forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { value ->
                    val isMissing = value.contains("؟") || value == "?"
                    Surface(
                        modifier = Modifier.size(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = if (isMissing) accent.copy(alpha = 0.24f) else ObsidianSurface,
                        border = BorderStroke(
                            if (isMissing) 2.dp else 1.dp,
                            if (isMissing) accent else accent.copy(alpha = 0.5f)
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = value,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (isMissing) RoyalGoldLight else IvoryText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FractionPieView(spec: VisualPuzzleSpec.FractionPie) {
    val accent = puzzleColor(spec.tone)
    Canvas(modifier = Modifier.size(144.dp)) {
        val diameter = size.minDimension * 0.9f
        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
        val total = spec.totalSlices.coerceAtLeast(1)
        val sweep = 360f / total

        for (i in 0 until total) {
            val startAngle = -90f + i * sweep
            val isFilled = i < spec.filledSlices
            drawArc(
                color = if (isFilled) accent else ObsidianSurface,
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = true,
                topLeft = topLeft,
                size = Size(diameter, diameter)
            )
            drawArc(
                color = ObsidianDeep,
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = true,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = 4f)
            )
        }
        drawCircle(
            color = RoyalGoldLight.copy(alpha = 0.8f),
            radius = diameter / 2f,
            center = Offset(size.width / 2f, size.height / 2f),
            style = Stroke(width = 3.5f)
        )
    }
}

@Composable
private fun OddOneOutView(spec: VisualPuzzleSpec.OddOneOut) {
    val rows = spec.tiles.chunked(spec.columns)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        rows.forEachIndexed { r, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEachIndexed { c, tile ->
                    val number = r * spec.columns + c + 1
                    OddTileBox(number = number, tile = tile, showNumber = spec.showNumbers)
                }
            }
        }
    }
}

@Composable
private fun OddTileBox(number: Int, tile: PatternTile, showNumber: Boolean) {
    Box(
        modifier = Modifier
            .size(64.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(ObsidianSurface),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(44.dp)) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val color = puzzleColor(tile.tone)
            rotate(degrees = tile.rotationDeg, pivot = center) {
                drawPuzzleShape(
                    shape = tile.shape,
                    color = color,
                    center = center,
                    radius = size.minDimension * 0.42f,
                    isHollow = tile.isHollow
                )
            }
            if (tile.dotCount > 0) {
                drawCenteredDots(tile.dotCount, ObsidianDeep, center, size.minDimension * 0.24f)
            }
        }
        if (showNumber) {
            Text(
                text = "$number",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = RoyalGoldLight.copy(alpha = 0.85f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(horizontal = 5.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun DiceRowView(spec: VisualPuzzleSpec.DiceRow) {
    val accent = puzzleColor(spec.tone)
    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        spec.faces.forEach { face ->
            Surface(
                modifier = Modifier.size(64.dp),
                shape = RoundedCornerShape(14.dp),
                color = IvoryText,
                border = BorderStroke(2.5.dp, accent)
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    val w = size.width
                    val h = size.height
                    val pipR = min(w, h) * 0.12f
                    val pts = when (face.coerceIn(1, 6)) {
                        1 -> listOf(Offset(w / 2f, h / 2f))
                        2 -> listOf(Offset(w * 0.22f, h * 0.22f), Offset(w * 0.78f, h * 0.78f))
                        3 -> listOf(Offset(w * 0.22f, h * 0.22f), Offset(w / 2f, h / 2f), Offset(w * 0.78f, h * 0.78f))
                        4 -> listOf(
                            Offset(w * 0.22f, h * 0.22f), Offset(w * 0.78f, h * 0.22f),
                            Offset(w * 0.22f, h * 0.78f), Offset(w * 0.78f, h * 0.78f)
                        )
                        5 -> listOf(
                            Offset(w * 0.22f, h * 0.22f), Offset(w * 0.78f, h * 0.22f),
                            Offset(w / 2f, h / 2f),
                            Offset(w * 0.22f, h * 0.78f), Offset(w * 0.78f, h * 0.78f)
                        )
                        else -> listOf(
                            Offset(w * 0.24f, h * 0.18f), Offset(w * 0.76f, h * 0.18f),
                            Offset(w * 0.24f, h * 0.50f), Offset(w * 0.76f, h * 0.50f),
                            Offset(w * 0.24f, h * 0.82f), Offset(w * 0.76f, h * 0.82f)
                        )
                    }
                    pts.forEach { pt ->
                        drawCircle(color = ObsidianDeep, radius = pipR, center = pt)
                    }
                }
            }
        }
    }
}

@Composable
private fun ShadedGridView(spec: VisualPuzzleSpec.ShadedGrid) {
    val accent = puzzleColor(spec.tone)
    val shadedSet = spec.shaded.toSet()
    val aspect = spec.cols.toFloat() / spec.rows.coerceAtLeast(1).toFloat()
    Canvas(
        modifier = Modifier
            .widthIn(max = 176.dp)
            .fillMaxWidth()
            .aspectRatio(aspect)
    ) {
        val cw = size.width / spec.cols.coerceAtLeast(1)
        val ch = size.height / spec.rows.coerceAtLeast(1)
        for (r in 0 until spec.rows) {
            for (c in 0 until spec.cols) {
                val isShaded = (c to r) in shadedSet
                drawRect(
                    color = if (isShaded) accent else ObsidianSurface,
                    topLeft = Offset(c * cw, r * ch),
                    size = Size(cw, ch)
                )
                drawRect(
                    color = ObsidianDeep,
                    topLeft = Offset(c * cw, r * ch),
                    size = Size(cw, ch),
                    style = Stroke(width = 3f)
                )
            }
        }
        drawRect(
            color = RoyalGoldLight.copy(alpha = 0.7f),
            topLeft = Offset.Zero,
            size = size,
            style = Stroke(width = 4f)
        )
    }
}

@Composable
private fun NumberWheelView(spec: VisualPuzzleSpec.NumberWheel) {
    val accent = puzzleColor(spec.tone)
    val textMeasurer = rememberTextMeasurer()
    Canvas(modifier = Modifier.size(182.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val outerR = size.minDimension * 0.46f
        val innerR = size.minDimension * 0.17f
        val n = spec.values.size.coerceAtLeast(1)
        val stepDeg = 360f / n

        // Opposite connecting lines
        for (i in 0 until n) {
            val angleRad = (i * stepDeg - 90f) * PI / 180.0
            val pOuter = Offset(
                center.x + outerR * cos(angleRad).toFloat(),
                center.y + outerR * sin(angleRad).toFloat()
            )
            drawLine(ObsidianBorder, center, pOuter, strokeWidth = 2f)
        }

        drawCircle(color = ObsidianSurface, radius = outerR, center = center, style = Stroke(width = 3f))
        drawCircle(color = accent.copy(alpha = 0.25f), radius = outerR * 0.72f, center = center, style = Stroke(width = 1.5f))

        // Value nodes around wheel
        for (i in 0 until n) {
            val angleRad = (i * stepDeg - 90f) * PI / 180.0
            val pos = Offset(
                center.x + (outerR * 0.80f) * cos(angleRad).toFloat(),
                center.y + (outerR * 0.80f) * sin(angleRad).toFloat()
            )
            val value = spec.values[i]
            val isMissing = value.contains("؟") || value == "?"
            drawCircle(
                color = if (isMissing) accent.copy(alpha = 0.3f) else ObsidianCardElevated,
                radius = 20f,
                center = pos
            )
            drawCircle(
                color = if (isMissing) RoyalGoldLight else accent.copy(alpha = 0.65f),
                radius = 20f,
                center = pos,
                style = Stroke(width = if (isMissing) 2.5f else 1.5f)
            )
            val measured = textMeasurer.measure(
                value,
                TextStyle(
                    color = if (isMissing) RoyalGoldLight else IvoryText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            )
            drawText(
                measured,
                topLeft = Offset(pos.x - measured.size.width / 2f, pos.y - measured.size.height / 2f)
            )
        }

        // Center badge
        drawCircle(color = ObsidianDeep, radius = innerR, center = center)
        drawCircle(color = RoyalGoldLight.copy(alpha = 0.75f), radius = innerR, center = center, style = Stroke(width = 2.5f))
        if (!spec.centerLabel.isNullOrBlank()) {
            val measured = textMeasurer.measure(
                spec.centerLabel,
                TextStyle(color = RoyalGoldLight, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
            )
            drawText(
                measured,
                topLeft = Offset(center.x - measured.size.width / 2f, center.y - measured.size.height / 2f)
            )
        }
    }
}

private fun DrawScope.drawPuzzleShape(
    shape: PuzzleShape,
    color: Color,
    center: Offset,
    radius: Float,
    isHollow: Boolean = false
) {
    val style = if (isHollow) Stroke(width = radius * 0.24f) else null
    when (shape) {
        PuzzleShape.CIRCLE -> {
            if (style == null) drawCircle(color, radius, center)
            else drawCircle(color, radius, center, style = style)
        }
        PuzzleShape.SQUARE -> {
            val topLeft = Offset(center.x - radius * 0.85f, center.y - radius * 0.85f)
            val s = Size(radius * 1.7f, radius * 1.7f)
            if (style == null) drawRoundRect(color, topLeft, s, CornerRadius(radius * 0.2f))
            else drawRoundRect(color, topLeft, s, CornerRadius(radius * 0.2f), style = style)
        }
        PuzzleShape.TRIANGLE -> {
            val path = Path().apply {
                moveTo(center.x, center.y - radius)
                lineTo(center.x - radius * 0.95f, center.y + radius * 0.82f)
                lineTo(center.x + radius * 0.95f, center.y + radius * 0.82f)
                close()
            }
            if (style == null) drawPath(path, color) else drawPath(path, color, style = style)
        }
        PuzzleShape.DIAMOND -> {
            val path = Path().apply {
                moveTo(center.x, center.y - radius)
                lineTo(center.x + radius * 0.82f, center.y)
                lineTo(center.x, center.y + radius)
                lineTo(center.x - radius * 0.82f, center.y)
                close()
            }
            if (style == null) drawPath(path, color) else drawPath(path, color, style = style)
        }
        PuzzleShape.HEXAGON -> {
            val path = Path().apply {
                for (i in 0 until 6) {
                    val angle = (i * 60.0 - 30.0) * PI / 180.0
                    val x = center.x + radius * cos(angle).toFloat()
                    val y = center.y + radius * sin(angle).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            if (style == null) drawPath(path, color) else drawPath(path, color, style = style)
        }
        PuzzleShape.STAR -> {
            val path = Path().apply {
                val inner = radius * 0.45f
                for (i in 0 until 10) {
                    val r = if (i % 2 == 0) radius else inner
                    val angle = (i * 36.0 - 90.0) * PI / 180.0
                    val x = center.x + r * cos(angle).toFloat()
                    val y = center.y + r * sin(angle).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            if (style == null) drawPath(path, color) else drawPath(path, color, style = style)
        }
    }
}

private fun DrawScope.drawCenteredDots(count: Int, color: Color, center: Offset, spread: Float) {
    val r = spread * 0.34f
    when (count) {
        1 -> drawCircle(color, r, center)
        2 -> {
            drawCircle(color, r, Offset(center.x - spread, center.y))
            drawCircle(color, r, Offset(center.x + spread, center.y))
        }
        3 -> {
            drawCircle(color, r, Offset(center.x, center.y - spread * 0.8f))
            drawCircle(color, r, Offset(center.x - spread * 0.8f, center.y + spread * 0.6f))
            drawCircle(color, r, Offset(center.x + spread * 0.8f, center.y + spread * 0.6f))
        }
        else -> {
            drawCircle(color, r, Offset(center.x - spread * 0.72f, center.y - spread * 0.72f))
            drawCircle(color, r, Offset(center.x + spread * 0.72f, center.y - spread * 0.72f))
            drawCircle(color, r, Offset(center.x - spread * 0.72f, center.y + spread * 0.72f))
            drawCircle(color, r, Offset(center.x + spread * 0.72f, center.y + spread * 0.72f))
        }
    }
}
