package com.evolve.todo

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.evolve.todo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var todoAdapter: TodoAdapter
    private val todoList = mutableListOf<TodoItem>()
    private var level = 1
    private var xp = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupTodoList()
        setupInput()
        loadProgress()
    }

    private fun setupTodoList() {
        todoAdapter = TodoAdapter(todoList,
            onComplete = { item, position ->
                todoList.removeAt(position)
                todoAdapter.notifyItemRemoved(position)
                addXP(10)
                saveProgress()
            },
            onDelete = { position ->
                todoList.removeAt(position)
                todoAdapter.notifyItemRemoved(position)
                saveProgress()
            }
        )
        binding.todoList.layoutManager = LinearLayoutManager(this)
        binding.todoList.adapter = todoAdapter
    }

    private fun setupInput() {
        binding.todoInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val text = binding.todoInput.text.toString().trim()
                if (text.isNotEmpty()) {
                    todoList.add(TodoItem(text))
                    todoAdapter.notifyItemInserted(todoList.size - 1)
                    binding.todoInput.text.clear()
                    addXP(5)
                    saveProgress()
                }
                true
            } else false
        }
    }

    private fun addXP(amount: Int) {
        xp += amount
        val xpNeeded = level * 50
        if (xp >= xpNeeded) {
            xp -= xpNeeded
            level++
            showCelebration()
        }
        updateProgressDisplay()
    }

    private fun updateProgressDisplay() {
        val dailyProgress = (xp.toFloat() / (level * 50) * 100).toInt().coerceIn(0, 100)
        binding.progressBar.layoutParams.width = (resources.displayMetrics.widthPixels * dailyProgress / 100f * 0.85f).toInt()
        binding.progressBar.requestLayout()
        binding.yearProgressText.text = "Level $level — $xp / ${level * 50} XP"
    }

    private fun showCelebration() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_celebration, null)
        val dialog = AlertDialog.Builder(this, R.style.CelebrationDialogTheme)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        dialogView.findViewById<android.widget.Button>(R.id.closeCelebration).setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun loadProgress() {
        val prefs = getSharedPreferences("evolve_data", MODE_PRIVATE)
        level = prefs.getInt("level", 1)
        xp = prefs.getInt("xp", 0)
        updateProgressDisplay()
    }

    private fun saveProgress() {
        getSharedPreferences("evolve_data", MODE_PRIVATE).edit()
            .putInt("level", level)
            .putInt("xp", xp)
            .apply()
    }
}
