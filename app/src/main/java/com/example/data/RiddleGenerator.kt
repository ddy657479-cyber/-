package com.example.data

import kotlin.math.abs

/**
 * Generates mathematically verified, deterministic visual & logic riddles so every tier
 * contains exactly 100 distinct riddles (18 hand-crafted + 82 generated = 100 per tier, 600 total).
 */
internal object RiddleGenerator {
    private val tonesByDiff = mapOf(
        Difficulty.EASY to PuzzleTone.EMERALD,
        Difficulty.MEDIUM to PuzzleTone.SAPPHIRE,
        Difficulty.HARD to PuzzleTone.RUBY,
        Difficulty.VERY_HARD to PuzzleTone.AMETHYST,
        Difficulty.MASTER to PuzzleTone.GOLD,
        Difficulty.ULTRA to PuzzleTone.CYAN
    )

    private val altTones = listOf(
        PuzzleTone.GOLD,
        PuzzleTone.EMERALD,
        PuzzleTone.SAPPHIRE,
        PuzzleTone.RUBY,
        PuzzleTone.AMETHYST,
        PuzzleTone.CYAN
    )

    private val shapes = listOf(
        PuzzleShape.TRIANGLE,
        PuzzleShape.CIRCLE,
        PuzzleShape.SQUARE,
        PuzzleShape.DIAMOND,
        PuzzleShape.STAR,
        PuzzleShape.HEXAGON
    )

    private val shapeNamesAr = mapOf(
        PuzzleShape.TRIANGLE to "المثلثات",
        PuzzleShape.CIRCLE to "الدوائر",
        PuzzleShape.SQUARE to "المربعات",
        PuzzleShape.DIAMOND to "المعيّنات",
        PuzzleShape.STAR to "النجوم",
        PuzzleShape.HEXAGON to "السداسيات"
    )

    private val toneNamesAr = mapOf(
        PuzzleTone.GOLD to "الذهبية",
        PuzzleTone.EMERALD to "الخضراء",
        PuzzleTone.SAPPHIRE to "الزرقاء",
        PuzzleTone.RUBY to "الحمراء",
        PuzzleTone.AMETHYST to "البنفسجية",
        PuzzleTone.CYAN to "السماوية"
    )

    fun generateForTier(diff: Difficulty, count: Int): List<QuizQuestion> {
        val tierOffset = diff.ordinal
        val accent = tonesByDiff[diff] ?: PuzzleTone.GOLD
        return (0 until count).map { idx ->
            val id = "rg_${diff.key}_${idx + 1}"
            val stage = 1 // Re-assigned cleanly to 1..10 by RiddleBank
            when (idx % 9) {
                0 -> buildSequenceRiddle(id, diff, stage, idx, tierOffset, accent)
                1 -> buildMatrixRiddle(id, diff, stage, idx, tierOffset, accent)
                2 -> buildPyramidRiddle(id, diff, stage, idx, tierOffset, accent)
                3 -> buildClockAngleRiddle(id, diff, stage, idx, tierOffset)
                4 -> buildBalanceScaleRiddle(id, diff, stage, idx, tierOffset, accent)
                5 -> buildShapeCountRiddle(id, diff, stage, idx, tierOffset)
                6 -> buildDiceRiddle(id, diff, stage, idx, tierOffset, accent)
                7 -> buildNumberWheelRiddle(id, diff, stage, idx, tierOffset, accent)
                else -> buildFractionOrGridRiddle(id, diff, stage, idx, tierOffset, accent)
            }
        }
    }

    private fun intOptions(correct: Int, step: Int = 1): Pair<List<String>, Int> {
        val safeStep = step.coerceAtLeast(1)
        val candidates = listOf(
            correct - safeStep * 2,
            correct - safeStep,
            correct,
            correct + safeStep,
            correct + safeStep * 2,
            correct + safeStep * 3
        ).filter { it >= 0 }.distinct()
        val picked = candidates.take(4).toMutableList()
        if (correct !in picked) picked[0] = correct
        var extra = correct + safeStep * 4
        while (picked.size < 4) {
            if (extra !in picked) picked.add(extra)
            extra += safeStep
        }
        val sorted = picked.sorted()
        return sorted.map { "$it" } to sorted.indexOf(correct)
    }

    private fun buildSequenceRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val start = 2 + idx + tier * 3
        val step = 2 + (idx % 5) + tier * 2
        val seq = List(5) { k -> start + k * step }
        val answer = seq[3]
        val (opts, ci) = intOptions(answer, step.coerceAtMost(4))
        val text = "ما الرقم المفقود في التسلسل التالي؟"
        val display = seq.mapIndexed { i, v -> if (i == 3) "؟" else "$v" }
        val fact = "يزداد كل حدّ بمقدار $step عن السابق، لذا الرقم المفقود هو ${seq[2]} + $step = $answer."
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = text, options = opts, correctIndex = ci, fact = fact,
            visualPuzzle = VisualPuzzleSpec.NumberSequence(display, accent),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildMatrixRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val a1 = 2 + (idx % 5) + tier
        val b1 = 3 + ((idx + 1) % 4)
        val a2 = a1 + 1
        val b2 = b1 + 2
        val a3 = a1 + 2
        val b3 = b1 + 1
        val useMultiply = tier >= 2
        fun calc(a: Int, b: Int) = if (useMultiply) a * b + tier else a + b * 2
        val ans = calc(a3, b3)
        val (opts, ci) = intOptions(ans, if (useMultiply) 3 else 2)
        val caption = if (useMultiply) "اكتشف علاقة الضرب في كل صف" else "اكتشف العلاقة الحسابية بين أرقام الصف"
        val fact = if (useMultiply) {
            "في كل صف: العمود الثالث = (الأول × الثاني) + $tier، إذن ($a3 × $b3) + $tier = $ans."
        } else {
            "في كل صف: العمود الثالث = الأول + (2 × الثاني)، إذن $a3 + (2 × $b3) = $ans."
        }
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "ما القيمة الصحيحة مكان علامة الاستفهام (؟) في المصفوفة؟",
            options = opts, correctIndex = ci, fact = fact,
            visualPuzzle = VisualPuzzleSpec.LogicMatrix(
                columns = 3,
                cells = listOf(
                    "$a1", "$b1", "${calc(a1, b1)}",
                    "$a2", "$b2", "${calc(a2, b2)}",
                    "$a3", "$b3", "؟"
                ),
                questionIndex = 8,
                tone = accent,
                caption = caption
            ),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildPyramidRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val x = 2 + (idx % 6) + tier
        val y = 3 + ((idx + 2) % 5) + tier
        val z = 1 + ((idx + 4) % 6) + tier
        val left = x + y
        val right = y + z
        val top = left + right
        val askTop = idx % 2 == 0
        val ans = if (askTop) top else left
        val (opts, ci) = intOptions(ans, 2)
        val rows = listOf(
            listOf(if (askTop) "؟" else "$top"),
            listOf(if (askTop) "$left" else "؟", "$right"),
            listOf("$x", "$y", "$z")
        )
        val fact = if (askTop) {
            "كل خانة = مجموع الخانتين تحتها: $left + $right = $top."
        } else {
            "القمة $top - $right = $left (ويساوي كذلك $x + $y = $left)."
        }
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "في الهرم العددي كل خانة تساوي مجموع الخانتين تحتها. ما قيمة (؟)؟",
            options = opts, correctIndex = ci, fact = fact,
            visualPuzzle = VisualPuzzleSpec.NumberPyramid(rows, accent),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildClockAngleRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int
    ): QuizQuestion {
        val hour = ((idx + tier) % 12) + 1
        val minuteOptions = when (tier) {
            0 -> listOf(0, 30)
            1 -> listOf(0, 15, 30, 45)
            2 -> listOf(10, 20, 40, 50)
            else -> listOf(5, 10, 20, 25, 35, 40, 50, 55)
        }
        val minute = minuteOptions[(idx + tier) % minuteOptions.size]
        val rawDiff = abs((hour % 12) * 30.0 + minute * 0.5 - minute * 6.0)
        val angle = minOf(rawDiff, 360.0 - rawDiff)
        val fmt = { v: Double -> if (v % 1.0 == 0.0) "${v.toInt()}°" else "${v}°" }
        val correct = fmt(angle)
        val distractors = listOf(angle - 15.0, angle + 15.0, angle + 30.0, angle - 30.0, angle + 10.0)
            .filter { it in 0.0..180.0 && fmt(it) != correct }
            .map(fmt)
            .distinct()
            .take(3)
            .toMutableList()
        var bump = 5.0
        while (distractors.size < 3) {
            val cand = fmt((angle + bump).coerceAtMost(180.0))
            if (cand != correct && cand !in distractors) distractors.add(cand)
            bump += 5.0
        }
        val allOpts = (distractors + correct).sorted()
        val timeText = "$hour:${minute.toString().padStart(2, '0')}"
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "ما الزاوية الصغرى بين عقربي الساعة عند $timeText؟",
            options = allOpts,
            correctIndex = allOpts.indexOf(correct),
            fact = "موقع عقرب الدقائق ${minute * 6}° وموقع عقرب الساعات ${(hour % 12) * 30.0 + minute * 0.5}°، والزاوية الصغرى بينهما $correct.",
            visualPuzzle = VisualPuzzleSpec.ClockHands(hour = hour, minute = minute),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildBalanceScaleRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val s1 = shapes[(idx + tier) % shapes.size]
        val s2 = shapes[(idx + tier + 1) % shapes.size]
        val t1 = accent
        val t2 = altTones[(idx + 2) % altTones.size]
        val ratio = 2 + (idx % 2) + (if (tier >= 3) 1 else 0)
        val leftCount = 2 + (idx % 2)
        val ans = leftCount * ratio
        val (opts, ci) = intOptions(ans, 1)
        val eqs = listOf(
            ScaleEquation(
                left = listOf(ScaleItem(s1, t1)),
                right = List(ratio) { ScaleItem(s2, t2) }
            ),
            ScaleEquation(
                left = List(leftCount) { ScaleItem(s1, t1) },
                right = listOf(ScaleItem(s2, t2, label = "؟")),
                isQuestion = true
            )
        )
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "وفق الميزان الأول: كم عنصراً من الشكل الأيمن يعادل $leftCount من الشكل الأيسر؟",
            options = opts, correctIndex = ci,
            fact = "بما أن شكلاً واحداً يعادل $ratio، فإن $leftCount أشكال تعادل $leftCount × $ratio = $ans.",
            visualPuzzle = VisualPuzzleSpec.BalanceScale(eqs),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildShapeCountRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int
    ): QuizQuestion {
        val targetShape = shapes[(idx + tier) % shapes.size]
        val targetTone = altTones[(idx + tier) % altTones.size]
        val otherShape = shapes[(idx + tier + 2) % shapes.size]
        val otherTone = altTones[(idx + tier + 3) % altTones.size]
        val total = 12
        val targetCount = 3 + ((idx + tier) % 5) // 3..7
        val items = (0 until total).map { pos ->
            val isTarget = ((pos * 5 + idx) % total) < targetCount
            if (isTarget) {
                ShapeToken(targetShape, targetTone)
            } else {
                ShapeToken(
                    if (pos % 2 == 0) targetShape else otherShape,
                    if (pos % 2 == 0) otherTone else targetTone
                )
            }
        }
        val exactCount = items.count { it.shape == targetShape && it.tone == targetTone }
        val (opts, ci) = intOptions(exactCount, 1)
        val label = "عدّ ${shapeNamesAr[targetShape]} ${toneNamesAr[targetTone]} فقط"
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "كم عدد ${shapeNamesAr[targetShape]} ${toneNamesAr[targetTone]} في الشبكة؟",
            options = opts, correctIndex = ci,
            fact = "بعدّ الأشكال التي تجمع بين نوع الشكل ولونه المطلوب بدقة نجد $exactCount.",
            visualPuzzle = VisualPuzzleSpec.ShapeCountGrid(items, columns = 4, caption = label),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildDiceRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val numDice = if (tier <= 1) 2 else 3
        val faces = List(numDice) { d -> ((idx + d * 2 + tier) % 6) + 1 }
        val askHidden = tier >= 2
        val ans = if (askHidden) faces.sumOf { 7 - it } else faces.sum()
        val (opts, ci) = intOptions(ans, 1)
        val text = if (askHidden) {
            "ما مجموع الأوجه السفلية المخفية لحجارة النرد (الوجهان المتقابلان مجموعهما 7)؟"
        } else {
            "كم مجموع النقاط الظاهرة على حجارة النرد؟"
        }
        val fact = if (askHidden) {
            "الظاهر: ${faces.joinToString(" + ")} = ${faces.sum()}، والمخفي بالأسفل = ${7 * numDice} - ${faces.sum()} = $ans."
        } else {
            "مجموع النقاط الظاهرة: ${faces.joinToString(" + ")} = $ans."
        }
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = text, options = opts, correctIndex = ci, fact = fact,
            visualPuzzle = VisualPuzzleSpec.DiceRow(faces, accent, if (askHidden) "احسب الأوجه السفلية المخفية" else null),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildNumberWheelRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val targetSum = 14 + idx + tier * 4
        val left = listOf(
            2 + (idx % 5),
            4 + ((idx + 1) % 4),
            3 + ((idx + 2) % 5),
            5 + ((idx + 3) % 4)
        )
        val right = left.map { targetSum - it }
        val ans = right[3]
        val (opts, ci) = intOptions(ans, 1)
        val values = left.map { "$it" } + right.mapIndexed { i, v -> if (i == 3) "؟" else "$v" }
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "في عجلة الأعداد: مجموع كل رقمين متقابلين يساوي $targetSum. ما قيمة (؟)؟",
            options = opts, correctIndex = ci,
            fact = "مقابل الرقم ${left[3]} هو $targetSum - ${left[3]} = $ans.",
            visualPuzzle = VisualPuzzleSpec.NumberWheel(values, centerLabel = "$targetSum", tone = accent),
            riddleKind = RiddleKind.VISUAL
        )
    }

    private fun buildFractionOrGridRiddle(
        id: String, diff: Difficulty, stage: Int, idx: Int, tier: Int, accent: PuzzleTone
    ): QuizQuestion {
        val cols = 4
        val rows = 4
        val targetCount = 4 + ((idx + tier * 2) % 9) // 4..12
        val shaded = (0 until (cols * rows))
            .filter { pos -> ((pos * 7 + idx * 3 + tier) % 16) < targetCount }
            .map { pos -> (pos % cols) to (pos / cols) }
        val exact = shaded.size
        val (opts, ci) = intOptions(exact, 1)
        return QuizQuestion(
            id = id, difficulty = diff, stageNumber = stage, category = QuizCategory.ARTS,
            text = "كم عدد المربعات الملوّنة داخل الشبكة 4×4 التالية؟",
            options = opts, correctIndex = ci,
            fact = "بعدّ المربعات الملوّنة صفّاً بصف نجد $exact مربعاً.",
            visualPuzzle = VisualPuzzleSpec.ShadedGrid(cols, rows, shaded, accent),
            riddleKind = RiddleKind.VISUAL
        )
    }
}
