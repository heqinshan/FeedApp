package com.matter.feedapp.presentation.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.matter.feedapp.databinding.ActivityMainBinding
import com.matter.feedapp.presentation.adapter.FeedAdapter
import com.matter.feedapp.presentation.viewmodel.FeedViewModel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: FeedViewModel by viewModels()
    private lateinit var adapter: FeedAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupSwipeRefresh()
    }

    private fun setupRecyclerView() {
        adapter = FeedAdapter(
            onItemLongClick = { item ->
                // 显示删除确认对话框
                showDeleteConfirmationDialog(item)
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupObservers() {
        // 使用 lifecycleScope 收集 Flow
        lifecycleScope.launch {
            viewModel.feedItems.collect { items ->
                adapter.submitList(items)
            }
        }

        lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.swipeRefresh.isRefreshing = isLoading
            }
        }

        lifecycleScope.launch {
            viewModel.errorMessage.collect { error ->
                error?.let {
                    Toast.makeText(this@MainActivity, it, Toast.LENGTH_SHORT).show()
                    viewModel.clearError()
                }
            }
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }
    }

    private fun showDeleteConfirmationDialog(item: com.matter.feedapp.domain.model.FeedItem) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("删除卡片")
            .setMessage("确定要删除这个卡片吗？")
            .setPositiveButton("删除") { _, _ ->
                viewModel.deleteItem(item.id)
            }
            .setNegativeButton("取消", null)
            .show()
    }
}