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
import com.chery.eq7.launcher.model.GaugeStyle
import com.chery.eq7.launcher.model.GearState
import com.chery.eq7.launcher.model.Palette
import com.chery.eq7.launcher.model.UiScale
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class GaugeView(context: Context) : View(context) {

    enum class Kind { SPEED, PEDAL, CHARGE, CLOCK, COMPASS }

    var kind: Kind = Kind.SPEED
    var appTheme: AppTheme = AppTheme.NIGHT
    var driveMode: DriveMode = DriveMode.NORMAL
    var accentColor: Int? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }
    var gearState: GearState? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }
    var gaugeStyle: GaugeStyle = GaugeStyle.DIGITAL
    var uiScale: UiScale = UiScale.NORMAL
    var value: Float? = null
    var maxValue: Float = 180f
    var tickCount: Int = 9
    var unitLabel: String = "km/h"
    var subtitle: String = ""
    var regenActive: Boolean = false
    var isCharging: Boolean = false
    var regenLabel: String = "REGEN"
    var noDataLabel: String = "NO DATA"
    var alertActive: Boolean = false
    var alertThreshold: Float? = null
    var alertPillText: String? = null

    private val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val valuePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val tickPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD)
    }
    private val pillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val needlePaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val arcRect = RectF()
    private val needlePath = Path()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w < 24f || h < 24f) return

        val basePal = DriveModeTheme.palette(appTheme, driveMode)
        val pal = accentColor?.let { basePal.copy(modeAccent = it) } ?: basePal
        val cx = w * 0.5f
        val cy = h * 0.52f
        val radius = min(w, h) * 0.42f

        if (kind == Kind.CLOCK) {
            val watchRadius = min(w, h) * 0.45f
            LuxuryWatchRenderer.draw(
                canvas = canvas,
                cx = cx,
                cy = cy,
                radius = watchRadius,
                palette = pal,
                theme = appTheme,
                timeMs = System.currentTimeMillis(),
                batteryPercent = null,
                isCharging = false,
                showDateWindow = true,
                showBrand = false,
                showTrail = true,
                showBatteryArc = false
            )
            return
        }

        val startAngle = 135f
        val sweepAngle = 270f
        val strokeW = (radius * 0.14f).coerceIn(8f, 22f)
        val gearReserve = if (kind == Kind.SPEED && gearState != null) radius * 0.16f else 0f

        val activeColor = when {
            alertActive -> pal.alertRed
            regenActive -> pal.regenGreen
            else -> pal.modeAccent
        }

        arcRect.set(cx - radius, cy - radius, cx + radius, cy + radius)
        trackPaint.strokeWidth = strokeW
        trackPaint.color = Color.argb(46, Color.red(pal.textSecondary), Color.green(pal.textSecondary), Color.blue(pal.textSecondary))
        canvas.drawArc(arcRect, startAngle, sweepAngle, false, trackPaint)

        if (alertThreshold != null && maxValue > 0f) {
            val warnFrac = (alertThreshold!! / maxValue).coerceIn(0f, 1f)
            val warnStart = startAngle + sweepAngle * warnFrac
            val warnSweep = (sweepAngle * (1f - warnFrac)).coerceAtLeast(0f)
            if (warnSweep > 0.5f) {
                trackPaint.color = Color.argb(115, Color.red(pal.alertRed), Color.green(pal.alertRed), Color.blue(pal.alertRed))
                canvas.drawArc(arcRect, warnStart, warnSweep, false, trackPaint)
            }
        }

        val v = value
        if (v != null && maxValue > 0f) {
            val frac = when (kind) {
                Kind.COMPASS -> ((v % 360f) + 360f) % 360f / 360f
                else -> (kotlin.math.abs(v) / maxValue).coerceIn(0f, 1f)
            }
            valuePaint.strokeWidth = strokeW
            valuePaint.color = activeColor
            val sweep = if (regenActive && kind == Kind.PEDAL) -sweepAngle * frac else sweepAngle * frac
            val drawStart = if (regenActive && kind == Kind.PEDAL) startAngle + sweepAngle else startAngle
            canvas.drawArc(arcRect, drawStart, sweep, false, valuePaint)

            if (gaugeStyle == GaugeStyle.DIGITAL) {
                val tipDeg = (drawStart + sweep) * Math.PI / 180.0
                val innerR = radius - strokeW * 0.9f
                val outerR = radius + strokeW * 0.55f
                needlePath.reset()
                needlePath.moveTo(cx + cos(tipDeg) * outerR.toFloat(), cy + sin(tipDeg) * outerR.toFloat())
                needlePath.lineTo(cx + cos(tipDeg - 0.14) * innerR.toFloat(), cy + sin(tipDeg - 0.14) * innerR.toFloat())
                needlePath.lineTo(cx + cos(tipDeg + 0.14) * innerR.toFloat(), cy + sin(tipDeg + 0.14) * innerR.toFloat())
                needlePath.close()
                needlePaint.style = Paint.Style.FILL
                needlePaint.color = activeColor
                canvas.drawPath(needlePath, needlePaint)
            }
        }

        val tickInner = radius - strokeW * 1.35f
        val tickOuter = radius - strokeW * 0.72f
        val count = tickCount.coerceAtLeast(2)
        for (i in 0..count) {
            val f = i.toFloat() / count
            val rad = (startAngle + sweepAngle * f) * Math.PI / 180.0
            val major = i == 0 || i == count || i % 2 == 0
            tickPaint.strokeWidth = if (major) 2.6f else 1.4f
            tickPaint.color = if (major) pal.textPrimary else pal.textSecondary
            canvas.drawLine(
                cx + (cos(rad) * tickInner).toFloat(),
                cy + (sin(rad) * tickInner).toFloat(),
                cx + (cos(rad) * tickOuter).toFloat(),
                cy + (sin(rad) * tickOuter).toFloat(),
                tickPaint
            )
        }

        val numScale = uiScale.textScale.coerceAtMost(1.15f)
        val mainText = when {
            v == null -> noDataLabel
            kind == Kind.COMPASS -> compassDir(v)
            kind == Kind.PEDAL -> String.format(java.util.Locale.US, "%.0f", v)
            kind == Kind.CHARGE -> "${v.toInt()}%"
            else -> "${v.toInt()}"
        }
        val mainSize = if (v == null) radius * 0.24f else radius * 0.44f * numScale
        textPaint.color = if (alertActive) pal.alertRed else pal.textPrimary
        textPaint.textSize = mainSize.coerceAtLeast(16f)
        val mainY = cy - gearReserve * 0.35f + mainSize * 0.28f
        canvas.drawText(mainText, cx, mainY, textPaint)

        if (unitLabel.isNotBlank()) {
            textPaint.color = pal.textSecondary
            textPaint.textSize = (radius * 0.14f * numScale).coerceAtLeast(10f)
            canvas.drawText(unitLabel, cx, mainY + radius * 0.20f, textPaint)
        }

        val badge = alertPillText ?: if (regenActive) regenLabel else null
        if (badge != null) {
            textPaint.textSize = (radius * 0.12f * numScale).coerceAtLeast(10f)
            val tw = textPaint.measureText(badge) + 22f
            val th = textPaint.textSize + 10f
            val pillRect = RectF(cx - tw / 2f, cy - radius * 0.62f - th / 2f, cx + tw / 2f, cy - radius * 0.62f + th / 2f)
            pillPaint.style = Paint.Style.FILL
            pillPaint.color = if (alertActive) pal.alertRed else pal.regenGreen
            canvas.drawRoundRect(pillRect, th / 2f, th / 2f, pillPaint)
            textPaint.color = Color.BLACK
            canvas.drawText(badge, cx, pillRect.centerY() + textPaint.textSize * 0.35f, textPaint)
        } else if (subtitle.isNotBlank()) {
            textPaint.color = if (isCharging) pal.regenGreen else pal.modeAccent
            textPaint.textSize = (radius * 0.125f * numScale).coerceAtLeast(10f)
            canvas.drawText(subtitle, cx, cy - radius * 0.56f, textPaint)
        }

        if (kind == Kind.SPEED && gearState != null) {
            drawGearCluster(canvas, cx, cy, radius, pal)
        }
    }

    private fun drawGearCluster(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        pal: Palette
    ) {
        val gears = listOf(GearState.P, GearState.R, GearState.N, GearState.D)
        val boxW = (radius * 0.23f).coerceAtLeast(22f)
        val boxH = (radius * 0.26f).coerceAtLeast(26f)
        val gap = (radius * 0.045f).coerceAtLeast(4f)
        val totalW = gears.size * boxW + (gears.size - 1) * gap
        val startX = cx - totalW * 0.5f
        val topY = cy + radius * 0.34f

        val boxPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val gearTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
            typeface = Typeface.DEFAULT_BOLD
            textSize = (boxH * 0.58f).coerceAtLeast(12f)
        }
        val fm = gearTextPaint.fontMetrics
        val vOff = -(fm.ascent + fm.descent) * 0.5f

        gears.forEachIndexed { i, g ->
            val x = startX + i * (boxW + gap)
            val rect = RectF(x, topY, x + boxW, topY + boxH)
            val active = g == gearState
            val gearAccent = when (g) {
                GearState.R -> pal.alertRed
                GearState.D -> pal.modeAccent
                GearState.N -> pal.amber
                GearState.P -> pal.textPrimary
            }

            boxPaint.style = Paint.Style.FILL
            boxPaint.color = if (active) {
                Color.argb(46, Color.red(gearAccent), Color.green(gearAccent), Color.blue(gearAccent))
            } else {
                Color.argb(110, Color.red(pal.cardBg), Color.green(pal.cardBg), Color.blue(pal.cardBg))
            }
            canvas.drawRoundRect(rect, 8f, 8f, boxPaint)

            boxPaint.style = Paint.Style.STROKE
            boxPaint.strokeWidth = if (active) 2.4f else 1.2f
            boxPaint.color = if (active) gearAccent else pal.cardBorder
            canvas.drawRoundRect(rect, 8f, 8f, boxPaint)

            gearTextPaint.color = if (active) gearAccent else pal.textSecondary
            canvas.drawText(g.name, rect.centerX(), rect.centerY() + vOff, gearTextPaint)
        }
    }

    private fun compassDir(deg: Float): String {
        val d = ((deg % 360f) + 360f) % 360f
        val dirs = arrayOf("N", "NE", "E", "SE", "S", "SW", "W", "NW")
        return dirs[((d + 22.5f) / 45f).toInt() % 8]
    }
}
