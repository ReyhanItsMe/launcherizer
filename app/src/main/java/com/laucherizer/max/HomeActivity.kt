package com.laucherizer.max

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

/**
 * Stub HOME activity.
 *
 * Scaffold only: shows at most one placeholder [TextView]. No launcher UI,
 * no app list, no gestures, no wallpaper handling.
 *
 * TODO: replace placeholder with the real launcher UI (layout + ViewBinding),
 *       handle onNewIntent / HOME re-entry, and the default-home role flow.
 */
class HomeActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO: real launcher UI is intentionally NOT implemented in this scaffold.
        // Placeholder only — a single TextView, no layout file, no feature logic.
        setContentView(
            TextView(this).apply {
                text = getString(R.string.app_name)
            }
        )
    }

    // TODO: override onNewIntent() for HOME re-press handling.
    // TODO: override onUserLeaveHint() for Home-button behaviour.
}
