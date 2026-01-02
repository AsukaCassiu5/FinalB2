package com.yuepeicheng.a202305100128.finalb2.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.databinding.FragmentEditBinding
import com.yuepeicheng.a202305100128.finalb2.viewmodel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.*

class EditFragment : Fragment() {
    private lateinit var binding: FragmentEditBinding
    private val viewModel: NoteViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 点击保存按钮
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val content = binding.etContent.text.toString()

            if (title.isNotEmpty()) {
                val date = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
                val note = Note(title = title, content = content, date = date)
                viewModel.insert(note)
                Toast.makeText(context, "保存成功", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack() // 返回列表页
            } else {
                Toast.makeText(context, "写个标题吧", Toast.LENGTH_SHORT).show()
            }
        }
    }
}