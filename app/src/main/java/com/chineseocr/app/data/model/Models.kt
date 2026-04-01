package com.chineseocr.app.data.model

import android.graphics.RectF

data class TextBlock(
    val text: String,
    val boundingBox: RectF,
    val matchedChars: List<Char>
)

data class RecognitionResult(
    val originalImagePath: String,
    val matchedBlocks: List<TextBlock>,
    val allText: String
)
