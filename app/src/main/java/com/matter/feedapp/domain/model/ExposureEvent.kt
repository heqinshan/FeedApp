package com.matter.feedapp.domain.model

data class ExposureEvent(
    val itemId: String,
    val eventType: ExposureType,
    val timestamp: Long = System.currentTimeMillis()
)

enum class ExposureType {
    APPEAR,         // 卡片露出
    APPEAR_50,      // 露出超过50%
    FULL_APPEAR,    // 完整露出
    DISAPPEAR       // 卡片消失
}