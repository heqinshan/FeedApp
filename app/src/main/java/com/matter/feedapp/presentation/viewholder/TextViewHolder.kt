package com.matter.feedapp.presentation.viewholder

import androidx.recyclerview.widget.RecyclerView
import com.matter.feedapp.databinding.ItemFeedTextBinding
import com.matter.feedapp.domain.model.FeedItem

class TextViewHolder(
    private val binding: ItemFeedTextBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(item: FeedItem) {
        binding.textTitle.text = item.content.title
        binding.textDescription.text = item.content.description

        // 根据布局类型设置不同的样式
        val layoutParams = binding.cardView.layoutParams as RecyclerView.LayoutParams
        when (item.layoutType) {
            "single" -> {
                // 单列样式 - 占满宽度
                layoutParams.width = RecyclerView.LayoutParams.MATCH_PARENT
            }
            "double" -> {
                // 双列样式 - 占一半宽度
                val parentWidth = (binding.root.parent as? RecyclerView)?.width ?: 0
                layoutParams.width = if (parentWidth > 0) (parentWidth / 2) - 24 else RecyclerView.LayoutParams.WRAP_CONTENT
            }
        }
        binding.cardView.layoutParams = layoutParams
    }
}