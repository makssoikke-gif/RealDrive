package com.realdrive.app

internal class GameController {
    companion object {
        init {
            System.loadLibrary("realdrive")
        }
    }

    external fun nativeCreate(): Boolean
    external fun nativeUpdate(deltaSeconds: Float)
    external fun nativeDestroy()
}
