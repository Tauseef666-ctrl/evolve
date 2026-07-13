package com.evolve.todo

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class ConfettiView @JvmOverloads constructor(
    context: android.content.Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val confettiPieces = mutableListOf<ConfettiPiece>()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private val confettiColors = intArrayOf(
        Color.parseColor("#FF6B6B"),
        Color.parseColor("#4ECDC4"),
        Color.parseColor("#45B7D1"),
        Color.parseColor("#96CEB4"),
        Color.parseColor("#FFEAA7"),
        Color.parseColor("#DDA0DD")
    )

    data class ConfettiPiece(
        var x: Float,
        var y: Float,
        var size: Float,
        var color: Int,
        var rotation: Float,
        var rotationSpeed: Float,
        var speedX: Float,
        var speedY: Float,
        var alpha: Int = 255
    )

    fun startConfetti() {
        confettiPieces.clear()
        val cx = width / 2f
        val cy = height / 2f

        repeat(80) {
            val angle = Random.nextFloat() * 2 * Math.PI.toFloat()
            val speed = Random.nextFloat() * 8f + 4f
            confettiPieces.add(
                ConfettiPiece(
                    x = cx,
                    y = cy,
                    size = Random.nextFloat() * 12f + 6f,
                    color = confettiColors[Random.nextInt(confettiColors.size)],
                    rotation = Random.nextFloat() * 360f,
                    rotationSpeed = Random.nextFloat() * 10f - 5f,
                    speedX = cos(angle.toDouble()).toFloat() * speed,
                    speedY = sin(angle.toDouble()).toFloat() * speed - 6f
                )
            )
        }
        invalidate()
    }

    fun stopConfetti() {
        confettiPieces.clear()
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val iterator = confettiPieces.iterator()
        while (iterator.hasNext()) {
            val piece = iterator.next()
            piece.x += piece.speedX
            piece.y += piece.speedY
            piece.speedY += 0.3f
            piece.rotation += piece.rotationSpeed
            piece.alpha -= 2

            if (piece.alpha <= 0) {
                iterator.remove()
                continue
            }

            paint.color = piece.color
            paint.alpha = piece.alpha
            canvas.save()
            canvas.rotate(piece.rotation, piece.x, piece.y)
            canvas.drawRect(
                piece.x - piece.size / 2,
                piece.y - piece.size / 2,
                piece.x + piece.size / 2,
                piece.y + piece.size / 2,
                paint
            )
            canvas.restore()
        }

        if (confettiPieces.isNotEmpty()) {
            postInvalidateOnAnimation()
        }
    }
}
