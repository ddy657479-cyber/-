package com.example.audio

import android.media.AudioManager
import android.media.ToneGenerator

class SoundEffects {
    private var generator: ToneGenerator? = null

    private fun ensureGenerator(): ToneGenerator? {
        return try {
            if (generator == null) {
                generator = ToneGenerator(AudioManager.STREAM_MUSIC, 45)
            }
            generator
        } catch (_: Throwable) {
            null
        }
    }

    fun playCorrect() {
        runCatching { ensureGenerator()?.startTone(ToneGenerator.TONE_PROP_ACK, 160) }
    }

    fun playWrong() {
        runCatching { ensureGenerator()?.startTone(ToneGenerator.TONE_PROP_NACK, 240) }
    }

    fun playClick() {
        runCatching { ensureGenerator()?.startTone(ToneGenerator.TONE_PROP_BEEP, 50) }
    }

    fun playVictory() {
        runCatching { ensureGenerator()?.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 320) }
    }

    fun release() {
        runCatching { generator?.release() }
        generator = null
    }
}
