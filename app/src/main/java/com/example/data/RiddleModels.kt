package com.example.data

enum class RiddleKind(val labelAr: String) {
    VISUAL("لغز مصوّر"),
    LOGIC("لغز منطقي"),
    MATH("لغز حسابي"),
    WORDPLAY("لغز لغوي")
}

enum class PuzzleTone {
    GOLD,
    EMERALD,
    SAPPHIRE,
    RUBY,
    AMETHYST,
    CYAN,
    IVORY,
    MUTED
}

enum class PuzzleShape {
    CIRCLE,
    SQUARE,
    TRIANGLE,
    DIAMOND,
    STAR,
    HEXAGON
}

data class ShapeToken(
    val shape: PuzzleShape,
    val tone: PuzzleTone,
    val countLabel: String? = null
)

data class ScaleItem(
    val shape: PuzzleShape,
    val tone: PuzzleTone,
    val label: String? = null
)

data class ScaleEquation(
    val left: List<ScaleItem>,
    val right: List<ScaleItem>,
    val isQuestion: Boolean = false
)

data class PatternTile(
    val shape: PuzzleShape,
    val tone: PuzzleTone,
    val rotationDeg: Float = 0f,
    val dotCount: Int = 0,
    val isHollow: Boolean = false
)

sealed interface VisualPuzzleSpec {
    val caption: String?

    /** Count specific shapes arranged cleanly in a framed grid. */
    data class ShapeCountGrid(
        val items: List<ShapeToken>,
        val columns: Int,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Classic N×N square grid asking total squares (e.g. 2x2=5, 3x3=14, 4x4=30). */
    data class NestedSquaresGrid(
        val gridSize: Int,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Subdivided triangle counting (rows=2 -> 5 triangles, rows=3 -> 13? Wait: we compute exact upward+downward via rows formula in caption/test!). */
    data class DividedTriangle(
        val verticalSlices: Int,
        val horizontalLevels: Int = 1,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Analog clock showing exact hour and minute hands for angle or mirror-time puzzles. */
    data class ClockHands(
        val hour: Int,
        val minute: Int,
        val showMinuteNumbers: Boolean = false,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Golden balance scale(s) showing weight relationships between colored shapes. */
    data class BalanceScale(
        val equations: List<ScaleEquation>,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** 2×2 or 3×3 logic matrix with glowing cells and one missing '?' cell. */
    data class LogicMatrix(
        val columns: Int,
        val cells: List<String>,
        val questionIndex: Int,
        val tone: PuzzleTone = PuzzleTone.GOLD,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Connected orb sequence with '?' missing node. */
    data class NumberSequence(
        val values: List<String>,
        val tone: PuzzleTone = PuzzleTone.GOLD,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Glowing number pyramid where each upper cell depends on the two below it. */
    data class NumberPyramid(
        val rows: List<List<String>>,
        val tone: PuzzleTone = PuzzleTone.GOLD,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Segmented fraction pie chart showing filled slices over total slices. */
    data class FractionPie(
        val totalSlices: Int,
        val filledSlices: Int,
        val tone: PuzzleTone = PuzzleTone.EMERALD,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** 2×2 or 3×3 geometric tiles where one differs subtly in shape, color, rotation, or dots. */
    data class OddOneOut(
        val columns: Int,
        val tiles: List<PatternTile>,
        val showNumbers: Boolean = true,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** One or more isometric/rounded dice showing exact pip counts. */
    data class DiceRow(
        val faces: List<Int>,
        val tone: PuzzleTone = PuzzleTone.GOLD,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Shaded cells on a crisp grid for area/perimeter/count puzzles. */
    data class ShadedGrid(
        val cols: Int,
        val rows: Int,
        val shaded: List<Pair<Int, Int>>,
        val tone: PuzzleTone = PuzzleTone.SAPPHIRE,
        override val caption: String? = null
    ) : VisualPuzzleSpec

    /** Number wheel where opposite sectors relate mathematically. */
    data class NumberWheel(
        val values: List<String>,
        val centerLabel: String? = null,
        val tone: PuzzleTone = PuzzleTone.CYAN,
        override val caption: String? = null
    ) : VisualPuzzleSpec
}
