// 确保你的 build.gradle 已经添加了 implementation 'com.github.bumptech.glide:glide:4.16.0'
import com.bumptech.glide.Glide // 记得导入这个

// 在你的 ViewHolder 的 bind 方法里：

fun bind(note: Note) {
    binding.tvTitle.text = note.title
    binding.tvContent.text = note.content
    binding.tvDate.text = note.date

    // ★★★ 处理图片显示 ★★★
    if (note.imagePath != null) {
        // 如果有图片路径，显示 ImageView 并加载
        binding.ivNoteImage.visibility = View.VISIBLE

        Glide.with(itemView.context)
            .load(note.imagePath)
            .into(binding.ivNoteImage)
    } else {
        // 如果没有图片，隐藏 ImageView，防止复用问题
        binding.ivNoteImage.visibility = View.GONE
    }
}