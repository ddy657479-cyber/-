package com.example

import com.example.data.Difficulty
import com.example.data.QuestionBank
import com.example.data.RiddleBank
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun questionBankHas600ValidUniqueQuestionsAcrossSixTiers() {
        val all = QuestionBank.allQuestions
        Difficulty.entries.forEach { diff ->
            assertEquals("Count for ${diff.key}", 100, QuestionBank.getQuestionCount(diff))
            assertEquals("Stage count for ${diff.key}", 10, diff.stageCount)
        }
        assertEquals(600, all.size)

        // Unique IDs
        assertEquals(all.size, all.map { it.id }.toSet().size)

        // Every question has 4 distinct non-blank options, valid correctIndex, and fact
        all.forEach { q ->
            assertTrue("Blank question ${q.id}", q.text.isNotBlank())
            assertEquals("Option count for ${q.id}", 4, q.options.size)
            assertEquals("Distinct options for ${q.id}", 4, q.options.map { it.trim() }.toSet().size)
            assertTrue("Valid answer index for ${q.id}", q.correctIndex in 0..3)
            assertTrue("Blank fact for ${q.id}", q.fact.isNotBlank())
            assertTrue("Valid stage for ${q.id}", q.stageNumber in 1..10)
        }

        // Every stage 1..10 has exactly 10 questions per difficulty
        Difficulty.entries.forEach { diff ->
            for (stage in 1..10) {
                assertEquals(
                    "Count for ${diff.key} stage $stage",
                    10,
                    QuestionBank.getQuestionsForStage(diff, stage).size
                )
            }
        }

        // Quick mix returns 12 questions spanning all 6 tiers
        val mixed = QuestionBank.getQuickMixQuestions(12)
        assertEquals(12, mixed.size)

        // Restricted quick mix returns only questions from unlocked tiers
        val easyOnlyMix = QuestionBank.getQuickMixQuestions(12, listOf(Difficulty.EASY))
        assertEquals(12, easyOnlyMix.size)
        assertTrue(easyOnlyMix.all { it.difficulty == Difficulty.EASY })
    }

    @Test
    fun riddleBankHas600ValidUniqueRiddlesAcrossSixTiers() {
        val all = RiddleBank.allRiddles
        Difficulty.entries.forEach { diff ->
            assertEquals("Riddle count for ${diff.key}", 100, RiddleBank.getRiddleCount(diff))
        }
        assertEquals(600, all.size)
        assertEquals(10, RiddleBank.STAGES_PER_TIER)

        // Unique IDs
        assertEquals(all.size, all.map { it.id }.toSet().size)

        // Every riddle is valid, has 4 distinct options, valid correctIndex, fact, and stage 1..10
        all.forEach { r ->
            assertTrue("Blank riddle ${r.id}", r.text.isNotBlank())
            assertEquals("Option count for ${r.id}", 4, r.options.size)
            assertEquals("Distinct options for ${r.id}", 4, r.options.map { it.trim() }.toSet().size)
            assertTrue("Valid answer index for ${r.id}", r.correctIndex in 0..3)
            assertTrue("Blank fact for ${r.id}", r.fact.isNotBlank())
            assertTrue("Valid stage for ${r.id}", r.stageNumber in 1..10)
        }

        // Every tier has 10 stages x 10 riddles and plenty of visual puzzles
        Difficulty.entries.forEach { diff ->
            val tierRiddles = RiddleBank.getRiddlesForDifficulty(diff)
            assertTrue("Visual riddles in ${diff.key}", tierRiddles.count { it.visualPuzzle != null } >= 80)
            for (stage in 1..10) {
                assertEquals(
                    "Riddle stage count ${diff.key} #$stage",
                    10,
                    RiddleBank.getRiddlesForStage(diff, stage).size
                )
            }
        }

        // Math formula checks for visual puzzles
        assertEquals(5, RiddleBank.countNestedSquares(2))
        assertEquals(14, RiddleBank.countNestedSquares(3))
        assertEquals(30, RiddleBank.countNestedSquares(4))
        assertEquals(55, RiddleBank.countNestedSquares(5))
        assertEquals(3, RiddleBank.countDividedTriangles(2, 1))
        assertEquals(6, RiddleBank.countDividedTriangles(3, 1))
        assertEquals(12, RiddleBank.countDividedTriangles(3, 2))
        assertEquals(20, RiddleBank.countDividedTriangles(4, 2))
        assertEquals(30, RiddleBank.countDividedTriangles(4, 3))
        assertEquals(45, RiddleBank.countDividedTriangles(5, 3))
    }

    @Test
    fun difficultySequentialLinksAreCorrect() {
        assertNull(Difficulty.EASY.previous())
        assertEquals(Difficulty.EASY, Difficulty.MEDIUM.previous())
        assertEquals(Difficulty.MEDIUM, Difficulty.HARD.previous())
        assertEquals(Difficulty.HARD, Difficulty.VERY_HARD.previous())
        assertEquals(Difficulty.VERY_HARD, Difficulty.MASTER.previous())
        assertEquals(Difficulty.MASTER, Difficulty.ULTRA.previous())

        assertEquals(Difficulty.MEDIUM, Difficulty.EASY.next())
        assertEquals(Difficulty.ULTRA, Difficulty.MASTER.next())
        assertNull(Difficulty.ULTRA.next())
    }
}
