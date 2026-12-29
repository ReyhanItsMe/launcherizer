package com.laucherizer.max.receiver

import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent

/**
 * Stub device-admin receiver. Declared in the manifest with
 * BIND_DEVICE_ADMIN + res/xml/device_admin.xml.
 *
 * TODO: implement onEnabled / onDisabled / onPasswordChanged etc. only
 *       together with the lock / reboot feature in DeviceAdminHelper.
 */
class LauncherAdminReceiver : DeviceAdminReceiver() {

    override fun onEnabled(context: Context, intent: Intent) {
        super.onEnabled(context, intent)
        // TODO: implement device-admin-enabled handling. Stub only.
    }

    override fun onDisabled(context: Context, intent: Intent) {
        super.onDisabled(context, intent)
        // TODO: implement device-admin-disabled handling. Stub only.
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        // TODO: implement device-admin broadcast handling. Stub only.
    }
}
