package com.matter.feedapp.data.repository

import com.matter.feedapp.domain.model.Content
import com.matter.feedapp.domain.model.FeedItem
import kotlinx.coroutines.delay

class FeedRepository {

    // 模拟网络请求获取数据
    suspend fun getFeedItems(page: Int, pageSize: Int = 10): List<FeedItem> {
        // 模拟网络延迟
        delay(1000)

        return if (page < 5) {
            // 生成模拟数据
            generateMockData(page, pageSize)
        } else {
            emptyList() // 模拟没有更多数据
        }
    }

    private fun generateMockData(page: Int, pageSize: Int): List<FeedItem> {
        val items = mutableListOf<FeedItem>()
        val startIndex = page * pageSize

        for (i in 0 until pageSize) {
            val index = startIndex + i
            val type = when (index % 3) {
                0 -> "text"
                1 -> "image"
                2 -> "video"
                else -> "text"
            }

            val layoutType = if (index % 2 == 0) "single" else "double"

            items.add(
                FeedItem(
                    id = "item_$index",
                    type = type,
                    layoutType = layoutType,
                    content = Content(
                        title = "卡片标题 $index",
                        description = "这是第 $index 个卡片的描述内容，包含一些有趣的文字信息。",
                        imageUrl = if (type == "image") "https://picsum.photos/400/300?random=$index" else null,
                        videoUrl = if (type == "video") "https://example.com/video/$index" else null
                    )
                )
            )
        }

        return items
    }

    // 删除卡片
    suspend fun deleteItem(itemId: String): Boolean {
        delay(500) // 模拟网络请求
        return true
    }
}