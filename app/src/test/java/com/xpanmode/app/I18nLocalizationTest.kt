package com.xpanmode.app

import com.xpanmode.app.ai.AiEnhanceLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class I18nLocalizationTest {

    @Test
    fun simplifiedChineseModeTranslatesCoreAndAiStrings() {
        I18n.init(I18n.ZH)
        assertEquals("滤镜", tr("Bộ lọc"))
        assertEquals("相机设置", tr("Cài đặt"))
        assertEquals("完成", tr("Xong"))
        assertEquals("AI 降噪与锐化：降噪与深邃黑", tr("AI Mịn & Nét: {0}", AiEnhanceLevel.STRONG.title))
        assertEquals("深邃", AiEnhanceLevel.STRONG.shortTitle)
        assertEquals("处理中 65%", tr("Xử lý {0}%", 65))
    }

    @Test
    fun englishAndVietnameseModesRemainFunctional() {
        I18n.init(I18n.EN)
        assertEquals("Settings", tr("Cài đặt"))
        assertEquals("Done", tr("Xong"))
        assertEquals("Denoise & Deep Black", AiEnhanceLevel.STRONG.title)

        I18n.init(I18n.VI)
        assertEquals("Cài đặt", tr("Cài đặt"))
        assertEquals("Xong", tr("Xong"))
        assertEquals("Khử nhiễu & Đen sâu", AiEnhanceLevel.STRONG.title)

        // Restore default ZH
        I18n.init(I18n.ZH)
    }
}
