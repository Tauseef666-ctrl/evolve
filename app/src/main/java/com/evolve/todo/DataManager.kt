package com.evolve.todo

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class DataManager(private val context: Context) {

    data class DayStats(
        val date: String,
        val wordsTyped: Int,
        val accuracy: Float,
        val level: Int
    )

    data class SavedData(
        val level: Int,
        val xp: Int,
        val totalWords: Int,
        val streak: Int,
        val dayStats: List<DayStats>
    )

    private val dataFile: File
        get() = File(context.filesDir, "evolve_data.json")

    fun save(data: SavedData) {
        val json = JSONObject().apply {
            put("level", data.level)
            put("xp", data.xp)
            put("totalWords", data.totalWords)
            put("streak", data.streak)
            put("dayStats", JSONArray().apply {
                data.dayStats.forEach { stat ->
                    put(JSONObject().apply {
                        put("date", stat.date)
                        put("wordsTyped", stat.wordsTyped)
                        put("accuracy", stat.accuracy)
                        put("level", stat.level)
                    })
                }
            })
        }
        dataFile.writeText(json.toString())
    }

    fun load(): SavedData {
        if (!dataFile.exists()) return SavedData(1, 0, 0, 0, emptyList())
        return try {
            val json = JSONObject(dataFile.readText())
            val statsArray = json.getJSONArray("dayStats")
            val stats = (0 until statsArray.length()).map { i ->
                val obj = statsArray.getJSONObject(i)
                DayStats(
                    obj.getString("date"),
                    obj.getInt("wordsTyped"),
                    obj.getDouble("accuracy").toFloat(),
                    obj.getInt("level")
                )
            }
            SavedData(
                json.getInt("level"),
                json.getInt("xp"),
                json.getInt("totalWords"),
                json.getInt("streak"),
                stats
            )
        } catch (e: Exception) {
            SavedData(1, 0, 0, 0, emptyList())
        }
    }

    fun createBackup(): File {
        val backupDir = File(context.filesDir, "backups")
        if (!backupDir.exists()) backupDir.mkdirs()
        val backupFile = File(backupDir, "evolve-backup-${System.currentTimeMillis()}.json")
        dataFile.copyTo(backupFile, overwrite = true)
        return backupFile
    }

    fun restoreBackup(backupFile: File): Boolean {
        return try {
            backupFile.copyTo(dataFile, overwrite = true)
            true
        } catch (e: Exception) {
            false
        }
    }
}
