package com.yuepeicheng.a202305100128.finalb2.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.yuepeicheng.a202305100128.finalb2.R
import com.yuepeicheng.a202305100128.finalb2.adapter.NoteAdapter
import com.yuepeicheng.a202305100128.finalb2.databinding.FragmentListBinding
import com.yuepeicheng.a202305100128.finalb2.viewmodel.NoteViewModel

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: NoteViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(context)

        // ★★★ 核心修改：在这里定义点击后发生什么 ★★★
        val adapter = NoteAdapter { note ->
            // 1. 创建包裹
            val bundle = Bundle()
            bundle.putString("title", note.title)
            bundle.putString("content", note.content)
            bundle.putString("image", note.imagePath)

            // 2. 带着包裹跳转到编辑页 (注意 ID 要和 navigation 里的一致)
            findNavController().navigate(R.id.action_listFragment_to_editFragment, bundle)
        }

        recyclerView.adapter = adapter

        viewModel = ViewModelProvider(this).get(NoteViewModel::class.java)
        viewModel.allNotes.observe(viewLifecycleOwner) { notes ->
            notes.let { adapter.submitList(it) }
        }

        binding.fab.setOnClickListener {
            findNavController().navigate(R.id.action_listFragment_to_editFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}