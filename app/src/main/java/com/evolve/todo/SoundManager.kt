package com.evolve.todo

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

class SoundManager(context: Context) {

    private val soundPool: SoundPool
    private var keypressId = 0
    private var successId = 0
    private var levelUpId = 0
    private var initialized = false

    init {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(audioAttributes)
            .build()

        soundPool.setOnLoadCompleteListener { _, _, status ->
            if (status == 0) initialized = true
        }
    }

    fun playKeypress() {
        if (initialized && keypressId != 0) {
            soundPool.play(keypressId, 0.5f, 0.5f, 1, 0, 1f)
        }
    }

    fun playSuccess() {
        if (initialized && successId != 0) {
            soundPool.play(successId, 0.7f, 0.7f, 1, 0, 1f)
        }
    }

    fun playLevelUp() {
        if (initialized && levelUpId != 0) {
            soundPool.play(levelUpId, 0.8f, 0.8f, 1, 0, 1f)
        }
    }

    fun release() {
        soundPool.release()
    }
}
