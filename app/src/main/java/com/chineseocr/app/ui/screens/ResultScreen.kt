package com.chineseocr.app.ui.screens

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.chineseocr.app.data.model.TextBlock
import com.chineseocr.app.data.repository.TextRecognitionRepository
import kotlinx.coroutines.launch
import java.io.File
import java.net.URLDecoder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(navController: NavController, searchText: String, encodedImagePath: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    val imagePath = remember(encodedImagePath) {
        URLDecoder.decode(encodedImagePath, "UTF-8")
    }
    
    var matchedBlocks by remember { mutableStateOf<List<TextBlock>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var imageSize by remember { mutableStateOf(IntSize.Zero) }
    var originalImageSize by remember { mutableStateOf(IntSize.Zero) }

    LaunchedEffect(imagePath) {
        scope.launch {
            val repository = TextRecognitionRepository(context)
            try {
                matchedBlocks = repository.recognizeText(imagePath, searchText)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }

    val bitmap = remember(imagePath) {
        BitmapFactory.decodeFile(imagePath)
    }

    LaunchedEffect(bitmap) {
        if (bitmap != null) {
            originalImageSize = IntSize(bitmap.width, bitmap.height)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("识别结果") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack("input", false) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "返回")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("正在识别文字...")
                    }
                }
            } else {
                val resultText = if (matchedBlocks.isEmpty()) {
                    "未找到 \"$searchText\""
                } else {
                    "找到 ${matchedBlocks.size} 处匹配"
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (matchedBlocks.isEmpty()) 
                            MaterialTheme.colorScheme.errorContainer
                        else 
                            MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Text(
                        text = resultText,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (matchedBlocks.isEmpty())
                            MaterialTheme.colorScheme.onErrorContainer
                        else
                            MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .onSizeChanged { imageSize = it }
                ) {
                    if (bitmap != null) {
                        val imageBitmap = bitmap.asImageBitmap()
                        
                        Canvas(modifier = Modifier.fillMaxSize()) {
                        }

                        Image(
                            bitmap = imageBitmap,
                            contentDescription = "拍摄的照片",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )

                        if (originalImageSize.width > 0 && imageSize.width > 0) {
                            val scaleX = imageSize.width.toFloat() / originalImageSize.width
                            val scaleY = imageSize.height.toFloat() / originalImageSize.height
                            val scale = minOf(scaleX, scaleY)

                            Canvas(modifier = Modifier.fillMaxSize()) {
                                matchedBlocks.forEach { block ->
                                    val left = block.boundingBox.left * scale
                                    val top = block.boundingBox.top * scale
                                    val right = block.boundingBox.right * scale
                                    val bottom = block.boundingBox.bottom * scale

                                    drawRect(
                                        color = Color.Red.copy(alpha = 0.5f),
                                        topLeft = Offset(left, top),
                                        size = androidx.compose.ui.geometry.Size(
                                            right - left,
                                            bottom - top
                                        ),
                                        style = Stroke(width = 4f)
                                    )
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomCenter),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { navController.popBackStack("input", false) }
                        ) {
                            Text("重新识别")
                        }
                    }
                }
            }
        }
    }
}
