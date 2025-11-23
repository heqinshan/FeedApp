package com.matter.feedapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matter.feedapp.data.repository.FeedRepository
import com.matter.feedapp.domain.model.FeedItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FeedViewModel : ViewModel() {

    private val repository = FeedRepository()

    private val _feedItems = MutableStateFlow<List<FeedItem>>(emptyList())
    val feedItems: StateFlow<List<FeedItem>> = _feedItems.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private var currentPage = 0
    private var hasMore = true

    init {
        loadInitialData()
    }

    fun loadInitialData() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val items = repository.getFeedItems(0)
                _feedItems.value = items
                currentPage = 1
                hasMore = items.isNotEmpty()
            } catch (e: Exception) {
                _errorMessage.value = "加载失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMore() {
        if (_isLoading.value || !hasMore) return

        viewModelScope.launch {
            _isLoading.value = true

            try {
                val newItems = repository.getFeedItems(currentPage)
                if (newItems.isNotEmpty()) {
                    _feedItems.value = _feedItems.value + newItems
                    currentPage++
                } else {
                    hasMore = false
                }
            } catch (e: Exception) {
                _errorMessage.value = "加载更多失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val items = repository.getFeedItems(0)
                _feedItems.value = items
                currentPage = 1
                hasMore = items.isNotEmpty()
            } catch (e: Exception) {
                _errorMessage.value = "刷新失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteItem(itemId: String) {
        viewModelScope.launch {
            try {
                repository.deleteItem(itemId)
                // 从列表中移除
                _feedItems.value = _feedItems.value.filter { it.id != itemId }
            } catch (e: Exception) {
                _errorMessage.value = "删除失败: ${e.message}"
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}