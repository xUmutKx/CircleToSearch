package com.umutk.pulse.extras.keyboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Pulse's keyboard is not in the standalone app: only the two flags Circle to Search reads. */
object KeyboardPrefs {
    var blockCts by mutableStateOf(false)
    var floatSession by mutableStateOf(false)
}
