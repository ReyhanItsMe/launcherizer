package com.laucherizer.max.perm

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent

/**
 * Stub for device-admin flows.
 *
 * Scaffold only: defines the activation intent, an active-check stub, and
 * lock / reboot stubs. No policy is enforced and nothing is locked,
 * rebooted, or wiped.
 *
 * TODO: implement with DevicePolicyManager + LauncherAdminReceiver,
 *       including the activation result handling in the calling Activity.
 */
object DeviceAdminHelper {

    /** Feature: kunci perangkat / device admin (BIND_DEVICE_ADMIN). */
    val ACTION_ADD_DEVICE_ADMIN: String = DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN

    /** Extra key carrying the admin component, see [DevicePolicyManager.EXTRA_DEVICE_ADMIN]. */
    val EXTRA_DEVICE_ADMIN: String = DevicePolicyManager.EXTRA_DEVICE_ADMIN

    /**
     * TODO: stub — build the ACTION_ADD_DEVICE_ADMIN activation Intent for
     * [adminComponent], including EXTRA_DEVICE_ADMIN (and optional rationale
     * extra) for the user-facing activation screen.
     */
    fun createAddDeviceAdminIntent(context: Context, adminComponent: ComponentName): Intent =
        Intent(ACTION_ADD_DEVICE_ADMIN).apply {
            putExtra(EXTRA_DEVICE_ADMIN, adminComponent)
        }

    /** TODO: stub — convenience overload taking the receiver class. */
    fun createAddDeviceAdminIntent(context: Context, receiverClass: Class<*>): Intent {
        // TODO: implement ComponentName(context, receiverClass) wiring. Stub.
        return Intent(ACTION_ADD_DEVICE_ADMIN)
    }

    /**
     * TODO: implement with DevicePolicyManager.isAdminActive(adminComponent).
     * Stub.
     */
    fun isAdminActive(context: Context, adminComponent: ComponentName): Boolean = false

    /** TODO: implement with DevicePolicyManager.isAdminActive(...) for the receiver. Stub. */
    fun isAdminActive(context: Context, receiverClass: Class<*>): Boolean = false

    /**
     * TODO: implement with DevicePolicyManager.lockNow() after verifying the
     * app is an active device admin. Stub — does NOT lock anything.
     */
    fun lockNow(context: Context, adminComponent: ComponentName) {
        // TODO: implement device lock. Stub only.
    }

    /**
     * TODO: implement with DevicePolicyManager.reboot(adminComponent) after
     * verifying admin status and required permissions. Stub — does NOT reboot.
     */
    fun reboot(context: Context, adminComponent: ComponentName) {
        // TODO: implement device reboot. Stub only.
    }
}
