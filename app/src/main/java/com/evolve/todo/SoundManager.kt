package com.evolve.todo

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlin.math.sin

class SoundManager(context: Context) {

    private var audioTrackSuccess: AudioTrack? = null
    private var audioTrackLevelUp: AudioTrack? = null
    private var audioTrackKeypress: AudioTrack? = null

    init {
        try {
            audioTrackSuccess = generateTone(880.0, 150, 0.4f)
            audioTrackLevelUp = generateTone(1320.0, 300, 0.5f)
            audioTrackKeypress = generateTone(660.0, 80, 0.25f)
        } catch (_: Exception) {
        }
    }

    private fun generateTone(freq: Double, durationMs: Int, volume: Float): AudioTrack {
        val sampleRate = 22050
        val numSamples = sampleRate * durationMs / 1000
        val samples = ShortArray(numSamples)
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val fade = if (i < numSamples / 10) i.toFloat() / (numSamples / 10)
            else if (i > numSamples * 9 / 10) (numSamples - i).toFloat() / (numSamples / 10)
            else 1f
            samples[i] = (sin(2.0 * Math.PI * freq * t) * Short.MAX_VALUE * volume * fade).toInt().toShort()
        }
        val bufferSize = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .build()
            )
            .setBufferSizeInBytes(maxOf(bufferSize, samples.size * 2))
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
        track.write(samples, 0, samples.size)
        return track
    }

    fun playKeypress() {
        try { audioTrackKeypress?.let { it.stop(); it.reloadStaticData(); it.play() } } catch (_: Exception) {}
    }

    fun playSuccess() {
        try { audioTrackSuccess?.let { it.stop(); it.reloadStaticData(); it.play() } } catch (_: Exception) {}
    }

    fun playLevelUp() {
        try { audioTrackLevelUp?.let { it.stop(); it.reloadStaticData(); it.play() } } catch (_: Exception) {}
    }

    fun release() {
        try {
            audioTrackSuccess?.release()
            audioTrackLevelUp?.release()
            audioTrackKeypress?.release()
        } catch (_: Exception) {}
    }
}
