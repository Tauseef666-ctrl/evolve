package com.evolve.todo

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.evolve.todo.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var todoAdapter: TodoAdapter
    private lateinit var dataManager: DataManager

    private val allTodos = mutableListOf<TodoItem>()
    private val displayedTodos = mutableListOf<TodoItem>()
    private var filteredCategory = TodoItem.CATEGORY_ALL
    private var selectedDifficulty = TodoItem.DIFFICULTY_MEDIUM
    private var level = 1
    private var xp = 0
    private var streak = 0
    private var longestStreak = 0
    private var totalTasksCompleted = 0
    private var todayTasksCompleted = 0
    private var lastActiveDate = ""
    private lateinit var soundManager: SoundManager
    private val quoteManager = QuoteManager()
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dataManager = DataManager(this)
        soundManager = SoundManager(this)
        loadProgress()
        setupCategoryChips()
        setupTodoList()
        loadTodos()
        setupInput()
        setupDifficultyBadge()
        setupShareButton()
        setupWeeklyStatsButton()
        showQuote()
        updateProgressDisplay()
    }

    private fun getDefaultTasks(): List<TodoItem> {
        val now = System.currentTimeMillis()
        return listOf(
            TodoItem(text = "Meditate for 10 minutes", category = TodoItem.CATEGORY_MENTAL, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Read 20 pages of a book", category = TodoItem.CATEGORY_MENTAL, difficulty = TodoItem.DIFFICULTY_MEDIUM, createdAt = now),
            TodoItem(text = "Write in journal", category = TodoItem.CATEGORY_MENTAL, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Go for a 30-minute walk", category = TodoItem.CATEGORY_PHYSICAL, difficulty = TodoItem.DIFFICULTY_MEDIUM, createdAt = now),
            TodoItem(text = "Do 20 push-ups", category = TodoItem.CATEGORY_PHYSICAL, difficulty = TodoItem.DIFFICULTY_MEDIUM, createdAt = now),
            TodoItem(text = "Stretch for 15 minutes", category = TodoItem.CATEGORY_PHYSICAL, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Call a friend or family member", category = TodoItem.CATEGORY_SOCIAL, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Give a genuine compliment", category = TodoItem.CATEGORY_SOCIAL, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Listen without interrupting", category = TodoItem.CATEGORY_SOCIAL, difficulty = TodoItem.DIFFICULTY_MEDIUM, createdAt = now),
            TodoItem(text = "Study for 1 hour without distraction", category = TodoItem.CATEGORY_STUDY, difficulty = TodoItem.DIFFICULTY_HARD, createdAt = now),
            TodoItem(text = "Review notes from today", category = TodoItem.CATEGORY_STUDY, difficulty = TodoItem.DIFFICULTY_EASY, createdAt = now),
            TodoItem(text = "Learn something new online", category = TodoItem.CATEGORY_STUDY, difficulty = TodoItem.DIFFICULTY_MEDIUM, createdAt = now)
        )
    }

    private fun loadTodos() {
        val prefs = getSharedPreferences("evolve_todos", MODE_PRIVATE)
        val saved = prefs.getString("todos_json", null)
        if (saved != null) {
            try {
                val arr = org.json.JSONArray(saved)
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val cats = mutableMapOf<String, Int>()
                    allTodos.add(TodoItem(
                        id = obj.getLong("id"),
                        text = obj.getString("text"),
                        category = obj.getString("category"),
                        difficulty = obj.getInt("difficulty"),
                        completed = obj.getBoolean("completed"),
                        createdAt = obj.getLong("createdAt"),
                        completedAt = obj.getLong("completedAt")
                    ))
                }
            } catch (_: Exception) {
                allTodos.addAll(getDefaultTasks())
            }
        } else {
            allTodos.addAll(getDefaultTasks())
        }
        filterTodos()
    }

    private fun saveTodos() {
        val arr = org.json.JSONArray()
        allTodos.forEach { item ->
            arr.put(org.json.JSONObject().apply {
                put("id", item.id)
                put("text", item.text)
                put("category", item.category)
                put("difficulty", item.difficulty)
                put("completed", item.completed)
                put("createdAt", item.createdAt)
                put("completedAt", item.completedAt)
            })
        }
        getSharedPreferences("evolve_todos", MODE_PRIVATE).edit()
            .putString("todos_json", arr.toString())
            .apply()
    }

    private fun setupCategoryChips() {
        binding.categoryContainer.removeAllViews()
        TodoItem.CATEGORIES.forEach { category ->
            val chip = TextView(this).apply {
                text = if (category == TodoItem.CATEGORY_ALL) "\u2728 All"
                else "${TodoItem.categoryEmoji(category)} $category"
                setTextColor(
                    if (category == filteredCategory) ContextCompat.getColor(context, R.color.surface)
                    else ContextCompat.getColor(context, R.color.primary)
                )
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setPadding(32, 16, 32, 16)
                gravity = Gravity.CENTER
                background = if (category == filteredCategory)
                    ContextCompat.getDrawable(context, R.drawable.bg_category_chip_selected)
                else
                    ContextCompat.getDrawable(context, R.drawable.bg_category_chip)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { marginEnd = 8 }
                layoutParams = params
                setOnClickListener {
                    filteredCategory = category
                    setupCategoryChips()
                    filterTodos()
                }
            }
            binding.categoryContainer.addView(chip)
        }
    }

    private fun setupTodoList() {
        todoAdapter = TodoAdapter(displayedTodos,
            onComplete = { item, adapterPosition ->
                val listIndex = allTodos.indexOf(item)
                if (listIndex != -1) {
                    allTodos.removeAt(listIndex)
                }

                val xpEarned = TodoItem.xpForDifficulty(item.difficulty)
                totalTasksCompleted++
                todayTasksCompleted++

                var data = dataManager.load()
                data = dataManager.updateStreak(data)
                data = dataManager.recordCompletion(data, xpEarned, item.category, level)
                data = data.copy(
                    level = level,
                    xp = xp,
                    totalTasksCompleted = totalTasksCompleted,
                    streak = data.streak,
                    longestStreak = data.longestStreak
                )
                dataManager.save(data)
                streak = data.streak
                longestStreak = data.longestStreak
                lastActiveDate = data.lastActiveDate

                addXP(xpEarned)
                saveProgress()
                saveTodos()
                filterTodos()
                soundManager.playSuccess()
            },
            onDelete = { adapterPosition ->
                if (adapterPosition in displayedTodos.indices) {
                    val item = displayedTodos[adapterPosition]
                    allTodos.remove(item)
                    saveTodos()
                    filterTodos()
                }
            }
        )
        binding.todoList.layoutManager = LinearLayoutManager(this)
        binding.todoList.adapter = todoAdapter
    }

    private fun setupInput() {
        binding.todoInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addTask()
                true
            } else false
        }

        binding.addBtn.setOnClickListener { addTask() }
    }

    private fun addTask() {
        val text = binding.todoInput.text.toString().trim()
        if (text.isNotEmpty()) {
            val item = TodoItem(
                text = text,
                category = filteredCategory,
                difficulty = selectedDifficulty
            )
            allTodos.add(0, item)
            binding.todoInput.text.clear()
            saveTodos()
            filterTodos()
            binding.todoList.scrollToPosition(0)
            soundManager.playKeypress()
        }
    }

    private fun setupDifficultyBadge() {
        updateDifficultyDisplay()
        binding.difficultyBadge.setOnClickListener {
            val dialogView = layoutInflater.inflate(R.layout.dialog_difficulty, null)
            val dialog = AlertDialog.Builder(this, R.style.CelebrationDialogTheme)
                .setView(dialogView)
                .create()

            dialogView.findViewById<android.view.View>(R.id.diffEasy).setOnClickListener {
                selectedDifficulty = TodoItem.DIFFICULTY_EASY
                updateDifficultyDisplay()
                dialog.dismiss()
            }
            dialogView.findViewById<android.view.View>(R.id.diffMedium).setOnClickListener {
                selectedDifficulty = TodoItem.DIFFICULTY_MEDIUM
                updateDifficultyDisplay()
                dialog.dismiss()
            }
            dialogView.findViewById<android.view.View>(R.id.diffHard).setOnClickListener {
                selectedDifficulty = TodoItem.DIFFICULTY_HARD
                updateDifficultyDisplay()
                dialog.dismiss()
            }

            dialog.show()
        }
    }

    private fun updateDifficultyDisplay() {
        when (selectedDifficulty) {
            TodoItem.DIFFICULTY_EASY -> {
                binding.difficultyBadge.text = "E"
                binding.difficultyBadge.setTextColor(ContextCompat.getColor(this, R.color.diff_easy))
            }
            TodoItem.DIFFICULTY_MEDIUM -> {
                binding.difficultyBadge.text = "M"
                binding.difficultyBadge.setTextColor(ContextCompat.getColor(this, R.color.diff_medium))
            }
            TodoItem.DIFFICULTY_HARD -> {
                binding.difficultyBadge.text = "H"
                binding.difficultyBadge.setTextColor(ContextCompat.getColor(this, R.color.diff_hard))
            }
        }
    }

    private fun setupShareButton() {
        binding.shareBtn.setOnClickListener { shareStats() }
    }

    private fun setupWeeklyStatsButton() {
        binding.weeklyStatsBtn.setOnClickListener { showStatsDialog(isWeekly = true) }
    }

    private fun showQuote() {
        val quote = quoteManager.getQuoteOfTheDay()
        binding.quoteText.text = "\"${quote.text}\""
        binding.quoteAuthor.text = "\u2014 ${quote.author}"
    }

    private fun filterTodos() {
        displayedTodos.clear()
        if (filteredCategory == TodoItem.CATEGORY_ALL) {
            displayedTodos.addAll(allTodos)
        } else {
            displayedTodos.addAll(allTodos.filter { it.category == filteredCategory })
        }
        todoAdapter.notifyDataSetChanged()
    }

    override fun onDestroy() {
        super.onDestroy()
        soundManager.release()
    }

    private fun addXP(amount: Int) {
        xp += amount
        val xpNeeded = level * 50
        if (xp >= xpNeeded) {
            xp -= xpNeeded
            level++
            soundManager.playLevelUp()
            showCelebration()
        }
        updateProgressDisplay()
    }

    private fun updateProgressDisplay() {
        val xpNeeded = level * 50
        val progress = if (xpNeeded > 0) xp.toFloat() / xpNeeded else 0f

        binding.progressBar.post {
            val parentWidth = binding.progressTrack.width
            if (parentWidth > 0) {
                binding.progressBar.layoutParams.width = (parentWidth * progress).toInt().coerceAtLeast(8)
                binding.progressBar.requestLayout()
            }
        }

        binding.levelText.text = "Level $level  \u2022  $xp / $xpNeeded XP"
        binding.tasksDoneToday.text = getString(R.string.tasks_done_today, todayTasksCompleted)
        binding.streakText.text = "$streak day${if (streak != 1) "s" else ""}"

        val cal = Calendar.getInstance()
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val year = cal.get(Calendar.YEAR)
        val totalDays = if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) 366 else 365
        val yearPercent = (dayOfYear * 100) / totalDays
        binding.yearProgressText.text = "Year Progress  \u2022  $dayOfYear / $totalDays days ($yearPercent%)"
    }

    private fun shareStats() {
        val shareText = getString(R.string.share_stats, level, totalTasksCompleted)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(intent, "Share with"))
    }

    private fun showCelebration() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_celebration, null)
        val dialog = AlertDialog.Builder(this, R.style.CelebrationDialogTheme)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        val emojis = listOf("\uD83C\uDF89", "\uD83C\uDF1F", "\uD83C\uDFC6", "\u2B50", "\uD83D\uDCAF")
        dialogView.findViewById<TextView>(R.id.celebrationEmoji).text = emojis.random()
        dialogView.findViewById<TextView>(R.id.celebrationLevel).text = "Level $level"
        dialogView.findViewById<TextView>(R.id.celebrationMessage).text =
            getString(R.string.celebration_message)

        dialogView.findViewById<android.widget.Button>(R.id.closeCelebration).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<android.widget.Button>(R.id.shareCelebration).setOnClickListener {
            dialog.dismiss()
            shareStats()
        }

        dialog.show()

        val confettiView = dialogView.findViewById<ConfettiView>(R.id.confettiView)
        confettiView?.startConfetti()

        dialog.setOnDismissListener {
            confettiView?.stopConfetti()
        }
    }

    private fun showStatsDialog(isWeekly: Boolean) {
        val data = dataManager.load()
        val dialogView = layoutInflater.inflate(R.layout.dialog_stats, null)
        val dialog = AlertDialog.Builder(this, R.style.CelebrationDialogTheme)
            .setView(dialogView)
            .create()

        if (isWeekly) {
            val report = dataManager.getWeeklyReport(data)
            dialogView.findViewById<TextView>(R.id.statsTitle).text = "Weekly Report"
            dialogView.findViewById<TextView>(R.id.statsPeriod).text = "${report.weekStart} \u2014 ${report.weekEnd}"
            dialogView.findViewById<TextView>(R.id.statsTotalTasks).text = "${report.totalTasks}"
            dialogView.findViewById<TextView>(R.id.statsTotalXp).text = "${report.totalXp} XP"
            dialogView.findViewById<TextView>(R.id.statsAvg).text = String.format(Locale.US, "%.1f", report.avgTasksPerDay)
            dialogView.findViewById<TextView>(R.id.statsBestDay).text = "${report.bestDay} (${report.bestDayCount})"
            populateCategoryBreakdown(dialogView.findViewById(R.id.statsCategoryList), report.categoryBreakdown)
        } else {
            val report = dataManager.getMonthlyReport(data)
            dialogView.findViewById<TextView>(R.id.statsTitle).text = "Monthly Report"
            dialogView.findViewById<TextView>(R.id.statsPeriod).text = report.month
            dialogView.findViewById<TextView>(R.id.statsTotalTasks).text = "${report.totalTasks}"
            dialogView.findViewById<TextView>(R.id.statsTotalXp).text = "${report.totalXp} XP"
            dialogView.findViewById<TextView>(R.id.statsAvg).text = String.format(Locale.US, "%.1f", report.avgTasksPerDay)
            dialogView.findViewById<TextView>(R.id.statsBestDay).text = "${report.bestWeekStart} (${report.bestWeekCount})"
            populateCategoryBreakdown(dialogView.findViewById(R.id.statsCategoryList), report.categoryBreakdown)
        }

        dialogView.findViewById<android.widget.Button>(R.id.statsClose).setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun populateCategoryBreakdown(container: LinearLayout, breakdown: Map<String, Int>) {
        container.removeAllViews()
        if (breakdown.isEmpty()) {
            val tv = TextView(this).apply {
                text = "No data yet"
                setTextColor(ContextCompat.getColor(context, R.color.progress_bg))
                textSize = 13f
            }
            container.addView(tv)
            return
        }
        breakdown.forEach { (cat, count) ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(0, 4, 0, 4)
            }
            val emoji = TextView(this).apply {
                text = "${TodoItem.categoryEmoji(cat)} $cat"
                setTextColor(ContextCompat.getColor(context, R.color.white))
                textSize = 13f
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            val countTv = TextView(this).apply {
                text = "$count task${if (count != 1) "s" else ""}"
                setTextColor(ContextCompat.getColor(context, R.color.primary))
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
            }
            row.addView(emoji)
            row.addView(countTv)
            container.addView(row)
        }
    }

    private fun loadProgress() {
        val prefs = getSharedPreferences("evolve_data", MODE_PRIVATE)
        level = prefs.getInt("level", 1)
        xp = prefs.getInt("xp", 0)
        streak = prefs.getInt("streak", 0)
        longestStreak = prefs.getInt("longestStreak", 0)
        totalTasksCompleted = prefs.getInt("totalTasksCompleted", 0)
        lastActiveDate = prefs.getString("lastActiveDate", "") ?: ""

        val today = dateFormat.format(Date())
        todayTasksCompleted = if (lastActiveDate == today) {
            prefs.getInt("todayTasksCompleted", 0)
        } else {
            0
        }

        val savedData = dataManager.load()
        savedData.dayStats.find { it.date == today }?.let {
            todayTasksCompleted = it.tasksCompleted
        }
    }

    private fun saveProgress() {
        getSharedPreferences("evolve_data", MODE_PRIVATE).edit()
            .putInt("level", level)
            .putInt("xp", xp)
            .putInt("streak", streak)
            .putInt("longestStreak", longestStreak)
            .putInt("totalTasksCompleted", totalTasksCompleted)
            .putInt("todayTasksCompleted", todayTasksCompleted)
            .putString("lastActiveDate", lastActiveDate)
            .apply()
    }
}
