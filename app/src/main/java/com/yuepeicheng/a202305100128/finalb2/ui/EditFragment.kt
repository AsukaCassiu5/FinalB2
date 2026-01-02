package com.yuepeicheng.a202305100128.finalb2 // ★ 确认这一行是不是你的包名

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
import com.yuepeicheng.a202305100128.finalb2.R // ★ 确保导入了你的 R 文件
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.viewmodel.NoteViewModel // ★ 确认你的 ViewModel 路径
import com.yuepeicheng.a202305100128.finalb2.databinding.FragmentEditBinding // ★ 对应 fragment_edit.xml
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddFragment : Fragment() {

    // 1. 设置 ViewBinding (对应 fragment_edit.xml)
    private var _binding: FragmentEditBinding? = null
    private val binding get() = _binding!!

    // 2. 设置 ViewModel
    private lateinit var viewModel: NoteViewModel

    // 3. 变量：用来暂存选中的图片路径
    private var currentImageUri: String? = null

    // ★★★ 4. 注册照片选择器 (这一段代码负责打开相册并接收结果) ★★★
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        // 这里的代码会在用户选完图回到 APP 后执行
        if (uri != null) {
            // 用户成功选中了图片
            currentImageUri = uri.toString() // 保存路径

            // 让图片显示出来
            binding.ivSelectedImage.visibility = View.VISIBLE
            binding.ivSelectedImage.setImageURI(uri)
        } else {
            // 用户打开相册但没有选图，直接返回了
            // 这里可以什么都不做
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // 加载布局 fragment_edit.xml
        _binding = FragmentEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 初始化 ViewModel
        viewModel = ViewModelProvider(this).get(NoteViewModel::class.java)

        // ★★★ 5. 点击“添加图片”按钮的逻辑 ★★★
        binding.btnPickImage.setOnClickListener {
            // 启动照片选择器，只显示图片 (ImageOnly)
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        // ★★★ 6. 点击“保存”按钮的逻辑 ★★★
        binding.btnSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString()
        val content = binding.etContent.text.toString()

        // 检查标题是否为空
        if (title.isNotEmpty()) {
            // 创建笔记对象
            val note = Note(
                title = title,
                content = content,
                date = getCurrentTime(), // 使用当前时间
                imagePath = currentImageUri // ★ 把图片路径存入数据库
            )

            // 通过 ViewModel 存入数据库
            viewModel.insert(note)

            Toast.makeText(context, "保存成功！", Toast.LENGTH_SHORT).show()

            // ★★★ 导航回列表页 ★★★
            // 请注意：R.id.action_addFragment_to_listFragment 需要和你的 nav_graph.xml 里的箭头 ID 一致
            // 如果这里报错，请检查你的 navigation 文件夹里的 id
            findNavController().navigate(R.id.pianaction_addFragment_to_listFragment)
        } else {
            Toast.makeText(context, "标题不能为空", Toast.LENGTH_SHORT).show()
        }
    }

    // 获取当前格式化时间的辅助函数
    private fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}