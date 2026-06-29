package com.aegrome.todolist.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object TaskStorage {

    private const val PREF_NAME = "todo_prefs"
    private const val KEY_TASKS = "tasks"

    fun saveTasks(
        context: Context,
        tasks: List<Task>
    ) {

        val jsonArray = JSONArray()

        tasks.forEach { task ->

            val jsonObject = JSONObject()

            jsonObject.put("id", task.id)
            jsonObject.put("title", task.title)
            jsonObject.put("note", task.note)
            jsonObject.put("date", task.date)
            jsonObject.put("time", task.time)
            jsonObject.put("completed", task.completed)

            jsonArray.put(jsonObject)
        }

        context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )
            .edit()
            .putString(
                KEY_TASKS,
                jsonArray.toString()
            )
            .apply()
    }

    fun loadTasks(
        context: Context
    ): MutableList<Task> {

        val tasks = mutableListOf<Task>()

        val prefs =
            context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
            )

        val jsonString =
            prefs.getString(
                KEY_TASKS,
                null
            ) ?: return tasks

        val jsonArray =
            JSONArray(jsonString)

        for (i in 0 until jsonArray.length()) {

            val obj =
                jsonArray.getJSONObject(i)

            tasks.add(
                Task(
                    obj.getInt("id"),
                    obj.getString("title"),
                    obj.getString("note"),
                    obj.getString("date"),
                    obj.getString("time"),
                    obj.getBoolean("completed")
                )
            )
        }

        return tasks
    }
}