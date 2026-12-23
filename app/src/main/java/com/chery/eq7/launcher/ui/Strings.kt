package com.chery.eq7.launcher.ui

import com.chery.eq7.launcher.model.CenterTab
import com.chery.eq7.launcher.model.Language
import com.chery.eq7.launcher.model.LeftWidget
import com.chery.eq7.launcher.model.ThemeScheduleMode

object Strings {
    fun t(lang: Language, ar: String, en: String): String = if (lang == Language.AR) ar else en

    fun speedTitle(l: Language) = t(l, "السرعة", "SPEED")
    fun regen(l: Language) = t(l, "استعادة", "REGEN")
    fun noData(l: Language) = t(l, "لا بيانات", "NO DATA")
    fun waitCar(l: Language) = t(l, "بانتظار بيانات السيارة", "WAITING FOR VEHICLE")
    fun speedLimit(l: Language, v: Int) = t(l, "تجاوز السرعة $v", "OVER $v")
    fun powerLimit(l: Language, v: Int) = t(l, "حمل مرتفع $v kW", "HIGH ${v}kW")

    fun leftWidgetName(l: Language, w: LeftWidget): String = when (w) {
        LeftWidget.PEDAL -> t(l, "الضغط", "PEDAL")
        LeftWidget.CHARGE -> t(l, "الشحن", "CHARGE")
        LeftWidget.CLOCK -> t(l, "الساعة", "CLOCK")
        LeftWidget.COMPASS -> t(l, "البوصلة", "COMPASS")
    }

    fun tabLabel(l: Language, tab: CenterTab): String = when (tab) {
        CenterTab.NAV -> t(l, "الملاحة", "NAV")
        CenterTab.TRIP -> t(l, "الرحلة", "TRIP")
        CenterTab.TPMS -> t(l, "الإطارات", "TPMS")
        CenterTab.ALERTS -> t(l, "الفحص", "VHAL")
        CenterTab.MUSIC -> t(l, "الصوت", "MEDIA")
        CenterTab.PHOTOS -> t(l, "الصور", "PHOTOS")
        CenterTab.SLEEP -> t(l, "السكون", "SLEEP")
        CenterTab.SETTINGS -> t(l, "الإعدادات", "SETTINGS")
    }

    fun settingsHeader(l: Language) = t(l, "الإعدادات", "SETTINGS")
    fun langLabel(l: Language) = t(l, "اللغة", "Language")
    fun themeLabel(l: Language) = t(l, "السمة اليدوية", "Manual Theme")
    fun night(l: Language) = t(l, "ليلي", "NIGHT")
    fun day(l: Language) = t(l, "نهاري", "DAY")
    fun themeScheduleLabel(l: Language) = t(l, "تبديل السمة التلقائي", "Auto Theme Schedule")
    fun scheduleModeLabel(l: Language, m: ThemeScheduleMode) = when (m) {
        ThemeScheduleMode.MANUAL -> t(l, "يدوي", "MANUAL")
        ThemeScheduleMode.TIME -> t(l, "حسب الوقت", "TIME")
        ThemeScheduleMode.GPS_SUN -> t(l, "شروق/غروب", "GPS SUN")
    }
    fun dayHourLabel(l: Language) = t(l, "بداية النهار", "Day Start")
    fun nightHourLabel(l: Language) = t(l, "بداية الليل", "Night Start")
    fun gaugeModeLabel(l: Language) = t(l, "نمط العداد", "Gauge Mode")
    fun digital(l: Language) = t(l, "رقمي", "DIGITAL")
    fun numeric(l: Language) = t(l, "عددي", "NUMERIC")
    fun uiScaleLabel(l: Language) = t(l, "حجم الخط والأيقونات", "Text & Icon Size")
    fun uiScaleOptionLabel(l: Language, s: com.chery.eq7.launcher.model.UiScale) = when (s) {
        com.chery.eq7.launcher.model.UiScale.NORMAL -> t(l, "عادي", "NORMAL")
        com.chery.eq7.launcher.model.UiScale.LARGE -> t(l, "كبير", "LARGE")
        com.chery.eq7.launcher.model.UiScale.XLARGE -> t(l, "أكبر", "XLARGE")
        com.chery.eq7.launcher.model.UiScale.LARGEST -> t(l, "الأقصى", "MAX")
    }
    fun accentColorLabel(l: Language) = t(l, "لون العدادات والواجهة", "GAUGE & UI COLOR")
    fun accentColorHint(l: Language) = t(l, "اسحب لاختيار اللون (لون تنبيه السرعة يبقى ثابتاً)", "Slide to pick color (speed warning stays fixed)")
    fun resetColor(l: Language) = t(l, "افتراضي", "RESET")
    fun startTabLabel(l: Language) = t(l, "التبويب الافتراضي", "Default Start Tab")
    fun speedAlertLabel(l: Language) = t(l, "تنبيه السرعة", "Speed Alert")
    fun pedalAlertLabel(l: Language) = t(l, "تنبيه الدواسة", "Pedal Alert")
    fun audioAlertLabel(l: Language) = t(l, "الأصوات التحذيرية", "Audio Chimes")
    fun tpmsUnitLabel(l: Language) = t(l, "وحدة الإطارات", "TPMS Unit")
    fun tpmsMinLabel(l: Language) = t(l, "الحد الأدنى للإطار", "TPMS Min")
    fun tpmsMaxLabel(l: Language) = t(l, "الحد الأقصى للإطار", "TPMS Max")
    fun staleTimeoutLabel(l: Language) = t(l, "مهلة فقدان الإشارة", "Stale Timeout")
    fun maxPowerLabel(l: Language) = t(l, "أقصى قدرة محرك", "Max Motor Power")
    fun navAppLabel(l: Language) = t(l, "تطبيق الملاحة", "Navigation App")
    fun rearOnRevLabel(l: Language) = t(l, "الكاميرا الخلفية عند R", "Reverse Auto-Cam")
    fun camSlotsLabel(l: Language) = t(l, "تعيين كاميرات السيارة", "Camera Slots")
    fun camLeftLabel(l: Language) = t(l, "يسار", "LEFT")
    fun camRightLabel(l: Language) = t(l, "يمين", "RIGHT")
    fun camRearLabel(l: Language) = t(l, "خلف", "REAR")
    fun camFrontLabel(l: Language) = t(l, "أمام", "FRONT")
    fun autoDefault(l: Language) = t(l, "تلقائي", "AUTO")
    fun backupLabel(l: Language) = t(l, "النسخ الاحتياطي", "Backup")
    fun exportBtn(l: Language) = t(l, "تصدير", "EXPORT")
    fun importBtn(l: Language) = t(l, "استيراد", "IMPORT")
    fun toolsLabel(l: Language) = t(l, "أدوات التشخيص", "Diagnostics Tools")
    fun vhalMapBtn(l: Language) = t(l, "خريطة VHAL", "VHAL MAP")
    fun crashLogBtn(l: Language) = t(l, "سجل الأخطاء", "CRASH LOG")
    fun on(l: Language) = t(l, "تشغيل", "ON")
    fun off(l: Language) = t(l, "إيقاف", "OFF")
    fun close(l: Language) = t(l, "إغلاق", "CLOSE")
    fun clear(l: Language) = t(l, "مسح", "CLEAR")

    fun navTitle(l: Language) = t(l, "الملاحة", "NAVIGATION")
    fun navNotSelected(l: Language) = t(l, "لم يتم اختيار تطبيق ملاحة بعد", "No navigation app selected")
    fun chooseApp(l: Language) = t(l, "اختيار تطبيق", "CHOOSE APP")
    fun navEmbedBtn(l: Language) = t(l, "تشغيل مدمج", "EMBED / OPEN")
    fun navCloseMapBtn(l: Language) = t(l, "إغلاق", "CLOSE")
    fun navControlsBtn(l: Language) = t(l, "القائمة", "MENU")
    fun frontCamBtn(l: Language) = t(l, "كاميرا أمامية", "FRONT CAM")
    fun frontCamTitle(l: Language) = t(l, "الكاميرا الأمامية", "FRONT CAMERA")
    fun backToMapBtn(l: Language) = t(l, "العودة للخريطة", "BACK TO MAP")
    fun grantCamPerm(l: Language) = t(l, "منح إذن الكاميرا", "ALLOW CAM")
    fun swipeToFrontCamHint(l: Language) = t(l, "اسحب لليسار لفتح الكاميرا الأمامية، ولليمين للعودة للخريطة", "Swipe left for Front Cam, right for Map")
    fun navAdbHint(l: Language) = t(l,
        "ملاحظة أندرويد: لتضمين التطبيقات الخارجية داخل الإطار (ActivityView) فعّل:\nadb shell settings put global force_resizable_activities 1",
        "Android note: for embedded ActivityView on third-party apps run:\nadb shell settings put global force_resizable_activities 1"
    )

    fun tripTitle(l: Language) = t(l, "بيانات الرحلة والطاقة", "TRIP & ENERGY")
    fun tripChartEmpty(l: Language) = t(l, "لا توجد عينات قدرة بعد", "NO POWER SAMPLES YET")
    fun tripReset(l: Language) = t(l, "حفظ وتصفير", "ARCHIVE & RESET")
    fun tripHistory(l: Language) = t(l, "سجل الرحلات", "HISTORY")

    fun tpmsTitle(l: Language) = t(l, "ضغط وحرارة الإطارات", "TPMS")
    fun tpmsAlertMsg(l: Language) = t(l, "تحذير: ضغط إطار خارج النطاق", "ALERT: TIRE PRESSURE OUT OF RANGE")
    fun tpmsOkMsg(l: Language) = t(l, "ضغط الإطارات ضمن النطاق", "TIRE PRESSURES NORMAL")
    fun tpmsWaitingMsg(l: Language) = t(l, "بانتظار قراءات TPMS من السيارة", "WAITING FOR TPMS TELEMETRY")

    fun diagTitle(l: Language) = t(l, "تشخيص VHAL والنظام", "VHAL & SYSTEM DIAGNOSTICS")
    fun scanVhal(l: Language) = t(l, "فحص VHAL", "SCAN VHAL")
    fun saveVhal(l: Language) = t(l, "حفظ التقرير", "SAVE DUMP")

    fun musicTitle(l: Language) = t(l, "التحكم بالصوت", "MEDIA CONTROL")
    fun musicNoSession(l: Language) = t(l, "لا توجد جلسة صوت نشطة", "NO ACTIVE MEDIA SESSION")
    fun musicPlaying(l: Language) = t(l, "يعمل", "PLAYING")
    fun musicPaused(l: Language) = t(l, "متوقف مؤقتاً", "PAUSED")
    fun enableMediaListener(l: Language) = t(l, "تفعيل صلاحية قراءة الوسائط", "ENABLE NOTIFICATION LISTENER")

    fun photosTitle(l: Language) = t(l, "الصور والخلفيات", "PHOTOS & WALLPAPERS")
    fun photosSubtitle(l: Language) = t(l, "اختر صورة من الجهاز لتبويب الصور أو لوضع السكون", "Pick a local image for Photos tab or Sleep OLED screen")
    fun pickPhotosBg(l: Language) = t(l, "خلفية الصور", "PHOTOS BG")
    fun pickSleepBg(l: Language) = t(l, "خلفية السكون", "SLEEP BG")
    fun openGallery(l: Language) = t(l, "المعرض", "GALLERY")
    fun resetWallpapers(l: Language) = t(l, "استعادة الافتراضي", "RESET BG")

    fun sleepTitle(l: Language) = t(l, "وضع السكون — المس للعودة", "SLEEP MODE — TAP TO WAKE")
    fun cameraNoSignal(l: Language) = t(l, "لا توجد إشارة كاميرا", "NO CAMERA SIGNAL")
    fun cameraRearOverlay(l: Language) = t(l, "الكاميرا الخلفية (R)", "REAR CAMERA (R)")

    fun formatDuration(sec: Long): String {
        val h = sec / 3600
        val m = (sec % 3600) / 60
        val s = sec % 60
        return String.format(java.util.Locale.US, "%02d:%02d:%02d", h, m, s)
    }
}
