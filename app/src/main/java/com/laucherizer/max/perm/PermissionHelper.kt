package com.laucherizer.max.perm

import android.Manifest
import android.app.Activity
import android.content.Context

/**
 * Stub for runtime-permission declarations per feature.
 *
 * Scaffold only. Every function is a TODO stub: no permission is actually
 * checked or requested yet, and no rationale / result handling exists.
 *
 * Note: special-access permissions (overlay, usage stats, all-files, write
 * settings, notification listener, accessibility, device admin, ...) are
 * NOT runtime permissions and do not belong here — see
 * [SpecialAccessHelper] and DeviceAdminHelper.
 */
object PermissionHelper {

    // Layar kunci
    val lockScreenPermissions: List<String> = listOf(
        Manifest.permission.DISABLE_KEYGUARD
    )

    // Notifikasi
    val notificationPermissions: List<String> = listOf(
        Manifest.permission.POST_NOTIFICATIONS,
        Manifest.permission.ACCESS_NOTIFICATION_POLICY
    )

    // Suara dan getar
    val audioPermissions: List<String> = listOf(
        Manifest.permission.MODIFY_AUDIO_SETTINGS,
        Manifest.permission.VIBRATE
    )

    // Lampu
    val flashlightPermissions: List<String> = listOf(
        // No Manifest.permission constant exists for FLASHLIGHT in SDK 35.
        "android.permission.FLASHLIGHT"
    )

    // Kamera
    val cameraPermissions: List<String> = listOf(
        Manifest.permission.CAMERA
    )

    // Mikrofon
    val microphonePermissions: List<String> = listOf(
        Manifest.permission.RECORD_AUDIO
    )

    // Penyimpanan
    val storagePermissions: List<String> = listOf(
        Manifest.permission.READ_MEDIA_IMAGES,
        Manifest.permission.READ_MEDIA_VIDEO,
        Manifest.permission.READ_MEDIA_AUDIO,
        Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
        // MANAGE_EXTERNAL_STORAGE is special access, see SpecialAccessHelper.
    )

    // Kontak dan telepon
    val contactsAndPhonePermissions: List<String> = listOf(
        Manifest.permission.READ_CONTACTS,
        Manifest.permission.READ_CALL_LOG,
        Manifest.permission.CALL_PHONE,
        Manifest.permission.READ_PHONE_STATE
    )

    // Pesan
    val smsPermissions: List<String> = listOf(
        Manifest.permission.READ_SMS,
        Manifest.permission.RECEIVE_SMS,
        Manifest.permission.SEND_SMS
    )

    // Akun
    val accountPermissions: List<String> = listOf(
        Manifest.permission.GET_ACCOUNTS
    )

    // Lokasi
    val locationPermissions: List<String> = listOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_BACKGROUND_LOCATION
    )

    // Jaringan
    val networkPermissions: List<String> = listOf(
        Manifest.permission.INTERNET,
        Manifest.permission.ACCESS_NETWORK_STATE,
        Manifest.permission.ACCESS_WIFI_STATE,
        Manifest.permission.CHANGE_WIFI_STATE
    )

    // Perangkat sekitar
    val nearbyDevicePermissions: List<String> = listOf(
        Manifest.permission.BLUETOOTH_CONNECT,
        Manifest.permission.BLUETOOTH_SCAN,
        Manifest.permission.NEARBY_WIFI_DEVICES
    )

    // Sistem
    val systemPermissions: List<String> = listOf(
        Manifest.permission.WAKE_LOCK,
        // No Manifest.permission constant exists for this permission in SDK 35;
        // it is a special-access permission, see SpecialAccessHelper.
        "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS",
        Manifest.permission.SCHEDULE_EXACT_ALARM,
        Manifest.permission.USE_EXACT_ALARM,
        Manifest.permission.USE_BIOMETRIC
    )

    /**
     * All permissions this launcher expects to ask for at runtime / declare.
     * TODO: keep this in sync with the per-feature lists above and with
     * AndroidManifest.xml (special-access permissions are declared there and
     * handled by SpecialAccessHelper, not by a runtime dialog).
     */
    val allRuntimePermissions: List<String> =
        lockScreenPermissions +
            notificationPermissions +
            audioPermissions +
            flashlightPermissions +
            cameraPermissions +
            microphonePermissions +
            storagePermissions +
            contactsAndPhonePermissions +
            smsPermissions +
            accountPermissions +
            locationPermissions +
            networkPermissions +
            nearbyDevicePermissions +
            systemPermissions

    /**
     * TODO: implement — check every permission in [permissions] with
     * Context.checkSelfPermission (minSdk 30, no AndroidX needed) and
     * return true only if all are granted.
     */
    fun hasAllPermissions(context: Context, permissions: List<String>): Boolean {
        // TODO: implement permission check. Stub only.
        return false
    }

    /** TODO: implement — convenience wrapper over [hasAllPermissions]. */
    fun hasAllRuntimePermissions(context: Context): Boolean {
        // TODO: implement. Stub only.
        return false
    }

    /**
     * TODO: implement — request [permissions] in stages (one feature group at
     * a time), show rationale where required, and handle
     * onRequestPermissionsResult in the calling Activity.
     */
    fun requestPermissions(activity: Activity, permissions: List<String>, requestCode: Int) {
        // TODO: implement staged runtime-permission request. Stub only.
    }

    /** TODO: implement — sequential/staged request of [allRuntimePermissions]. */
    fun requestAllRuntimePermissionsInStages(activity: Activity, requestCode: Int) {
        // TODO: implement staged request. Stub only.
    }
}
