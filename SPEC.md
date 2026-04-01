# SPEC.md - 汉字识别应用

## 1. Project Overview
- **Project Name**: ChineseOCR
- **Type**: Android Native Application
- **Core Functionality**: 用户输入汉字 -> 拍照 -> 在照片中框选匹配用户输入的汉字

## 2. Technology Stack
- **Language**: Kotlin 1.9.x
- **UI Framework**: Jetpack Compose
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Key Libraries**:
  - CameraX 1.3.0 (相机功能)
  - ML Kit Text Recognition 16.0.0 (文字识别)
  - ML Kit Chinese Module 16.0.0 (中文识别)
  - Compose UI 1.5.x

## 3. Feature List
1. **文字输入**: 文本输入框，用户输入要查找的汉字
2. **相机拍摄**: CameraX 实时预览 + 拍照功能
3. **文字识别**: 使用 ML Kit 离线识别中文
4. **结果框选**: 在照片上用矩形框标记匹配到的文字位置

## 4. UI/UX Design
- **Single Activity**架构，使用Compose导航
- **界面流程**:
  1. 输入页面：文本输入框 + 拍照按钮
  2. 相机页面：CameraX预览 + 拍摄按钮
  3. 结果页面：显示照片+框选标记
- **颜色主题**: 蓝色主色调 (#1976D2)
