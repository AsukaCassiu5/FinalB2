package com.yuepeicheng.a202305100128.finalb2.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.yuepeicheng.a202305100128.finalb2.R
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.viewmodel.NoteViewModel
import com.yuepeicheng.a202305100128.finalb2.databinding.FragmentEditBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EditFragment : Fragment() {

    private var _binding: FragmentEditBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: NoteViewModel
    private var currentImageUri: String? = null

    // 照片选择器回调
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            currentImageUri = uri.toString()
            binding.ivSelectedImage.visibility = View.VISIBLE
            binding.ivSelectedImage.setImageURI(uri)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(NoteViewModel::class.java)

        // 点击选图
        binding.btnPickImage.setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        // 点击保存
        binding.btnSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString()
        val content = binding.etContent.text.toString()

        if (title.isNotEmpty()) {
            val note = Note(
                title = title,
                content = content,
                date = getCurrentTime(),
                imagePath = currentImageUri
            )

            viewModel.insert(note)
            Toast.makeText(context, "保存成功！", Toast.LENGTH_SHORT).show()

            // ★ 如果这里报红，请去 nav_graph.xml 确认箭头 ID 是什么
            // 常见名字：action_editFragment_to_listFragment 或 action_addFragment_to_listFragment
            findNavController().navigate(R.id.action_editFragment_to_listFragment)
        } else {
            Toast.makeText(context, "标题不能为空", Toast.LENGTH_SHORT).show()
        }
    } // <--- 这里的 saveNote 结束大括号不能少！

    private fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

} // <--- 这个是整个 Class 的结束大括号，绝对不能少！