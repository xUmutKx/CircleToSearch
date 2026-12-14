package com.umutk.pulse.ai

import android.content.Context
import android.graphics.Bitmap

/** The text reader of the standalone Circle to Search: ML Kit's Latin model, bundled in the APK. */
object Ocr {
    @Volatile private var engineMade = false
    private val engine: OcrEngine by lazy { engineMade = true; MlKitOcr() }

    suspend fun read(c: Context, bmp: Bitmap): String? = engine.read(c, bmp)

    /** Word boxes for the selectable text; null when nothing could be read. */
    suspend fun words(c: Context, bmp: Bitmap): List<OcrWordBox>? = engine.words(c, bmp)

    fun warmUp() { engine.warmUp() }

    /** Frees the text model until the next read. */
    fun release() { if (engineMade) engine.release() }
}
