/*
 *
 *  * Copyright (C) 2025 AKS-Labs (original author)
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 */

package com.akslabs.circletosearch.utils

import android.graphics.Bitmap
import android.graphics.BitmapFactory

/**
 * A protected window (banking apps, stories, DRM video) comes back black from the accessibility screenshot.
 * With root the real screen is taken with `screencap`, which sees protected windows on most phones.
 */
internal object SecureShot {
    /**
     * Nothing at all is drawn between the status and navigation bars: the capture was blanked. A dark page with a few
     * lines of writing is mostly black too, so every fourth row is read and one bright pixel keeps the picture.
     */
    fun looksBlank(b: Bitmap): Boolean {
        val w = b.width; val h = b.height
        if (w < 4 || h < 4) return true
        val row = IntArray(w)
        for (y in h * 8 / 100 until h * 92 / 100 step 4) {
            b.getPixels(row, 0, w, 0, y, w, 1)
            for (x in 0 until w step 2) {
                val p = row[x]
                if (((p shr 16) and 0xFF) + ((p shr 8) and 0xFF) + (p and 0xFF) >= 24) return false
            }
        }
        return true
    }

    /** The screen through root's screencap, or null (no root, refused, or blank too). Blocking: call off the main thread. */
    fun viaRoot(): Bitmap? {
        return runCatching {
            val p = ProcessBuilder("su", "-c", "screencap -p").redirectErrorStream(false).start()
            val bytes = p.inputStream.use { it.readBytes() }
            val done = p.waitFor(4, java.util.concurrent.TimeUnit.SECONDS)
            if (!done) { p.destroy(); return null }
            if (bytes.size < 64) return null
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.let { if (looksBlank(it)) { it.recycle(); null } else it }
        }.getOrNull()
    }
}
