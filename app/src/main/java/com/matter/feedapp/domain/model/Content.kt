package com.matter.feedapp.domain.model

data class Content(
    val title: String,
    val description: String,
    val imageUrl: String? = null,
    val videoUrl: String? = null
)