
package com.lio.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.View
import android.widget.LinearLayout
import android.widget.Button
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    private lateinit var face: LioFace
    private var vertical = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 30, 20, 30)
            setBackgroundColor(Color.rgb(12, 15, 25))
        }

        val title = TextView(this).apply {
            text = "LIO"
            textSize = 30f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        face = LioFace(this)

        layout.addView(title)
        layout.addView(face,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        val expressions = listOf(
            ":3", ":)", ":(", ":O"
        )

        val buttons = LinearLayout(this).apply {
            gravity = Gravity.CENTER
        }

        expressions.forEachIndexed { index, expression ->
            val button = Button(this).apply {
                text = expression
                setOnClickListener {
                    face.expression = index
                    face.invalidate()
                }
            }
            buttons.addView(button)
        }

        val rotate = Button(this).apply {
            text = "Cambiar orientación"
            setOnClickListener {
                vertical = !vertical
                face.vertical = vertical
                face.invalidate()
            }
        }

        layout.addView(buttons)
        layout.addView(rotate)

        setContentView(layout)
    }
}

class LioFace(context: android.content.Context) : View(context) {

    private val paint = Paint().apply {
        isAntiAlias = false
    }

    var expression = 0
    var vertical = false

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawColor(Color.rgb(12, 15, 25))

        val cx = width / 2f
        val cy = height / 2f

        val scale = minOf(width, height) / 12f

        paint.color = Color.rgb(45, 55, 75)
        canvas.drawRoundRect(
            cx - scale * 4,
            cy - scale * 3,
            cx + scale * 4,
            cy + scale * 3,
            scale / 2,
            scale / 2,
            paint
        )

        paint.color = Color.rgb(65, 225, 255)

        val eyeSize = scale * 0.8f
        val eyeY = cy - scale

        if (!vertical) {
            canvas.drawRect(
                cx - scale * 2.4f,
                eyeY,
                cx - scale * 2.4f + eyeSize,
                eyeY + eyeSize,
                paint
            )

            canvas.drawRect(
                cx + scale * 1.6f,
                eyeY,
                cx + scale * 1.6f + eyeSize,
                eyeY + eyeSize,
                paint
            )
        } else {
            canvas.drawRect(
                cx - eyeSize / 2,
                cy - scale * 2,
                cx + eyeSize / 2,
                cy - scale,
                paint
            )

            canvas.drawRect(
                cx - eyeSize / 2,
                cy + scale,
                cx + eyeSize / 2,
                cy + scale * 2,
                paint
            )
        }

        paint.color = Color.rgb(65, 225, 255)
        paint.strokeWidth = scale / 3
        paint.style = Paint.Style.STROKE

        val mouth = when (expression) {
            0 -> "3"
            1 -> "smile"
            2 -> "sad"
            else -> "surprise"
        }

        when (mouth) {
            "3" -> {
                canvas.drawArc(
                    cx - scale,
                    cy + scale * 0.5f,
                    cx + scale,
                    cy + scale * 2,
                    0f, 180f, false, paint
                )
            }
            "smile" -> {
                canvas.drawArc(
                    cx - scale,
                    cy,
                    cx + scale,
                    cy + scale * 1.5f,
                    10f, 160f, false, paint
                )
            }
            "sad" -> {
                canvas.drawArc(
                    cx - scale,
                    cy + scale,
                    cx + scale,
                    cy + scale * 2.5f,
                    190f, 160f, false, paint
                )
            }
            else -> {
                canvas.drawOval(
                    cx - scale / 2,
                    cy + scale / 2,
                    cx + scale / 2,
                    cy + scale * 1.7f,
                    paint
                )
            }
        }

        paint.style = Paint.Style.FILL
    }
}
