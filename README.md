# 汉字识别应用 (ChineseOCR)

一个安卓应用，用户输入汉字后拍照，应用自动在照片中识别并框选匹配的汉字。

## 功能特性

- **文字输入**: 支持输入任意汉字
- **相机拍照**: 使用 CameraX 实现相机预览和拍照
- **文字识别**: 使用 ML Kit Text Recognition v2 进行中文 OCR 识别
- **结果框选**: 在照片上用红色矩形框标记匹配到的汉字位置

## 技术栈

- **语言**: Kotlin
- **UI框架**: Jetpack Compose
- **相机**: CameraX 1.3.0
- **文字识别**: ML Kit Text Recognition v2
- **最低SDK**: 24 (Android 7.0)
- **目标SDK**: 34 (Android 14)

## 项目结构

```
ChineseOCR/
├── app/
│   ├── src/main/
│   │   ├── java/com/chineseocr/app/
│   │   │   ├── MainActivity.kt          # 应用入口
│   │   │   ├── Navigation.kt            # 导航管理
│   │   │   ├── data/
│   │   │   │   ├── model/Models.kt       # 数据模型
│   │   │   │   └── repository/           # 文字识别仓库
│   │   │   └── ui/
│   │   │       ├── screens/              # 三个界面
│   │   │       │   ├── InputScreen.kt    # 汉字输入
│   │   │   │   ├── CameraScreen.kt      # 相机拍照
│   │   │   │   └── ResultScreen.kt       # 结果显示
│   │   │       └── theme/Theme.kt        # 主题
│   │   └── res/                          # 资源文件
│   └── build.gradle                      # 应用级构建配置
├── build.gradle                          # 项目级构建配置
├── settings.gradle                        # 项目设置
├── gradle.properties                     # Gradle 属性
└── SPEC.md                               # 开发规范文档
```

## 使用流程

1. **输入界面**: 在文本框中输入要查找的汉字
2. **拍照界面**: 点击拍照按钮拍摄照片
3. **结果界面**: 查看识别结果，匹配的文字会用红色框标记

## 依赖库

```gradle
// CameraX
implementation 'androidx.camera:camera-core:1.3.0'
implementation 'androidx.camera:camera-camera2:1.3.0'
implementation 'androidx.camera:camera-lifecycle:1.3.0'
implementation 'androidx.camera:camera-view:1.3.0'

// ML Kit Text Recognition
implementation 'com.google.mlkit:text-recognition:16.0.0-beta6'

// Compose
implementation platform('androidx.compose:compose-bom:2023.10.01')
implementation 'androidx.compose.ui:ui'
implementation 'androidx.compose.material3:material3'
implementation 'androidx.navigation:navigation-compose:2.7.5'

// Permissions
implementation 'com.google.accompanist:accompanist-permissions:0.32.0'
```

## 构建APK

```bash
export ANDROID_HOME=/opt/android-sdk
./gradlew assembleDebug
```

APK 输出位置: `app/build/outputs/apk/debug/app-debug.apk`

## 注意事项

- 需要相机权限
- 首次使用需要下载 ML Kit 模型（约20MB）
- 应用会自动识别照片中的中文文字

## 开发信息

- 开发日期: 2026年4月
- 开发环境: JDK 21, Gradle 8.4, Android SDK 34
