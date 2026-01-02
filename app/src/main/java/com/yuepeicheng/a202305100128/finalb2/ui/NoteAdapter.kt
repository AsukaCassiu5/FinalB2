package com.yuepeicheng.a202305100128.finalb2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.databinding.ItemNoteBinding

class NoteAdapter : ListAdapter<Note, NoteAdapter.NoteViewHolder>(WordsComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)
    }

    class NoteViewHolder(private val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note: Note) {
            // 绑定标题、内容、时间
            binding.tvTitle.text = note.title
            binding.tvContent.text = note.content
            binding.tvDate.text = note.date

            // ★★★ 处理图片显示 ★★★
            if (note.imagePath != null) {
                binding.ivNoteImage.visibility = View.VISIBLE
                Glide.with(itemView.context)
                    .load(note.imagePath)
                    .into(binding.ivNoteImage)
            } else {
                binding.ivNoteImage.visibility = View.GONE
            }
        }
    }

    class WordsComparator : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem === newItem
        }

        override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem.id == newItem.id
        }
    }
}