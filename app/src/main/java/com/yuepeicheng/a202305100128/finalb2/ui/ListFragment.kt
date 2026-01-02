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

class ListFragment : Fragment() {
    private lateinit var binding: FragmentListBinding
    private val viewModel: NoteViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = NoteAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.adapter = adapter

        // 观察数据库数据，自动刷新列表
        viewModel.getAllNotes().observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        // 获取每日一句 (Step 2暂时先不显示，防止网络报错，先跑通流程)
        // viewModel.fetchQuote()

        // 点击加号跳转到编辑页
        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_listFragment_to_editFragment)
        }
    }
}