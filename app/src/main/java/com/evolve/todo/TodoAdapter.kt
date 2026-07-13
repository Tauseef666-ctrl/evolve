package com.evolve.todo

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.evolve.todo.databinding.ItemTodoBinding

class TodoAdapter(
    private val items: List<TodoItem>,
    private val onComplete: (TodoItem, Int) -> Unit,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context

        holder.binding.todoText.text = item.text

        if (item.category != TodoItem.CATEGORY_ALL) {
            holder.binding.todoCategory.visibility = View.VISIBLE
            holder.binding.todoCategory.text = "${TodoItem.categoryEmoji(item.category)} ${item.category}"
        } else {
            holder.binding.todoCategory.visibility = View.GONE
        }

        holder.binding.todoDifficulty.visibility = View.VISIBLE
        when (item.difficulty) {
            TodoItem.DIFFICULTY_EASY -> {
                holder.binding.todoDifficulty.text = "+${TodoItem.xpForDifficulty(item.difficulty)} XP"
                holder.binding.todoDifficulty.setTextColor(ContextCompat.getColor(ctx, R.color.diff_easy))
            }
            TodoItem.DIFFICULTY_MEDIUM -> {
                holder.binding.todoDifficulty.text = "+${TodoItem.xpForDifficulty(item.difficulty)} XP"
                holder.binding.todoDifficulty.setTextColor(ContextCompat.getColor(ctx, R.color.diff_medium))
            }
            TodoItem.DIFFICULTY_HARD -> {
                holder.binding.todoDifficulty.text = "+${TodoItem.xpForDifficulty(item.difficulty)} XP"
                holder.binding.todoDifficulty.setTextColor(ContextCompat.getColor(ctx, R.color.diff_hard))
            }
        }

        if (item.completed) {
            holder.binding.todoText.paintFlags = holder.binding.todoText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.binding.todoText.alpha = 0.5f
            holder.binding.todoCheckCircle.setImageResource(R.drawable.circle_filled)
            holder.binding.todoDifficulty.alpha = 0.5f
        } else {
            holder.binding.todoText.paintFlags = holder.binding.todoText.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.binding.todoText.alpha = 1f
            holder.binding.todoCheckCircle.setImageResource(R.drawable.circle_border)
            holder.binding.todoDifficulty.alpha = 1f
        }

        holder.binding.todoCheckCircle.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                item.completed = !item.completed
                item.completedAt = if (item.completed) System.currentTimeMillis() else 0L
                notifyItemChanged(pos)
                if (item.completed) {
                    onComplete(item, pos)
                }
            }
        }

        holder.binding.todoDelete.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onDelete(pos)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
