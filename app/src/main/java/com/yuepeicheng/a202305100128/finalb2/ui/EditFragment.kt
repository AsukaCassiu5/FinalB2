package com.yuepeicheng.a202305100128.finalb2.ui

import android.net.Uri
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

        // ★★★ 核心修改：检查有没有传过来的数据（查看模式） ★★★
        val oldTitle = arguments?.getString("title")
        val oldContent = arguments?.getString("content")
        val oldImage = arguments?.getString("image")

        if (oldTitle != null) {
            // 如果有数据，填入输入框
            binding.etTitle.setText(oldTitle)
            binding.etContent.setText(oldContent)

            if (oldImage != null) {
                currentImageUri = oldImage
                binding.ivSelectedImage.visibility = View.VISIBLE
                binding.ivSelectedImage.setImageURI(Uri.parse(oldImage))
            }
        }
        // ★★★ 结束 ★★★

        binding.btnPickImage.setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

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

            findNavController().navigate(R.id.action_editFragment_to_listFragment)
        } else {
            Toast.makeText(context, "标题不能为空", Toast.LENGTH_SHORT).show()
        }
    }

    private fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}