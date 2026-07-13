package com.evolve.todo

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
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
        holder.binding.todoText.text = item.text

        if (item.completed) {
            holder.binding.todoText.paintFlags = holder.binding.todoText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.binding.todoText.alpha = 0.5f
            holder.binding.todoCheckCircle.setImageResource(R.drawable.circle_filled)
        } else {
            holder.binding.todoText.paintFlags = holder.binding.todoText.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.binding.todoText.alpha = 1f
            holder.binding.todoCheckCircle.setImageResource(R.drawable.circle_border)
        }

        holder.binding.todoCheckCircle.setOnClickListener {
            item.completed = !item.completed
            notifyItemChanged(position)
            if (item.completed) {
                onComplete(item, position)
            }
        }

        holder.binding.todoDelete.setOnClickListener {
            onDelete(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = items.size
}
