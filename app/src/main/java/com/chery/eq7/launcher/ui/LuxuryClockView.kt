package com.chery.eq7.launcher.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.view.View
import com.chery.eq7.launcher.model.AppTheme
import com.chery.eq7.launcher.model.DriveMode
import com.chery.eq7.launcher.model.DriveModeTheme
import com.chery.eq7.launcher.model.Palette
import java.util.Calendar
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

object LuxuryWatchRenderer {

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val tickPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val handPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val arcRect = RectF()
    private val handPath = Path()

    fun draw(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        palette: Palette,
        theme: AppTheme,
        timeMs: Long,
        batteryPercent: Float?,
        isCharging: Boolean,
        showDateWindow: Boolean,
        showBrand: Boolean,
        showTrail: Boolean,
        showBatteryArc: Boolean = true
    ) {
        if (radius <= 8f) return
        val isNight = theme == AppTheme.NIGHT

        val dialBg = if (isNight) Color.rgb(10, 14, 22) else Color.rgb(241, 245, 249)
        val dialRim = if (isNight) Color.rgb(38, 49, 66) else Color.rgb(185, 198, 214)
        val majorTickColor = if (isNight) Color.rgb(226, 234, 244) else Color.rgb(30, 41, 59)
        val minorTickColor = if (isNight) Color.rgb(92, 108, 128) else Color.rgb(138, 154, 174)
        val accent = palette.modeAccent

        // 1. Outer bezel & dial face
        bgPaint.style = Paint.Style.FILL
        bgPaint.color = dialBg
        canvas.drawCircle(cx, cy, radius, bgPaint)

        ringPaint.style = Paint.Style.STROKE
        ringPaint.strokeWidth = (radius * 0.045f).coerceAtLeast(2f)
        ringPaint.color = dialRim
        canvas.drawCircle(cx, cy, radius * 0.96f, ringPaint)

        // Subtle inner accent ring
        ringPaint.strokeWidth = (radius * 0.014f).coerceAtLeast(1f)
        ringPaint.color = Color.argb(110, Color.red(accent), Color.green(accent), Color.blue(accent))
        canvas.drawCircle(cx, cy, radius * 0.87f, ringPaint)

        // 2. Optional battery charge arc around outer perimeter
        if (showBatteryArc && batteryPercent != null) {
            val pct = batteryPercent.coerceIn(0f, 100f) / 100f
            val arcR = radius * 0.92f
            arcRect.set(cx - arcR, cy - arcR, cx + arcR, cy + arcR)
            ringPaint.style = Paint.Style.STROKE
            ringPaint.strokeCap = Paint.Cap.ROUND
            ringPaint.strokeWidth = (radius * 0.028f).coerceAtLeast(2f)
            ringPaint.color = Color.argb(45, Color.red(accent), Color.green(accent), Color.blue(accent))
            canvas.drawArc(arcRect, -90f, 360f, false, ringPaint)

            ringPaint.color = if (isCharging) palette.regenGreen else accent
            canvas.drawArc(arcRect, -90f, 360f * pct, false, ringPaint)
        }

        // 3. 60 minute ticks + 12 hour markers
        val outerR = radius * 0.84f
        for (i in 0 until 60) {
            val angleRad = Math.toRadians((i * 6.0) - 90.0)
            val isHour = i % 5 == 0
            val len = if (isHour) radius * 0.11f else radius * 0.05f
            val innerR = outerR - len
            tickPaint.strokeWidth = if (isHour) (radius * 0.024f).coerceAtLeast(1.8f) else (radius * 0.011f).coerceAtLeast(1f)
            tickPaint.color = if (isHour) majorTickColor else minorTickColor
            val x1 = cx + (cos(angleRad) * innerR).toFloat()
            val y1 = cy + (sin(angleRad) * innerR).toFloat()
            val x2 = cx + (cos(angleRad) * outerR).toFloat()
            val y2 = cy + (sin(angleRad) * outerR).toFloat()
            canvas.drawLine(x1, y1, x2, y2, tickPaint)
        }

        // 4. Hour numerals (12, 3, 6, 9)
        textPaint.color = majorTickColor
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        textPaint.textSize = (radius * 0.145f).coerceAtLeast(10f)
        val numR = radius * 0.63f
        val fm = textPaint.fontMetrics
        val vOff = -(fm.ascent + fm.descent) * 0.5f
        val labels = listOf(
            "12" to -90.0,
            "3" to 0.0,
            "6" to 90.0,
            "9" to 180.0
        )
        for ((label, deg) in labels) {
            val rad = Math.toRadians(deg)
            canvas.drawText(
                label,
                cx + (cos(rad) * numR).toFloat(),
                cy + (sin(rad) * numR).toFloat() + vOff,
                textPaint
            )
        }

        // 5. Optional brand signature
        if (showBrand) {
            textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textPaint.textSize = (radius * 0.085f).coerceAtLeast(7f)
            textPaint.color = palette.textSecondary
            canvas.drawText("eQ7", cx, cy - radius * 0.25f, textPaint)
        }

        // 6. Optional date window
        val cal = Calendar.getInstance().apply { timeInMillis = timeMs }
        if (showDateWindow) {
            val dayStr = cal.get(Calendar.DAY_OF_MONTH).toString()
            val boxW = (radius * 0.22f).coerceAtLeast(18f)
            val boxH = (radius * 0.15f).coerceAtLeast(14f)
            val bx = cx + radius * 0.34f
            val by = cy - boxH * 0.5f
            arcRect.set(bx, by, bx + boxW, by + boxH)
            bgPaint.color = if (isNight) Color.rgb(22, 30, 44) else Color.rgb(222, 230, 240)
            canvas.drawRoundRect(arcRect, 4f, 4f, bgPaint)
            ringPaint.style = Paint.Style.STROKE
            ringPaint.strokeWidth = 1.2f
            ringPaint.color = dialRim
            canvas.drawRoundRect(arcRect, 4f, 4f, ringPaint)

            textPaint.color = majorTickColor
            textPaint.textSize = (boxH * 0.72f).coerceAtLeast(8f)
            val dfm = textPaint.fontMetrics
            canvas.drawText(dayStr, arcRect.centerX(), arcRect.centerY() - (dfm.ascent + dfm.descent) * 0.5f, textPaint)
        }

        // 7. Compute hand angles
        val sec = cal.get(Calendar.SECOND) + cal.get(Calendar.MILLISECOND) / 1000.0
        val min = cal.get(Calendar.MINUTE) + sec / 60.0
        val hr = (cal.get(Calendar.HOUR) % 12) + min / 60.0

        val hourDeg = hr * 30.0 - 90.0
        val minDeg = min * 6.0 - 90.0
        val secDeg = sec * 6.0 - 90.0

        // Hour hand
        drawTaperedHand(
            canvas, cx, cy,
            angleDeg = hourDeg,
            length = radius * 0.48f,
            tail = radius * 0.11f,
            halfWidth = (radius * 0.048f).coerceAtLeast(2.5f),
            color = majorTickColor
        )

        // Minute hand
        drawTaperedHand(
            canvas, cx, cy,
            angleDeg = minDeg,
            length = radius * 0.70f,
            tail = radius * 0.14f,
            halfWidth = (radius * 0.034f).coerceAtLeast(2f),
            color = majorTickColor
        )

        // Optional seconds trail
        if (showTrail) {
            val trailR = radius * 0.84f
            arcRect.set(cx - trailR, cy - trailR, cx + trailR, cy + trailR)
            ringPaint.style = Paint.Style.STROKE
            ringPaint.strokeCap = Paint.Cap.BUTT
            ringPaint.strokeWidth = (radius * 0.022f).coerceAtLeast(1.5f)
            ringPaint.color = Color.argb(72, Color.red(accent), Color.green(accent), Color.blue(accent))
            val sweep = ((sec / 60.0) * 360.0).toFloat()
            canvas.drawArc(arcRect, -90f, sweep, false, ringPaint)
        }

        // Second hand
        val secRad = Math.toRadians(secDeg)
        val secTailRad = Math.toRadians(secDeg + 180.0)
        handPaint.style = Paint.Style.STROKE
        handPaint.strokeCap = Paint.Cap.ROUND
        handPaint.strokeWidth = (radius * 0.018f).coerceAtLeast(1.4f)
        handPaint.color = accent
        canvas.drawLine(
            cx + (cos(secTailRad) * radius * 0.16f).toFloat(),
            cy + (sin(secTailRad) * radius * 0.16f).toFloat(),
            cx + (cos(secRad) * radius * 0.78f).toFloat(),
            cy + (sin(secRad) * radius * 0.78f).toFloat(),
            handPaint
        )

        // Center cap
        bgPaint.style = Paint.Style.FILL
        bgPaint.color = accent
        canvas.drawCircle(cx, cy, (radius * 0.055f).coerceAtLeast(3.5f), bgPaint)
        bgPaint.color = dialBg
        canvas.drawCircle(cx, cy, (radius * 0.022f).coerceAtLeast(1.8f), bgPaint)
    }

    private fun drawTaperedHand(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        angleDeg: Double,
        length: Float,
        tail: Float,
        halfWidth: Float,
        color: Int
    ) {
        val rad = Math.toRadians(angleDeg)
        val perp = rad + Math.PI / 2.0
        val tipX = cx + (cos(rad) * length).toFloat()
        val tipY = cy + (sin(rad) * length).toFloat()
        val tailX = cx - (cos(rad) * tail).toFloat()
        val tailY = cy - (sin(rad) * tail).toFloat()
        val lx = cx + (cos(perp) * halfWidth).toFloat()
        val ly = cy + (sin(perp) * halfWidth).toFloat()
        val rx = cx - (cos(perp) * halfWidth).toFloat()
        val ry = cy - (sin(perp) * halfWidth).toFloat()

        handPath.reset()
        handPath.moveTo(tailX, tailY)
        handPath.lineTo(lx, ly)
        handPath.lineTo(tipX, tipY)
        handPath.lineTo(rx, ry)
        handPath.close()

        handPaint.style = Paint.Style.FILL
        handPaint.color = color
        canvas.drawPath(handPath, handPaint)
    }
}

class LuxuryClockView(context: Context) : View(context) {

    var appTheme: AppTheme = AppTheme.NIGHT
        set(value) {
            field = value
            invalidate()
        }

    var driveMode: DriveMode = DriveMode.NORMAL
        set(value) {
            field = value
            invalidate()
        }

    var accentColor: Int? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }

    var batteryPercent: Float? = null
    var isCharging: Boolean = false
    var showBatteryArc: Boolean = true
    var burnInShiftEnabled: Boolean = true

    private var animating = false
    private val frameRunnable = object : Runnable {
        override fun run() {
            if (!animating || visibility != VISIBLE) return
            invalidate()
            postOnAnimation(this)
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        startTicker()
    }

    override fun onDetachedFromWindow() {
        stopTicker()
        super.onDetachedFromWindow()
    }

    override fun onWindowVisibilityChanged(visibility: Int) {
        super.onWindowVisibilityChanged(visibility)
        if (visibility == VISIBLE) startTicker() else stopTicker()
    }

    private fun startTicker() {
        if (animating) return
        animating = true
        postOnAnimation(frameRunnable)
    }

    private fun stopTicker() {
        animating = false
        removeCallbacks(frameRunnable)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return

        val nowMs = System.currentTimeMillis()
        // Subtle OLED burn-in protection: slow micro-orbit shift (±3.5dp across 60 minutes)
        val shiftPx = if (burnInShiftEnabled) 3.5f * resources.displayMetrics.density else 0f
        val minuteAngle = ((nowMs / 60_000L) % 60L) * (Math.PI * 2.0 / 60.0)
        val driftX = (cos(minuteAngle) * shiftPx).toFloat()
        val driftY = (sin(minuteAngle) * shiftPx).toFloat()

        val cx = w * 0.5f + driftX
        val cy = h * 0.5f + driftY
        val radius = min(w, h) * 0.46f
        val basePal = DriveModeTheme.palette(appTheme, driveMode)
        val pal = accentColor?.let { basePal.copy(modeAccent = it) } ?: basePal

        LuxuryWatchRenderer.draw(
            canvas = canvas,
            cx = cx,
            cy = cy,
            radius = radius,
            palette = pal,
            theme = appTheme,
            timeMs = nowMs,
            batteryPercent = batteryPercent,
            isCharging = isCharging,
            showDateWindow = true,
            showBrand = true,
            showTrail = true,
            showBatteryArc = showBatteryArc
        )
    }
}
