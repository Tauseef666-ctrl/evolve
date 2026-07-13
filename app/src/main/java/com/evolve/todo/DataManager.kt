package com.evolve.todo

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DataManager(private val context: Context) {

    data class DayStats(
        val date: String,
        val tasksCompleted: Int,
        val xpEarned: Int,
        val level: Int,
        val categories: Map<String, Int> = emptyMap()
    )

    data class WeekReport(
        val weekStart: String,
        val weekEnd: String,
        val totalTasks: Int,
        val totalXp: Int,
        val avgTasksPerDay: Float,
        val bestDay: String,
        val bestDayCount: Int,
        val categoryBreakdown: Map<String, Int>
    )

    data class MonthReport(
        val month: String,
        val totalTasks: Int,
        val totalXp: Int,
        val avgTasksPerDay: Float,
        val bestWeekStart: String,
        val bestWeekCount: Int,
        val categoryBreakdown: Map<String, Int>
    )

    data class SavedData(
        val level: Int,
        val xp: Int,
        val totalTasksCompleted: Int,
        val streak: Int,
        val longestStreak: Int,
        val lastActiveDate: String,
        val dayStats: List<DayStats>
    )

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val monthFormat = SimpleDateFormat("yyyy-MM", Locale.US)

    private val dataFile: File
        get() = File(context.filesDir, "evolve_data.json")

    fun save(data: SavedData) {
        val json = JSONObject().apply {
            put("level", data.level)
            put("xp", data.xp)
            put("totalTasksCompleted", data.totalTasksCompleted)
            put("streak", data.streak)
            put("longestStreak", data.longestStreak)
            put("lastActiveDate", data.lastActiveDate)
            put("dayStats", JSONArray().apply {
                data.dayStats.forEach { stat ->
                    put(JSONObject().apply {
                        put("date", stat.date)
                        put("tasksCompleted", stat.tasksCompleted)
                        put("xpEarned", stat.xpEarned)
                        put("level", stat.level)
                        put("categories", JSONObject(stat.categories))
                    })
                }
            })
        }
        dataFile.writeText(json.toString())
    }

    fun load(): SavedData {
        if (!dataFile.exists()) return defaultData()
        return try {
            val json = JSONObject(dataFile.readText())
            val statsArray = json.getJSONArray("dayStats")
            val stats = (0 until statsArray.length()).map { i ->
                val obj = statsArray.getJSONObject(i)
                val cats = obj.optJSONObject("categories")
                val catMap = mutableMapOf<String, Int>()
                cats?.keys()?.forEach { catMap[it] = cats.getInt(it) }
                DayStats(
                    obj.getString("date"),
                    obj.getInt("tasksCompleted"),
                    obj.getInt("xpEarned"),
                    obj.getInt("level"),
                    catMap
                )
            }
            SavedData(
                json.getInt("level"),
                json.getInt("xp"),
                json.getInt("totalTasksCompleted"),
                json.getInt("streak"),
                json.optInt("longestStreak", 0),
                json.optString("lastActiveDate", ""),
                stats
            )
        } catch (e: Exception) {
            defaultData()
        }
    }

    private fun defaultData() = SavedData(1, 0, 0, 0, 0, "", emptyList())

    fun updateStreak(data: SavedData): SavedData {
        val today = dateFormat.format(Date())
        if (data.lastActiveDate == today) return data

        val yesterday = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        val yesterdayStr = dateFormat.format(yesterday.time)

        val newStreak = if (data.lastActiveDate == yesterdayStr) {
            data.streak + 1
        } else {
            1
        }

        val newLongest = maxOf(newStreak, data.longestStreak)
        return data.copy(streak = newStreak, longestStreak = newLongest, lastActiveDate = today)
    }

    fun recordCompletion(data: SavedData, xpEarned: Int, category: String, currentLevel: Int): SavedData {
        val today = dateFormat.format(Date())
        val todayStats = data.dayStats.find { it.date == today }

        val newCats = todayStats?.categories?.toMutableMap() ?: mutableMapOf()
        newCats[category] = (newCats[category] ?: 0) + 1

        val updatedStats = if (todayStats != null) {
            data.dayStats.map {
                if (it.date == today) it.copy(
                    tasksCompleted = it.tasksCompleted + 1,
                    xpEarned = it.xpEarned + xpEarned,
                    level = currentLevel,
                    categories = newCats
                ) else it
            }
        } else {
            data.dayStats + DayStats(today, 1, xpEarned, currentLevel, newCats)
        }

        return data.copy(
            totalTasksCompleted = data.totalTasksCompleted + 1,
            dayStats = updatedStats
        )
    }

    fun getWeeklyReport(data: SavedData): WeekReport {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
        val weekStart = dateFormat.format(cal.time)
        cal.add(Calendar.DAY_OF_WEEK, 6)
        val weekEnd = dateFormat.format(cal.time)

        val today = dateFormat.format(Date())
        val effectiveEnd = if (weekEnd > today) today else weekEnd

        val weekStats = data.dayStats.filter { it.date in weekStart..effectiveEnd }
        val totalTasks = weekStats.sumOf { it.tasksCompleted }
        val totalXp = weekStats.sumOf { it.xpEarned }

        val daysPassed = weekStats.size.coerceAtLeast(1)
        val avgTasks = totalTasks.toFloat() / daysPassed

        val bestDayStat = weekStats.maxByOrNull { it.tasksCompleted }
        val categoryBreakdown = mutableMapOf<String, Int>()
        weekStats.forEach { stat ->
            stat.categories.forEach { (cat, count) ->
                categoryBreakdown[cat] = (categoryBreakdown[cat] ?: 0) + count
            }
        }

        return WeekReport(
            weekStart, effectiveEnd, totalTasks, totalXp, avgTasks,
            bestDayStat?.date ?: "N/A", bestDayStat?.tasksCompleted ?: 0,
            categoryBreakdown
        )
    }

    fun getMonthlyReport(data: SavedData): MonthReport {
        val month = monthFormat.format(Date())
        val monthStats = data.dayStats.filter { it.date.startsWith(month) }
        val totalTasks = monthStats.sumOf { it.tasksCompleted }
        val totalXp = monthStats.sumOf { it.xpEarned }
        val daysInMonth = monthStats.size.coerceAtLeast(1)
        val avgTasks = totalTasks.toFloat() / daysInMonth

        val bestWeekStats = monthStats
            .groupBy { stat ->
                val c = Calendar.getInstance()
                c.time = dateFormat.parse(stat.date) ?: Date()
                c.get(Calendar.WEEK_OF_MONTH)
            }
            .maxByOrNull { it.value.sumOf { s -> s.tasksCompleted } }

        val categoryBreakdown = mutableMapOf<String, Int>()
        monthStats.forEach { stat ->
            stat.categories.forEach { (cat, count) ->
                categoryBreakdown[cat] = (categoryBreakdown[cat] ?: 0) + count
            }
        }

        return MonthReport(
            month, totalTasks, totalXp, avgTasks,
            "Week ${bestWeekStats?.key ?: 0}",
            bestWeekStats?.value?.sumOf { it.tasksCompleted } ?: 0,
            categoryBreakdown
        )
    }

    fun createBackup(): File? {
        if (!dataFile.exists()) return null
        val backupDir = File(context.filesDir, "backups")
        if (!backupDir.exists()) backupDir.mkdirs()
        val backupFile = File(backupDir, "evolve-backup-${System.currentTimeMillis()}.json")
        return try {
            dataFile.copyTo(backupFile, overwrite = true)
            backupFile
        } catch (e: Exception) {
            null
        }
    }

    fun restoreBackup(backupFile: File): Boolean {
        return try {
            if (!backupFile.exists()) return false
            backupFile.copyTo(dataFile, overwrite = true)
            true
        } catch (e: Exception) {
            false
        }
    }
}
