package com.matter.feedapp.domain.model

data class FeedItem(
    val id: String,
    val type: String,           // 卡片类型: text, image, video
    val layoutType: String,     // 排版方式: single, double
    val content: Content,
    val timestamp: Long = System.currentTimeMillis()
)