package com.laucherizer.max.service

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

/**
 * Stub notification listener service. Declared in the manifest with
 * BIND_NOTIFICATION_LISTENER_SERVICE.
 *
 * TODO: implement notification posted/removed handling (badges, shade,
 *       etc.) only together with the launcher feature that needs it.
 *       Do not read notification content until privacy handling is designed.
 */
class LauncherNotificationService : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        // TODO: implement notification-posted handling. Stub only.
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        // TODO: implement notification-removed handling. Stub only.
    }
}
