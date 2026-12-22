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
