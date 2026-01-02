package com.yuepeicheng.a202305100128.finalb2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.databinding.ItemNoteBinding

// 构造函数里增加了一个 onClick 参数
class NoteAdapter(private val onClick: (Note) -> Unit) :
    ListAdapter<Note, NoteAdapter.NoteViewHolder>(DiffCallback) {

    class NoteViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = getItem(position)
        holder.binding.tvTitle.text = note.title
        holder.binding.tvDate.text = note.date

        if (note.imageUri != null) {
            holder.binding.ivThumb.visibility = View.VISIBLE
            Glide.with(holder.itemView).load(note.imageUri).into(holder.binding.ivThumb)
        } else {
            holder.binding.ivThumb.visibility = View.GONE
        }

        // ★★★ 核心代码：点击时，把当前这个 note 传出去
        holder.itemView.setOnClickListener {
            onClick(note)
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Note>() {
            override fun areItemsTheSame(old: Note, new: Note) = old.id == new.id
            override fun areContentsTheSame(old: Note, new: Note) = old == new
        }
    }
}