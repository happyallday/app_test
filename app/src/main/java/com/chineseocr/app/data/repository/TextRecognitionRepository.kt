package com.chineseocr.app.data.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.RectF
import com.chineseocr.app.data.model.TextBlock
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.google.mlkit.vision.text.cn ChineseTextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class TextRecognitionRepository(private val context: Context) {

    private val recognizer: TextRecognizer = TextRecognition.getClient(
        ChineseTextRecognizerOptions.Builder()
            .build()
    )

    suspend fun recognizeText(imagePath: String, targetChars: String): List<TextBlock> {
        return withContext(Dispatchers.IO) {
            val bitmap = BitmapFactory.decodeFile(imagePath)
            val inputImage = InputImage.fromBitmap(bitmap, 0)
            
            val result = suspendCancellableCoroutine { continuation ->
                recognizer.process(inputImage)
                    .addOnSuccessListener { visionText ->
                        continuation.resume(visionText)
                    }
                    .addOnFailureListener { e ->
                        continuation.resumeWithException(e)
                    }
            }

            val targetCharSet = targetChars.toSet()
            val matchedBlocks = mutableListOf<TextBlock>()

            for (block in result.textBlocks) {
                for (line in block.lines) {
                    for (element in line.elements) {
                        val elementText = element.text
                        val matchedChars = elementText.toCharArray().filter { it in targetCharSet }
                        
                        if (matchedChars.isNotEmpty()) {
                            val boundingBox = element.boundingBox
                            if (boundingBox != null) {
                                matchedBlocks.add(
                                    TextBlock(
                                        text = elementText,
                                        boundingBox = RectF(
                                            boundingBox.left.toFloat(),
                                            boundingBox.top.toFloat(),
                                            boundingBox.right.toFloat(),
                                            boundingBox.bottom.toFloat()
                                        ),
                                        matchedChars = matchedChars
                                    )
                                )
                            }
                        }
                    }
                }
            }

            matchedBlocks
        }
    }

    fun close() {
        recognizer.close()
    }
}
