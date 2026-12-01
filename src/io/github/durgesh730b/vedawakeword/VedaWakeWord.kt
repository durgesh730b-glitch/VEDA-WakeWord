
package io.github.durgesh730b.vedawakeword

import android.Manifest
import android.util.Log
import com.google.appinventor.components.annotations.Extension
import com.google.appinventor.components.annotations.SimpleFunction
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent
import com.google.appinventor.components.runtime.ComponentContainer
import com.google.appinventor.components.runtime.PermissionResultHandler

@Extension(
    description = "VEDA Wake Word Extension",
    icon = "icon.png"
)
class VedaWakeWord(
    private val container: ComponentContainer
) : AndroidNonvisibleComponent(container.`$form`()) {

    private var engine: OpenWakeWord? = null

    @SimpleFunction(description = "Request microphone permission and start")
    fun StartListening() {
        container.`$form`().askPermission(
            Manifest.permission.RECORD_AUDIO,
            object : PermissionResultHandler {
                override fun HandlePermissionResponse(
                    permission: String,
                    granted: Boolean
                ) {
                    if (granted) {
                        if (engine == null) {
                            engine = OpenWakeWord(container.`$context`())
                        }
                        engine?.start()
                    } else {
                        Log.e("VEDA", "Microphone permission denied")
                    }
                }
            }
        )
    }

    @SimpleFunction(description = "Stop listening")
    fun StopListening() {
        engine?.stop()
    }
}
