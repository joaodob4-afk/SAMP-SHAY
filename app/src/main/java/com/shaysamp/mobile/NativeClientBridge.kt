package com.shaysamp.mobile

/**
 * Boundary between the Kotlin Android interface and the original SAMP SHAY
 * native runtime. This bootstrap deliberately does not load or modify GTA files.
 */
internal object NativeClientBridge {
    init {
        System.loadLibrary("sampshay_native")
    }

    external fun nativeBuildStatus(): String
}
