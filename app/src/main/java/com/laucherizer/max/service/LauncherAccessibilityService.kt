package com.laucherizer.max.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Stub accessibility service. Declared in the manifest with
 * BIND_ACCESSIBILITY_SERVICE + res/xml/accessibility_service.xml.
 *
 * TODO: implement event handling (global actions, window changes, etc.)
 *       only together with the launcher feature that needs it.
 */
class LauncherAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // TODO: implement accessibility event handling. Stub only.
    }

    override fun onInterrupt() {
        // TODO: implement interrupt handling. Stub only.
    }
}
