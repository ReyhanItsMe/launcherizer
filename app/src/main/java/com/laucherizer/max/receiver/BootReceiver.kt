package com.laucherizer.max.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Stub boot receiver. Declared in the manifest for BOOT_COMPLETED.
 *
 * TODO: implement post-boot work (e.g. ensuring the default-home role,
 *       rescheduling exact alarms) — Android 12+ background-start limits
 *       apply; do not start UI from here.
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        // TODO: handle Intent.ACTION_BOOT_COMPLETED only. Stub only.
    }
}
