package com.evolve.todo

data class TodoItem(
    val text: String,
    var completed: Boolean = false
)
