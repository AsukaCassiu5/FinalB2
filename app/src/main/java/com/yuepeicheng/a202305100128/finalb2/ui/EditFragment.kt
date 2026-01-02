package com.yuepeicheng.a202305100128.finalb2.ui

import android.os.Build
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
    private var currentNote: Note? = null // 用来存当前正在编辑的笔记

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. 检查是否有数据传过来 (是点击进来的，还是新建进来的？)
        arguments?.let {
            // 兼容不同安卓版本的获取方式
            currentNote = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.getParcelable("note_data", Note::class.java)
            } else {
                it.getParcelable("note_data")
            }
        }

        // 2. 如果是修改模式，把旧数据显示出来
        currentNote?.let {
            binding.etTitle.setText(it.title)
            binding.etContent.setText(it.content)
            binding.btnSave.text = "更新笔记" // 按钮文字变一下
        }

        // 3. 点击保存
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val content = binding.etContent.text.toString()

            if (title.isNotEmpty()) {
                val date = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())

                // 关键点：如果是修改，要沿用旧的 ID，这样数据库就会更新而不是新建
                val noteId = currentNote?.id ?: 0
                val note = Note(id = noteId, title = title, content = content, date = date)

                viewModel.insert(note) // Room 的 Insert 策略是 Replace，所以 ID 一样会覆盖更新

                Toast.makeText(context, "保存成功", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            } else {
                Toast.makeText(context, "写个标题吧", Toast.LENGTH_SHORT).show()
            }
        }
    }
}