package com.aegrome.todolist.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.aegrome.todolist.R
import java.util.Calendar
import com.aegrome.todolist.MainActivity
import com.aegrome.todolist.data.TaskStorage
import com.aegrome.todolist.notification.NotificationHelper


class AddTaskActivity : AppCompatActivity() {

    private lateinit var edtTitle: EditText
    private lateinit var edtNote: EditText

    private lateinit var btnDate: Button
    private lateinit var btnTime: Button
    private lateinit var btnSave: Button

    private var selectedDate = ""
    private var selectedTime = ""

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_task)

        edtTitle = findViewById(R.id.edtTitle)
        edtNote = findViewById(R.id.edtNote)

        btnDate = findViewById(R.id.btnDate)
        btnTime = findViewById(R.id.btnTime)
        btnSave = findViewById(R.id.btnSave)

        btnDate.setOnClickListener {
            showDatePicker()
        }

        btnTime.setOnClickListener {
            showTimePicker()
        }

        btnSave.setOnClickListener {

            android.widget.Toast.makeText(
                this,
                "Save button clicked",
                android.widget.Toast.LENGTH_SHORT
            ).show()

            val title =
                edtTitle.text.toString()

            val note =
                edtNote.text.toString()

            if (title.isBlank()) {

                edtTitle.error =
                    "Enter title"

                return@setOnClickListener
            }

            MainActivity.taskList.add(

                com.aegrome.todolist.data.Task(
                    id = MainActivity.taskList.size + 1,
                    title = title,
                    note = note,
                    date = selectedDate,
                    time = selectedTime
                )
            )

            TaskStorage.saveTasks(
                this,
                MainActivity.taskList
            )

            android.util.Log.d(
                "TASK",
                "Saved tasks = ${MainActivity.taskList.size}"
            )

            val calendar = Calendar.getInstance()

            calendar.add(
                Calendar.MINUTE,
                1
            )

            NotificationHelper.scheduleNotification(
                this,
                edtTitle.text.toString(),
                calendar.timeInMillis
            )

            finish()
        }
    }

    private fun showDatePicker() {

        val calendar = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->

                selectedDate =
                    "$dayOfMonth/${month + 1}/$year"

                btnDate.text = selectedDate

            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showTimePicker() {

        val calendar = Calendar.getInstance()

        TimePickerDialog(
            this,
            { _, hourOfDay, minute ->

                selectedTime =
                    String.format(
                        "%02d:%02d",
                        hourOfDay,
                        minute
                    )

                btnTime.text = selectedTime

            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
    }
}