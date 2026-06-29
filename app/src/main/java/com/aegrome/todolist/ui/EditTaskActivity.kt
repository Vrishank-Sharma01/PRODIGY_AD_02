package com.aegrome.todolist.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.aegrome.todolist.MainActivity
import com.aegrome.todolist.R
import com.aegrome.todolist.data.TaskStorage
import androidx.appcompat.app.AlertDialog

class EditTaskActivity : AppCompatActivity() {

    private lateinit var edtTitle: EditText
    private lateinit var edtNote: EditText

    private lateinit var btnDate: Button
    private lateinit var btnTime: Button

    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button

    private var taskPosition = -1

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_edit_task
        )

        edtTitle =
            findViewById(R.id.edtTitle)

        edtNote =
            findViewById(R.id.edtNote)

        btnDate =
            findViewById(R.id.btnDate)

        btnTime =
            findViewById(R.id.btnTime)

        btnUpdate =
            findViewById(R.id.btnUpdate)

        btnDelete =
            findViewById(R.id.btnDelete)

        taskPosition =
            intent.getIntExtra(
                "taskPosition",
                -1
            )

        if (
            taskPosition != -1
        ) {

            val task =
                MainActivity.taskList[
                    taskPosition
                ]

            edtTitle.setText(
                task.title
            )

            edtNote.setText(
                task.note
            )

            btnDate.text =
                task.date

            btnTime.text =
                task.time
        }
        btnUpdate.setOnClickListener {

            if (taskPosition != -1) {

                val task =
                    MainActivity.taskList[
                        taskPosition
                    ]

                task.title =
                    edtTitle.text.toString()

                task.note =
                    edtNote.text.toString()

                task.date =
                    btnDate.text.toString()

                task.time =
                    btnTime.text.toString()

                TaskStorage.saveTasks(
                    this,
                    MainActivity.taskList
                )

                finish()
            }
        }
        btnDelete.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Delete Task")
                .setMessage(
                    "Are you sure you want to delete this task?"
                )
                .setPositiveButton("Yes") { _, _ ->

                    if (taskPosition != -1) {

                        MainActivity.taskList.removeAt(
                            taskPosition
                        )

                        TaskStorage.saveTasks(
                            this,
                            MainActivity.taskList
                        )

                        finish()
                    }
                }
                .setNegativeButton(
                    "No",
                    null
                )
                .show()
        }
    }
}