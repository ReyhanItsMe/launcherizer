# Launcherizer

Android **HOME launcher** — scaffold only.

This repository intentionally contains only project structure, the manifest,
permission declarations, and empty/stub components. There is **no functional
launcher UI, no networking code, and no feature logic yet**. Every stub is
marked `TODO` and is meant to be replaced feature-by-feature.

- `namespace` / `applicationId`: `com.laucherizer.max`
- Kotlin, Gradle Kotlin DSL, AGP 8.7.3, JDK 17
- `minSdk 30`, `targetSdk 35`, `compileSdk 35`
- ViewBinding enabled, **Compose not used**
- No dependencies at all (and no network dependencies — `INTERNET` is only a
  manifest declaration)

## Project tree

```text
launcherizer/
├── .gitignore
├── README.md
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── gradlew
├── gradlew.bat
├── keystore.properties.example
├── scripts/
│   └── gen-keystore.sh
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/laucherizer/max/
        │   ├── HomeActivity.kt
        │   ├── perm/
        │   │   ├── DeviceAdminHelper.kt
        │   │   ├── PermissionHelper.kt
        │   │   └── SpecialAccessHelper.kt
        │   ├── receiver/
        │   │   ├── BootReceiver.kt
        │   │   └── LauncherAdminReceiver.kt
        │   └── service/
        │       ├── LauncherAccessibilityService.kt
        │       └── LauncherNotificationService.kt
        └── res/
            ├── drawable/ic_launcher_foreground.xml
            ├── mipmap-anydpi-v26/
            │   ├── ic_launcher.xml
            │   └── ic_launcher_round.xml
            ├── values/
            │   ├── colors.xml
            │   ├── ic_launcher_background.xml
            │   ├── strings.xml
            │   └── themes.xml
            └── xml/
                ├── accessibility_service.xml
                └── device_admin.xml
```

## Prerequisites

- JDK **17** (`java -version` must show 17; `keytool` must be on `PATH`)
- Android SDK with **platform 35** and **build-tools 35**
  (`ANDROID_HOME` set, or `sdk.dir` in a local `local.properties` — never commit it)
- Gradle is **not** required globally: use `./gradlew` (wrapper is committed)

## Build

```bash
# from the project root
./gradlew assembleDebug      # debug APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug       # build + install on a connected device/emulator
./gradlew assembleRelease    # signed release APK (needs the keystore, below)
./gradlew clean
```

### Generate the release keystore

```bash
chmod +x scripts/gen-keystore.sh
./scripts/gen-keystore.sh
```

This creates `secrets/release.jks` with `keytool`
(RSA 2048, validity 10000 days, alias `laucherizer`,
`CN=Laucherizer Dev, O=Laucherizer, C=ID`), refuses to overwrite an existing
file, and prints the keystore as a **single-line base64 string on the last
line of output** — store that as the CI secret `KEYSTORE_BASE64`.

Non-interactive / CI-friendly form:

```bash
KEYSTORE_PASS='your-store-password' KEY_PASS='your-key-password' \
  KEY_ALIAS='laucherizer' ./scripts/gen-keystore.sh
```

`secrets/` and `keystore.properties` are git-ignored. Never commit the `.jks`
file or real passwords.

### Signing configuration

`app/build.gradle.kts` reads, in order, environment variables first and then
`keystore.properties`:

| Value | Env var | `keystore.properties` key |
| --- | --- | --- |
| Store file | `KEYSTORE_FILE` (optional) | `storeFile` |
| Store password | `KEYSTORE_PASS` | `storePassword` |
| Key alias | `KEY_ALIAS` | `keyAlias` |
| Key password | `KEY_PASS` | `keyPassword` |

Local setup:

```bash
cp keystore.properties.example keystore.properties
# edit keystore.properties locally with the real passwords
```

In CI, decode the secret and export the env vars instead of committing a
properties file:

```bash
mkdir -p secrets
printf '%s' "$KEYSTORE_BASE64" | base64 -d > secrets/release.jks
export KEYSTORE_PASS KEY_ALIAS KEY_PASS
./gradlew assembleRelease
```

Release builds use `minifyEnabled true`, `shrinkResources true`, and
`debuggable false`. No password is hardcoded anywhere.

## Manifest / launcher entry points

- `HomeActivity` — `singleTask`, `stateNotNeeded`, `excludeFromRecents`,
  broad `configChanges`, `exported=true`, intent-filter `MAIN + HOME + DEFAULT`.
- `.LauncherEntry` — separate `activity-alias` (`MAIN + LAUNCHER`, enabled)
  targeting `HomeActivity`, so the app also gets a normal launcher icon.
- `LauncherAccessibilityService` — `BIND_ACCESSIBILITY_SERVICE` +
  `@xml/accessibility_service` meta-data.
- `LauncherNotificationService` — `BIND_NOTIFICATION_LISTENER_SERVICE`.
- `BootReceiver` — `BOOT_COMPLETED`.
- `LauncherAdminReceiver` — `BIND_DEVICE_ADMIN` + `@xml/device_admin` meta-data.

All permissions from the specification are declared in
`AndroidManifest.xml`, grouped under comments named after their feature
(layar kunci, overlay, notifikasi, suara/getar, lampu, kamera, mikrofon,
penyimpanan, kontak/telepon, pesan, akun, lokasi, jaringan, perangkat
sekitar, paket aplikasi, launcher, sistem, special access, foreground
service, service permission).

> Several declared permissions are signature/privileged or Play-policy
> restricted (e.g. `QUERY_ALL_PACKAGES`, SMS/call-log, `MANAGE_EXTERNAL_STORAGE`,
> `SYSTEM_ALERT_WINDOW`). They are declarations for the privileged HOME-role
> context this launcher targets — review/remove any the shipped build does
> not actually use.

## Special access that must be requested manually

These cannot be granted via the runtime-permission dialog. Each one opens a
system Settings screen; the user must grant it by hand. The stub helpers are
in `perm/SpecialAccessHelper.kt` and `perm/DeviceAdminHelper.kt`.

| # | Fitur | Izin / akses khusus | Layar Settings yang dibuka (Intent action) | Cara meminta manual | Stub pemeriksa |
| --- | --- | --- | --- | --- | --- |
| 1 | Overlay dan jendela | `SYSTEM_ALERT_WINDOW` | `Settings.ACTION_MANAGE_OVERLAY_PERMISSION` | Settings → Apps → Special app access → Display over other apps → Launcherizer | `SpecialAccessHelper.canDrawOverlays()` |
| 2 | Ubah pengaturan sistem | `WRITE_SETTINGS` | `Settings.ACTION_MANAGE_WRITE_SETTINGS` | Settings → Apps → Special app access → Modify system settings → Launcherizer | `SpecialAccessHelper.canWriteSettings()` |
| 3 | Statistik penggunaan aplikasi | `PACKAGE_USAGE_STATS` | `Settings.ACTION_USAGE_ACCESS_SETTINGS` | Settings → Apps → Special app access → Usage access → Launcherizer | `SpecialAccessHelper.hasUsageStatsAccess()` |
| 4 | Notifikasi (listener) | `BIND_NOTIFICATION_LISTENER_SERVICE` | `Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS` | Settings → Notifications → Device & app notifications → Launcherizer | `SpecialAccessHelper.isNotificationListenerEnabled()` |
| 5 | Aksesibilitas | `BIND_ACCESSIBILITY_SERVICE` | `Settings.ACTION_ACCESSIBILITY_SETTINGS` | Settings → Accessibility → Installed apps → Launcherizer → on | `SpecialAccessHelper.isAccessibilityServiceEnabled()` |
| 6 | Aplikasi default / peran HOME launcher | Peran Home (HOME) | `Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS` | Settings → Apps → Default apps → Home app → Launcherizer | `SpecialAccessHelper.isDefaultHomeApp()` |
| 7 | Penyimpanan / semua file | `MANAGE_EXTERNAL_STORAGE` | `Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION` | Settings → Apps → Special app access → All files access → Launcherizer | `SpecialAccessHelper.hasAllFilesAccess()` |
| 8 | Sistem / baterai (abaikan optimasi baterai) | `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | `Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Settings → Battery → Battery optimization (atau dialog sistem dari intent ini) → Don't optimize → Launcherizer | `SpecialAccessHelper.isIgnoringBatteryOptimizations()` |
| 9 | Device admin / kunci perangkat | `BIND_DEVICE_ADMIN` | `DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN` | Dialog aktivasi device admin "Activate device admin app" → Activate | `DeviceAdminHelper.isAdminActive()` |

Catatan: `SCHEDULE_EXACT_ALARM` juga membuka layar khusus
(`Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM`, Settings → Apps → Special app
access → Alarms & reminders) pada Android 13+, dan `REQUEST_INSTALL_PACKAGES`
membuka "Install unknown apps" — keduanya saat ini hanya berupa deklarasi
izin di manifest, belum ada stub-nya di helper.

## What is intentionally left as TODO

Everything functional. In particular:

- `HomeActivity` — placeholder single `TextView` only; no launcher UI.
- `perm/PermissionHelper.kt` — per-feature runtime permission lists exist,
  but checking/requesting is stubbed (`return false` / no-op).
- `perm/SpecialAccessHelper.kt` — Settings intent constants + builders exist,
  all boolean checks are stubs returning `false`.
- `perm/DeviceAdminHelper.kt` — activation intent exists; active-check,
  `lockNow`, and `reboot` are stubs.
- `service/LauncherAccessibilityService.kt` — empty lifecycle stubs.
- `service/LauncherNotificationService.kt` — empty lifecycle stubs.
- `receiver/BootReceiver.kt`, `receiver/LauncherAdminReceiver.kt` — empty stubs.
- `res/xml/accessibility_service.xml`, `res/xml/device_admin.xml` — minimal
  placeholder configurations to be tightened per feature.
- `res/values/*`, `res/drawable/ic_launcher_foreground.xml` — placeholder
  colors/theme/icon.
- `app/build.gradle.kts` dependencies block — intentionally empty.
