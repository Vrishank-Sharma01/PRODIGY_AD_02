package com.aegrome.todolist.data

import java.io.Serializable

data class Task(
    val id: Int,
    var title: String,
    var note: String,
    var date: String,
    var time: String,
    var completed: Boolean = false
) : Serializable