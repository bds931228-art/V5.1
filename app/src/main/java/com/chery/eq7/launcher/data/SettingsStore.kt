package com.chery.eq7.launcher.data

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Color
import com.chery.eq7.launcher.model.AppTheme
import com.chery.eq7.launcher.model.CenterTab
import com.chery.eq7.launcher.model.DriveMode
import com.chery.eq7.launcher.model.GaugeStyle
import com.chery.eq7.launcher.model.Language
import com.chery.eq7.launcher.model.LeftWidget
import com.chery.eq7.launcher.model.ThemeScheduleMode
import com.chery.eq7.launcher.model.TpmsUnit
import com.chery.eq7.launcher.model.UiScale
import org.json.JSONObject

class SettingsStore(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("eq7_launcher_prefs", Context.MODE_PRIVATE)

    var language: Language
        get() = runCatching { Language.valueOf(prefs.getString("lang", "AR") ?: "AR") }.getOrDefault(Language.AR)
        set(value) = prefs.edit().putString("lang", value.name).apply()

    var appTheme: AppTheme
        get() = runCatching { AppTheme.valueOf(prefs.getString("theme", "NIGHT") ?: "NIGHT") }.getOrDefault(AppTheme.NIGHT)
        set(value) = prefs.edit().putString("theme", value.name).apply()

    var themeScheduleMode: ThemeScheduleMode
        get() = runCatching {
            ThemeScheduleMode.valueOf(prefs.getString("theme_schedule_mode", "MANUAL") ?: "MANUAL")
        }.getOrDefault(ThemeScheduleMode.MANUAL)
        set(value) = prefs.edit().putString("theme_schedule_mode", value.name).apply()

    var dayStartHour: Int
        get() = prefs.getInt("day_start_hour", 6).coerceIn(0, 23)
        set(value) = prefs.edit().putInt("day_start_hour", value.coerceIn(0, 23)).apply()

    var nightStartHour: Int
        get() = prefs.getInt("night_start_hour", 18).coerceIn(0, 23)
        set(value) = prefs.edit().putInt("night_start_hour", value.coerceIn(0, 23)).apply()

    var driveMode: DriveMode
        get() = runCatching { DriveMode.valueOf(prefs.getString("drive_mode", "NORMAL") ?: "NORMAL") }.getOrDefault(DriveMode.NORMAL)
        set(value) = prefs.edit().putString("drive_mode", value.name).apply()

    var accentColor: Int
        get() = prefs.getInt("accent_color", Color.parseColor("#00E5FF"))
        set(value) = prefs.edit().putInt("accent_color", value).apply()

    var gaugeStyle: GaugeStyle
        get() = runCatching { GaugeStyle.valueOf(prefs.getString("gauge_style", "DIGITAL") ?: "DIGITAL") }.getOrDefault(GaugeStyle.DIGITAL)
        set(value) = prefs.edit().putString("gauge_style", value.name).apply()

    var uiScale: UiScale
        get() = runCatching { UiScale.valueOf(prefs.getString("ui_scale", "NORMAL") ?: "NORMAL") }.getOrDefault(UiScale.NORMAL)
        set(value) = prefs.edit().putString("ui_scale", value.name).apply()

    var defaultStartTab: CenterTab
        get() {
            val raw = prefs.getString("default_start_tab", CenterTab.NAV.name) ?: CenterTab.NAV.name
            val parsed = runCatching { CenterTab.valueOf(raw) }.getOrDefault(CenterTab.NAV)
            return if (parsed == CenterTab.SLEEP) CenterTab.NAV else parsed
        }
        set(value) {
            val safe = if (value == CenterTab.SLEEP) CenterTab.NAV else value
            prefs.edit().putString("default_start_tab", safe.name).apply()
        }

    var leftWidget: LeftWidget
        get() = runCatching { LeftWidget.valueOf(prefs.getString("left_widget", "PEDAL") ?: "PEDAL") }.getOrDefault(LeftWidget.PEDAL)
        set(value) = prefs.edit().putString("left_widget", value.name).apply()

    var speedAlertEnabled: Boolean
        get() = prefs.getBoolean("speed_alert_enabled", true)
        set(value) = prefs.edit().putBoolean("speed_alert_enabled", value).apply()

    var speedAlertThreshold: Int
        get() = prefs.getInt("speed_alert_threshold", 120).coerceIn(40, 220)
        set(value) = prefs.edit().putInt("speed_alert_threshold", value.coerceIn(40, 220)).apply()

    var pedalAlertEnabled: Boolean
        get() = prefs.getBoolean("pedal_alert_enabled", false)
        set(value) = prefs.edit().putBoolean("pedal_alert_enabled", value).apply()

    var pedalAlertKw: Int
        get() = prefs.getInt("pedal_alert_kw", 110).coerceIn(20, 200)
        set(value) = prefs.edit().putInt("pedal_alert_kw", value.coerceIn(20, 200)).apply()

    var audioAlertsEnabled: Boolean
        get() = prefs.getBoolean("audio_alerts_enabled", true)
        set(value) = prefs.edit().putBoolean("audio_alerts_enabled", value).apply()

    var tpmsUnit: TpmsUnit
        get() = runCatching { TpmsUnit.valueOf(prefs.getString("tpms_unit", "KPA") ?: "KPA") }.getOrDefault(TpmsUnit.KPA)
        set(value) = prefs.edit().putString("tpms_unit", value.name).apply()

    var tpmsMinKpa: Int
        get() = prefs.getInt("tpms_min_kpa", 210).coerceIn(140, 280)
        set(value) = prefs.edit().putInt("tpms_min_kpa", value.coerceIn(140, 280)).apply()

    var tpmsMaxKpa: Int
        get() = prefs.getInt("tpms_max_kpa", 290).coerceIn(220, 380)
        set(value) = prefs.edit().putInt("tpms_max_kpa", value.coerceIn(220, 380)).apply()

    var staleTimeoutSec: Int
        get() = prefs.getInt("stale_timeout_sec", 4).coerceIn(2, 15)
        set(value) = prefs.edit().putInt("stale_timeout_sec", value.coerceIn(2, 15)).apply()

    var maxMotorPowerKw: Int
        get() = prefs.getInt("max_motor_power_kw", 155).coerceIn(60, 300)
        set(value) = prefs.edit().putInt("max_motor_power_kw", value.coerceIn(60, 300)).apply()

    var navPackage: String?
        get() = prefs.getString("nav_package", null)
        set(value) = prefs.edit().putString("nav_package", value).apply()

    var rearCamOnReverse: Boolean
        get() = prefs.getBoolean("rear_cam_on_reverse", true)
        set(value) = prefs.edit().putBoolean("rear_cam_on_reverse", value).apply()

    var cameraLeftId: String?
        get() = prefs.getString("cam_left_id", null)
        set(value) = prefs.edit().putString("cam_left_id", value).apply()

    var cameraRightId: String?
        get() = prefs.getString("cam_right_id", null)
        set(value) = prefs.edit().putString("cam_right_id", value).apply()

    var cameraRearId: String?
        get() = prefs.getString("cam_rear_id", null)
        set(value) = prefs.edit().putString("cam_rear_id", value).apply()

    var cameraFrontId: String?
        get() = prefs.getString("cam_front_id", null)
        set(value) = prefs.edit().putString("cam_front_id", value).apply()

    var photosWallpaperPath: String?
        get() = prefs.getString("photos_wallpaper_path", null)
        set(value) = prefs.edit().putString("photos_wallpaper_path", value).apply()

    var sleepWallpaperPath: String?
        get() = prefs.getString("sleep_wallpaper_path", null)
        set(value) = prefs.edit().putString("sleep_wallpaper_path", value).apply()

    var activeTripSlot: String
        get() = if (prefs.getString("active_trip_slot", "A") == "B") "B" else "A"
        set(value) = prefs.edit().putString("active_trip_slot", if (value == "B") "B" else "A").apply()

    fun toJson(): JSONObject = JSONObject().apply {
        put("lang", language.name)
        put("theme", appTheme.name)
        put("theme_schedule_mode", themeScheduleMode.name)
        put("day_start_hour", dayStartHour)
        put("night_start_hour", nightStartHour)
        put("drive_mode", driveMode.name)
        put("accent_color", accentColor)
        put("gauge_style", gaugeStyle.name)
        put("ui_scale", uiScale.name)
        put("default_start_tab", defaultStartTab.name)
        put("left_widget", leftWidget.name)
        put("speed_alert_enabled", speedAlertEnabled)
        put("speed_alert_threshold", speedAlertThreshold)
        put("pedal_alert_enabled", pedalAlertEnabled)
        put("pedal_alert_kw", pedalAlertKw)
        put("audio_alerts_enabled", audioAlertsEnabled)
        put("tpms_unit", tpmsUnit.name)
        put("tpms_min_kpa", tpmsMinKpa)
        put("tpms_max_kpa", tpmsMaxKpa)
        put("stale_timeout_sec", staleTimeoutSec)
        put("max_motor_power_kw", maxMotorPowerKw)
        put("nav_package", navPackage ?: "")
        put("rear_cam_on_reverse", rearCamOnReverse)
        put("cam_left_id", cameraLeftId ?: "")
        put("cam_right_id", cameraRightId ?: "")
        put("cam_rear_id", cameraRearId ?: "")
        put("cam_front_id", cameraFrontId ?: "")
        put("active_trip_slot", activeTripSlot)
    }

    fun applyFromJson(obj: JSONObject) {
        obj.optString("lang", language.name).let { runCatching { language = Language.valueOf(it) } }
        obj.optString("theme", appTheme.name).let { runCatching { appTheme = AppTheme.valueOf(it) } }
        obj.optString("theme_schedule_mode", themeScheduleMode.name).let { runCatching { themeScheduleMode = ThemeScheduleMode.valueOf(it) } }
        dayStartHour = obj.optInt("day_start_hour", dayStartHour)
        nightStartHour = obj.optInt("night_start_hour", nightStartHour)
        obj.optString("drive_mode", driveMode.name).let { runCatching { driveMode = DriveMode.valueOf(it) } }
        if (obj.has("accent_color")) accentColor = obj.optInt("accent_color", accentColor)
        obj.optString("gauge_style", gaugeStyle.name).let { runCatching { gaugeStyle = GaugeStyle.valueOf(it) } }
        obj.optString("ui_scale", uiScale.name).let { runCatching { uiScale = UiScale.valueOf(it) } }
        obj.optString("default_start_tab", defaultStartTab.name).let { runCatching { defaultStartTab = CenterTab.valueOf(it) } }
        obj.optString("left_widget", leftWidget.name).let { runCatching { leftWidget = LeftWidget.valueOf(it) } }
        speedAlertEnabled = obj.optBoolean("speed_alert_enabled", speedAlertEnabled)
        speedAlertThreshold = obj.optInt("speed_alert_threshold", speedAlertThreshold)
        pedalAlertEnabled = obj.optBoolean("pedal_alert_enabled", pedalAlertEnabled)
        pedalAlertKw = obj.optInt("pedal_alert_kw", pedalAlertKw)
        audioAlertsEnabled = obj.optBoolean("audio_alerts_enabled", audioAlertsEnabled)
        obj.optString("tpms_unit", tpmsUnit.name).let { runCatching { tpmsUnit = TpmsUnit.valueOf(it) } }
        tpmsMinKpa = obj.optInt("tpms_min_kpa", tpmsMinKpa)
        tpmsMaxKpa = obj.optInt("tpms_max_kpa", tpmsMaxKpa)
        staleTimeoutSec = obj.optInt("stale_timeout_sec", staleTimeoutSec)
        maxMotorPowerKw = obj.optInt("max_motor_power_kw", maxMotorPowerKw)
        navPackage = obj.optString("nav_package", navPackage ?: "").ifBlank { null }
        rearCamOnReverse = obj.optBoolean("rear_cam_on_reverse", rearCamOnReverse)
        cameraLeftId = obj.optString("cam_left_id", cameraLeftId ?: "").ifBlank { null }
        cameraRightId = obj.optString("cam_right_id", cameraRightId ?: "").ifBlank { null }
        cameraRearId = obj.optString("cam_rear_id", cameraRearId ?: "").ifBlank { null }
        cameraFrontId = obj.optString("cam_front_id", cameraFrontId ?: "").ifBlank { null }
        activeTripSlot = obj.optString("active_trip_slot", activeTripSlot)
    }
}
