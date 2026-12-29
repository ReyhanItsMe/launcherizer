package com.laucherizer.max.perm

import android.content.Context
import android.content.Intent
import android.provider.Settings

/**
 * Stub for special-access ("special app access") flows.
 *
 * These accesses cannot be granted through the runtime-permission dialog;
 * the user must grant each one manually on a system Settings screen.
 * This scaffold only defines the Intent actions, intent builders, and
 * boolean-check stubs. Nothing is launched and nothing is checked yet.
 *
 * TODO: implement startActivity(...) calls (with ActivityNotFound handling),
 *       package-URI variants, and the real boolean checks noted per function.
 */
object SpecialAccessHelper {

    // -- Intent action constants (android.provider.Settings) -----------------

    /** Write settings — feature: ubah pengaturan sistem (WRITE_SETTINGS). */
    val ACTION_MANAGE_WRITE_SETTINGS: String = Settings.ACTION_MANAGE_WRITE_SETTINGS

    /** Overlay — feature: overlay dan jendela (SYSTEM_ALERT_WINDOW). */
    val ACTION_MANAGE_OVERLAY_PERMISSION: String = Settings.ACTION_MANAGE_OVERLAY_PERMISSION

    /** Usage access — feature: statistik penggunaan aplikasi (PACKAGE_USAGE_STATS). */
    val ACTION_USAGE_ACCESS_SETTINGS: String = Settings.ACTION_USAGE_ACCESS_SETTINGS

    /** Notification listener — feature: pemberitahuan (BIND_NOTIFICATION_LISTENER_SERVICE). */
    val ACTION_NOTIFICATION_LISTENER_SETTINGS: String =
        Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS

    /** Accessibility — feature: aksesibilitas (BIND_ACCESSIBILITY_SERVICE). */
    val ACTION_ACCESSIBILITY_SETTINGS: String = Settings.ACTION_ACCESSIBILITY_SETTINGS

    /** Default apps — feature: peran HOME / aplikasi default launcher. */
    val ACTION_MANAGE_DEFAULT_APPS_SETTINGS: String =
        Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS

    /** All-files access — feature: penyimpanan (MANAGE_EXTERNAL_STORAGE). */
    val ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION: String =
        Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION

    /** Battery optimization — feature: sistem / baterai (REQUEST_IGNORE_BATTERY_OPTIMIZATIONS). */
    val ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS: String =
        Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS

    // -- Intent builders (stubs) ----------------------------------------------
    // TODO: add package-URI data (e.g. "package:<packageName>") where the
    //       platform supports it, and guard startActivity with try/catch.

    /** TODO: stub — Intent for [ACTION_MANAGE_WRITE_SETTINGS]. */
    fun manageWriteSettingsIntent(context: Context): Intent =
        Intent(ACTION_MANAGE_WRITE_SETTINGS)

    /** TODO: stub — Intent for [ACTION_MANAGE_OVERLAY_PERMISSION]. */
    fun manageOverlayPermissionIntent(context: Context): Intent =
        Intent(ACTION_MANAGE_OVERLAY_PERMISSION)

    /** TODO: stub — Intent for [ACTION_USAGE_ACCESS_SETTINGS]. */
    fun usageAccessSettingsIntent(context: Context): Intent =
        Intent(ACTION_USAGE_ACCESS_SETTINGS)

    /** TODO: stub — Intent for [ACTION_NOTIFICATION_LISTENER_SETTINGS]. */
    fun notificationListenerSettingsIntent(context: Context): Intent =
        Intent(ACTION_NOTIFICATION_LISTENER_SETTINGS)

    /** TODO: stub — Intent for [ACTION_ACCESSIBILITY_SETTINGS]. */
    fun accessibilitySettingsIntent(context: Context): Intent =
        Intent(ACTION_ACCESSIBILITY_SETTINGS)

    /** TODO: stub — Intent for [ACTION_MANAGE_DEFAULT_APPS_SETTINGS]. */
    fun manageDefaultAppsSettingsIntent(context: Context): Intent =
        Intent(ACTION_MANAGE_DEFAULT_APPS_SETTINGS)

    /** TODO: stub — Intent for [ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION]. */
    fun manageAllFilesAccessIntent(context: Context): Intent =
        Intent(ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)

    /** TODO: stub — Intent for [ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS]. */
    fun requestIgnoreBatteryOptimizationsIntent(context: Context): Intent =
        Intent(ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)

    // -- Boolean checks (stubs, always false for now) --------------------------
    // TODO: implement each check with the platform API noted below.

    /** TODO: implement with Settings.System.canWrite(context). Stub. */
    fun canWriteSettings(context: Context): Boolean = false

    /** TODO: implement with Settings.canDrawOverlays(context). Stub. */
    fun canDrawOverlays(context: Context): Boolean = false

    /** TODO: implement with AppOpsManager / PackageManager usage-stats check. Stub. */
    fun hasUsageStatsAccess(context: Context): Boolean = false

    /**
     * TODO: implement by inspecting Settings.Secure enabled notification
     * listeners for this package. Stub.
     */
    fun isNotificationListenerEnabled(context: Context): Boolean = false

    /**
     * TODO: implement by inspecting Settings.Secure enabled accessibility
     * services for LauncherAccessibilityService. Stub.
     */
    fun isAccessibilityServiceEnabled(context: Context): Boolean = false

    /**
     * TODO: implement by resolving the current HOME intent / default role
     * holder vs. this package. Stub.
     */
    fun isDefaultHomeApp(context: Context): Boolean = false

    /** TODO: implement with Environment.isExternalStorageManager(). Stub. */
    fun hasAllFilesAccess(context: Context): Boolean = false

    /**
     * TODO: implement with PowerManager.isIgnoringBatteryOptimizations(pkg).
     * Stub.
     */
    fun isIgnoringBatteryOptimizations(context: Context): Boolean = false
}
