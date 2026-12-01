
package io.github.durgesh730b.vedawakeword

import android.content.Context
import com.google.appinventor.components.annotations.Extension
import com.google.appinventor.components.annotations.SimpleFunction
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent
import com.google.appinventor.components.runtime.ComponentContainer

@Extension(
    description = "VEDA Wake Word Extension",
    icon = "icon.png"
)
class VedaWakeWord(
    private val container: ComponentContainer
) : AndroidNonvisibleComponent(container.`$form`()) {

    private var engine: OpenWakeWord? = null

    @SimpleFunction(description = "Start the wake word engine")
    fun StartListening() {
        if (engine == null) {
            engine = OpenWakeWord(container.`$context`())
        }
        engine?.start()
    }

    @SimpleFunction(description = "Stop the wake word engine")
    fun StopListening() {
        engine?.stop()
    }
}
