# Chery eQ7 Cockpit Launcher — v5.1.0

واجهة قمرة قيادة أندرويد متكاملة لشاشة سيارة **Chery eQ7** (Android 9 Automotive / API 28)، مبنية بلغة Kotlin بدون أي بيانات وهمية أو محاكاة (100% Real VHAL / GPS / Camera2 / MediaSession).

## الجديد في الإصدار v4.0.0
- **عدادات 60 FPS محسّنة (`GaugeView.kt`)**: تحديث شامل للرسم فائق السلاسة مع أثر مضيء ديناميكي ودعم `isCharging` ودمج الساعة السويسرية عند اختيار `LeftWidget.CLOCK`.
- **الساعة الفاخرة (`LuxuryClockView.kt` / `LuxuryWatchRenderer`)**: مكوّن مشترك جاهز لعداد الساعة اليساري ووضع السكون OLED مع دعم حالة الشحن وحماية الاحتراق (burn-in shift).
- **ربط الشحن و`smart cast` في `MainActivity.kt`**: ربط `leftGauge.isCharging = snapshot.isCharging == true` داخل `LeftWidget.CHARGE` وتصفيرها في الأنماط الأخرى، مع معالجة أمان `smart cast` لحقلي `powerKw` و`chargePowerKw`.
- **صور PNG مفرّغة (`res/drawable-nodpi/`)**: استبدال الصور الخمس (`car_tpms_top.png`، `car_hero_eq7.png`، `car_diagnostics_xray.png`، `car_trip_energy.png`، `nav_3d_bg.png`) بملفات RGBA شفافة مع إزالة الإطار والهوامش وتنظيف الزاوية العلوية اليسرى لـ `car_trip_energy.png` وحذف أي ملفات `.jpg` قديمة، والتكيّف مع النهار/الليل عبر `BrandAssetsHelper.kt`.
- **إصلاح `VhalScanner.kt`**: تنسيق قيم المصفوفات (`IntArray`, `LongArray`, `FloatArray`, `DoubleArray`, `BooleanArray`, `ByteArray`, `ShortArray`, `Array<*>`) بشكل مقروء، وتصحيح وسم `0x11200407` إلى `NIGHT_MODE` وإضافة `0x11200402` باسم `PARKING_BRAKE_ON`.
- **ملفات البناء وترقية الإصدار**: إنشاء `settings.gradle` و`build.gradle` و`app/build.gradle` (`versionCode 4`، `versionName "4.0.0"`، `compileSdk 33`، `minSdk 28`، `targetSdk 28`، `Java 17`) و`app/proguard-rules.pro` و`.github/workflows/build-apk.yml`.

## البناء السريع (Build APK)
### عبر GitHub Actions (موصى به)
1. ارفع محتويات مجلد `chery-eq7-launcher` إلى مستودع GitHub.
2. افتح تبويب **Actions** وسيتم بناء ملف APK تلقائياً عبر `.github/workflows/build-apk.yml` (بواسطة Gradle `8.2.1` وJDK `17`).
3. حمّل `app-debug.apk` من Artifacts (`chery-eq7-launcher-v4-debug-apk`).

### عبر Android Studio / Gradle
- `compileSdk 33`, `minSdk 28`, `targetSdk 28`, `Java 17`, `versionCode 4`, `versionName "4.0.0"`.
- افتح مجلد `chery-eq7-launcher` واضغط **Build > Build APK(s)**.

## أوامر ADB المفيدة على Android 9
```bash
# تفعيل النوافذ المدمجة للخرائط
adb shell settings put global enable_freeform_support 1
adb shell settings put global force_resizable_activities 1

# منح صلاحية قراءة الوسائط (نسخة debug تستخدم اللاحقة .debug)
adb shell cmd notification allow_listener com.chery.eq7.launcher.debug/com.chery.eq7.launcher.media.MediaNotificationListener
```

## What's New in v5.0.0
- **8-Tab Dock (removed `CAM` tab):** Cleaner bottom dock (`NAV`, `TRIP`, `TPMS`, `ALERTS`, `MUSIC`, `PHOTOS`, `SLEEP`, `SETTINGS`).
- **Front Camera inside `NAV` column:** Swipe left/right across the NAV panel (or tap `FRONT CAM` / `MAP` toolbar buttons) to switch seamlessly between live Navigation and the Front Camera (`Slot.FRONT`, auto-detecting `LENS_FACING_FRONT`). Embedded map body pans normally without hijacking gestures.
- **Independent Front Camera Slot:** Added 4th camera slot (`cameraFrontId`) in Settings in a `2×2` grid alongside `LEFT`, `RIGHT`, and `REAR`.
- **Camera Priority:** `REAR` (on Gear `R`) → `LEFT` / `RIGHT` (turn signals over side gauges) → `FRONT` (inside `NAV`) → Off.
- **Night-Optimized Artwork (`*_dark.png`):** Automatic switching to dark-blended PNG variants on `#081018` in Night theme via `BrandAssetsHelper.resolveThemedDrawable()`.
- **Luxury OLED Sleep Clock:** Upgraded Sleep Mode overlay to `LuxuryClockView` with battery arc, charging indicator, and OLED burn-in pixel shift.


## What's New in v5.1.0 — Cockpit Gauge & Player Refinement
- **Speed dial:** exact 0–180 km/h scale, numbered every 20 km/h, with 9 minor marks between each numbered step.
- **Motor power dial:** signed -99 to +150 kW display with 0 at 12 o'clock; regeneration is green and power above 45 kW is highlighted red. The needle and glow retain the shared animated gauge style.
- **Battery dial:** labels 0/25/50/75/100, 24 minor marks between major values, four distinct colour bands, and a battery icon whose fill follows live state of charge.
- **Compass:** redesigned metallic compass rose with eight directions, engraved ticks and a live heading medallion.
- **Music player:** album-art-led layout with metadata, visualizer strip and circular icon playback controls instead of rectangular text buttons.
- **Bottom dock:** larger icon-only navigation items with accessible content descriptions.

Build metadata: `versionCode 6`, `versionName 5.1.0`.
