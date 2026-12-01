package io.github.durgesh730b.vedawakeword

import android.content.Context
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.google.appinventor.components.runtime.util.YailList
import java.util.concurrent.atomic.AtomicBoolean

class OpenWakeWord(private val context: Context) {

    private val running = AtomicBoolean(false)
    private var audioRecord: AudioRecord? = null

    fun start() {
        if (running.get()) return

        if (context.checkSelfPermission(
                android.Manifest.permission.RECORD_AUDIO
            ) != android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {
            Log.e("VEDA", "Microphone permission required")
            return
        }

        running.set(true)
        Log.d("VEDA", "Wake word engine started")
    }

    fun stop() {
        running.set(false)
        audioRecord?.release()
        audioRecord = null
    }
}
