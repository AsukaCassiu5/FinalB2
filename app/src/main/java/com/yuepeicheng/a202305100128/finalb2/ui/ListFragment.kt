package com.yuepeicheng.a202305100128.finalb2.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.yuepeicheng.a202305100128.finalb2.R
import com.yuepeicheng.a202305100128.finalb2.databinding.FragmentListBinding
import com.yuepeicheng.a202305100128.finalb2.viewmodel.NoteViewModel

class ListFragment : Fragment() { // 也就是这个大括号开始
    private lateinit var binding: FragmentListBinding
    private val viewModel: NoteViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    // 这个方法必须在 ListFragment 的大括号里面
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 初始化 Adapter，这里定义了点击后的跳转逻辑
        val adapter = NoteAdapter { note ->
            // 1. 打包数据
            val bundle = Bundle().apply {
                putParcelable("note_data", note)
            }
            // 2. 带着数据跳转
            findNavController().navigate(R.id.action_listFragment_to_editFragment, bundle)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.adapter = adapter

        // 观察数据库数据
        viewModel.getAllNotes().observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        // 观察每日一句
        viewModel.quote.observe(viewLifecycleOwner) { text ->
            binding.tvQuote.text = text
        }
        viewModel.fetchQuote()

        // 点击加号按钮（不带数据跳转）
        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_listFragment_to_editFragment)
        }
    }
} // 这是一个大括号结束
