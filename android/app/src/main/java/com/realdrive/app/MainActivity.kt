package com.realdrive.app

import android.app.Activity
import android.os.Bundle
import android.view.Choreographer
import android.widget.TextView

class MainActivity : Activity(), Choreographer.FrameCallback {
    private lateinit var controller: GameController
    private var nativeCreated = false
    private var lastFrameNanos = 0L
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        status = TextView(this).apply {
            text = "RealDrive\nNative engine bootstrap"
            textSize = 22f
            setPadding(32, 32, 32, 32)
        }
        setContentView(status)
        controller = GameController()
    }

    override fun onResume() {
        super.onResume()
        if (!nativeCreated) {
            nativeCreated = controller.nativeCreate()
            status.text = if (nativeCreated) {
                "RealDrive\nC++ engine initialized"
            } else {
                "RealDrive\nNative engine initialization failed"
            }
        }
        lastFrameNanos = 0L
        Choreographer.getInstance().postFrameCallback(this)
    }

    override fun doFrame(frameTimeNanos: Long) {
        if (!nativeCreated) return
        val delta = if (lastFrameNanos == 0L) 0f else
            ((frameTimeNanos - lastFrameNanos) / 1_000_000_000.0)
                .toFloat().coerceIn(0f, 0.05f)
        lastFrameNanos = frameTimeNanos
        controller.nativeUpdate(delta)
        Choreographer.getInstance().postFrameCallback(this)
    }

    override fun onPause() {
        Choreographer.getInstance().removeFrameCallback(this)
        if (nativeCreated) {
            controller.nativeDestroy()
            nativeCreated = false
        }
        super.onPause()
    }
}
