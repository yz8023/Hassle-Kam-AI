# Hassle Kam AI（简体中文汉化版）

基于 [swatker/Hassle-Kam-AI](https://github.com/swatker/Hassle-Kam-AI) 全量简体中文汉化的 Android 哈苏风格专业摄影应用，完整复刻 **Hasselblad XPAN（65:24 宽画幅）** 与 **Hasselblad X2D II（4:3 中画幅）** 双机身操控体验，内置多帧超分（LUNA Engine）、离线 AI 降噪与暗部深邃黑优化，以及 ColorOS 原生 Camera2 Extension 调用支持。

---

## 下载安装

前往 [**Releases 页面**](../../releases) 下载最新正式签名版 APK（`Hassle-Kam-AI-zh-CN-release.apk`）直接安装即可。

- **系统要求**：Android 10+（API 29 及以上；ColorOS / 系统原生夜景扩展需 Android 12+）
- **默认语言**：首次启动默认启用 **简体中文**，可在「**相机设置 → 界面语言**」中随时切换 **自动 / 简体中文 / English / Tiếng Việt**。

---

## 核心特性

### 1. 双机身界面自由切换
- **XPAN 65:24 经典宽画幅**：支持拟物哈苏灰机身与全屏极简取景切换（左上角 `⇄` 按钮），还原胶片负片显影过片动效与机械上弦自拍拨杆（最长 10 秒，带发条音效与刻度震感）。
- **X2D II 4:3 中画幅机身**：在 `XPAN >` 菜单顶部一键切换至哈苏 X2D II 4:3 机身（支持石墨黑灰与**松岭绿**限定配色），配备透视滚轮（EV 曝光补偿 / MF 手动对焦一键切换）、双轴电子水平仪、拟真皮纹手柄与模式速选下拉菜单。

### 2. 四档 AI 降噪与画质增强
- **关闭**：保持纯净光学/ISP 质感。
- **轻度降噪**：柔和净除彩色噪点并保留自然胶片颗粒感。
- **降噪与深邃黑**：后台多帧对齐超分 + OpenGL ES 3.0 / CPU 双后端暗部净黑曲线优化，压制暗部杂色且不抬灰画面。
- **ColorOS（原机 AI）**：在支持的机型与镜头上直接调用系统原生 `EXTENSION_AUTOMATIC` / `EXTENSION_HDR` 算法。
- **后台队列服务**：拍照后转入后台常驻服务处理，取景器左上角实时显示进度，不阻塞连续抓拍。

### 3. LUNA 计算摄影引擎
- **高画质模式（High quality / HQ RAW）**：基于亚像素级 Lucas-Kanade 光流对齐与 2× 超分辨率合成；HQ RAW 支持从 16-bit Bayer RAW 直接解马赛克（黑电平校正、镜头暗角补偿、Hamilton-Adams 插值与影调匹配）。
- **UP 超像素模式**：采集更多帧合成并经 Lanczos-3 抗振铃放大至约 **55.8 MP（12288×4536）**。
- **Night ART（暗光夜景 & 流光快门长曝光）**：
  - **暗光夜景（3 / 5 / 8 / 10 秒）**：支持流式线性空间多帧堆栈、防鬼影权重与局部双边影调映射，或优先调用系统原生夜景扩展。
  - **长曝光**：三脚架实时流式堆栈，随时点击快门提前结束，轻松拍摄车流光轨。
- **Live Art 动态照片**：普通拍照模式下录制快门前后约 3 秒 30fps 动态片段，自动匹配静态成片色彩并支持同步渲染哈苏水印画框，封装为标准 Google Motion Photo JPEG。

### 4. 色彩风格调色盘与 3D LUT
- **内置大师胶片滤镜**：Original、Natural、Portrait、Landscape、XPan Chrome、Golden Hour、Mono、Fuji Film、Leica M9、Vivo Zeiss、Portra 400、Ektar 100、Velvia 50、Tri-X 400、CineStill 800T（含高光红晕 Halation 与胶片颗粒模拟）。
- **二维触控调色盘**：上下调节影调（明亮 ↔ 深沉）、左右调节色彩浓度（清淡 ↔ 浓郁）及滤镜强度（0–100），支持将相机参数（EV / 快门 / ISO / 白平衡 / 对焦）与调色一并保存为自定义滤镜。
- **3D LUT 导入**：支持导入 `.cube` 3D LUT 文件并生成实时取景预览与全分辨率冲印。
- **6 款哈苏风水印画框**：经典白框、画廊留白、参数底栏、标志 + 机型、仅哈苏标志、氛围取色柔光边框，支持自定义机型铭牌文字。

---

## 本地与云端构建

### 方式一：GitHub Actions 自动构建
推送代码或手动触发仓库 **Actions → Build APK** 工作流，即可自动运行单元测试并生成签名 Release APK 产物。

### 方式二：本地命令行构建
环境要求：JDK 17+、Android SDK Platform 34、Gradle 8.7。

```bash
gradle testDebugUnitTest assembleRelease --no-daemon
```

生成的正式签名安装包位于：
`app/build/outputs/apk/release/app-release.apk`（默认使用 `app/xpan-release.keystore` 签名，支持跨版本覆盖安装）。

---

## 致谢与声明

- 上游仓库：[swatker/Hassle-Kam-AI](https://github.com/swatker/Hassle-Kam-AI) · 原始界面设计：Yume. System
- 本项目仅供个人摄影爱好者学习与研究交流使用，“Hasselblad”、“XPAN”、“X2D” 等相关名称与商标归各自权利人所有。
