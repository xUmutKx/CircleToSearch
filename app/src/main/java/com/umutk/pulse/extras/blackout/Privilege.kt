package com.umutk.pulse.extras.blackout

import com.umutk.pulse.Shell

/** Commands with shell-level power: root (su) only in the standalone app. */
object Privilege {
    enum class Mode { None, Root, Shizuku }

    class Out(val code: Int, val text: String)

    @Volatile var mode = Mode.None; private set

    fun detect(@Suppress("UNUSED_PARAMETER") prefer: String = "auto"): Mode {
        mode = if (Shell.detectRoot()) Mode.Root else Mode.None
        return mode
    }

    fun run(script: String): Out = when (mode) {
        Mode.Root, Mode.Shizuku -> Out(0, Shell.runRoot(script).trim())
        Mode.None -> Out(-1, "no root")
    }
}
