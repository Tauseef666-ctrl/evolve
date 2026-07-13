package com.evolve.todo

data class TodoItem(
    val id: Long = System.currentTimeMillis(),
    val text: String,
    val category: String = "All",
    val difficulty: Int = DIFFICULTY_MEDIUM,
    var completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    var completedAt: Long = 0L
) {
    companion object {
        const val DIFFICULTY_EASY = 0
        const val DIFFICULTY_MEDIUM = 1
        const val DIFFICULTY_HARD = 2

        const val CATEGORY_ALL = "All"
        const val CATEGORY_MENTAL = "Mental"
        const val CATEGORY_PHYSICAL = "Physical"
        const val CATEGORY_SOCIAL = "Social"
        const val CATEGORY_STUDY = "Study"

        val CATEGORIES = listOf(CATEGORY_ALL, CATEGORY_MENTAL, CATEGORY_PHYSICAL, CATEGORY_SOCIAL, CATEGORY_STUDY)
        val DIFFICULTIES = listOf("Easy", "Medium", "Hard")

        fun xpForDifficulty(difficulty: Int): Int = when (difficulty) {
            DIFFICULTY_EASY -> 10
            DIFFICULTY_MEDIUM -> 25
            DIFFICULTY_HARD -> 50
            else -> 25
        }

        fun categoryEmoji(category: String): String = when (category) {
            CATEGORY_MENTAL -> "\uD83E\uDDE0"
            CATEGORY_PHYSICAL -> "\uD83C\uDFCB\uFE0F"
            CATEGORY_SOCIAL -> "\uD83D\uDC65"
            CATEGORY_STUDY -> "\uD83D\uDCDA"
            else -> "\u2728"
        }
    }
}
