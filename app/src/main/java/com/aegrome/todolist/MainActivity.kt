package com.aegrome.todolist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aegrome.todolist.adapter.TaskAdapter
import com.aegrome.todolist.data.Task
import com.aegrome.todolist.ui.AddTaskActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.aegrome.todolist.data.TaskStorage
import com.kizitonwose.calendar.view.WeekCalendarView
import java.time.LocalDate
import java.time.temporal.WeekFields
import java.util.Locale
import android.view.View
import android.widget.TextView
import com.kizitonwose.calendar.view.ViewContainer
import com.kizitonwose.calendar.core.WeekDay
import com.kizitonwose.calendar.view.WeekDayBinder
import android.os.Handler
import android.os.Looper
import java.text.SimpleDateFormat
import java.util.Date
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TaskAdapter
    private lateinit var recyclerView: RecyclerView

    private lateinit var weekCalendar: WeekCalendarView

    private lateinit var txtCurrentTime: TextView

    private lateinit var txtCurrentDate: TextView
    private val handler = Handler(Looper.getMainLooper())

    private val timeRunnable = object : Runnable {

        override fun run() {

            val sdf =
                SimpleDateFormat(
                    "hh:mm a",
                    java.util.Locale.getDefault()
                )

            txtCurrentTime.text =
                sdf.format(Date())

            val dateFormat =
                SimpleDateFormat(
                    "EEEE, d MMMM",
                    Locale.getDefault()
                )

            txtCurrentDate.text =
                dateFormat.format(Date())

            handler.postDelayed(
                this,
                1000
            )
        }
    }

    private val tasks = mutableListOf<Task>()

    companion object {
        val taskList = mutableListOf<Task>()
    }

    class DayViewContainer(view: View) : ViewContainer(view) {

        val txtDay: TextView =
            view.findViewById(R.id.txtDay)

        val txtDate: TextView =
            view.findViewById(R.id.txtDate)


    }

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        txtCurrentDate =
            findViewById(R.id.txtCurrentDate)

        txtCurrentTime =
            findViewById(R.id.txtCurrentTime)

        weekCalendar = findViewById(R.id.weekCalendar)

        recyclerView =
            findViewById(R.id.taskRecycler)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        taskList.clear()

        taskList.addAll(
            TaskStorage.loadTasks(this)
        )

        if (taskList.isEmpty()) {

            taskList.add(
                Task(
                    1,
                    "Assignment Submission",
                    "Submit project",
                    "17 Jun",
                    "5:00 PM"
                )
            )

            taskList.add(
                Task(
                    2,
                    "Buy Groceries",
                    "Milk and Bread",
                    "18 Jun",
                    "7:00 PM"
                )
            )
        }

        TaskStorage.saveTasks(
            this,
            taskList
        )

        adapter = TaskAdapter(taskList)

        recyclerView.adapter = adapter

        // Floating Action Button
        val fab =
            findViewById<FloatingActionButton>(
                R.id.fabAdd
            )

        fab.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddTaskActivity::class.java
                )
            )
        }

        val currentDate = LocalDate.now()

        val firstDayOfWeek =
            WeekFields.of(Locale.getDefault()).firstDayOfWeek

        val startDate =
            currentDate.minusDays(
                ((7 + currentDate.dayOfWeek.value - firstDayOfWeek.value) % 7).toLong()
            )

        val endDate =
            startDate.plusWeeks(52)

        weekCalendar.setup(
            startDate,
            endDate,
            firstDayOfWeek
        )

        weekCalendar.scrollToWeek(currentDate)

        weekCalendar.dayBinder =
            object : WeekDayBinder<DayViewContainer> {

                override fun create(view: View): DayViewContainer {
                    return DayViewContainer(view)
                }

                override fun bind(
                    container: DayViewContainer,
                    data: WeekDay
                ) {

                    container.txtDay.text =
                        data.date.dayOfWeek.name.take(3)

                    container.txtDate.text =
                        data.date.dayOfMonth.toString()

                    // Reset every cell first
                    container.txtDay.setTextColor(Color.WHITE)
                    container.txtDate.setTextColor(Color.WHITE)
                    container.txtDate.background = null

                    val formatter =
                        DateTimeFormatter.ofPattern("d/M/yyyy")

                    val dateString =
                        data.date.format(formatter)

                    val tasksForDate =
                        MainActivity.taskList.filter {
                            it.date == dateString
                        }

                    val hasPending =
                        tasksForDate.any {
                            !it.completed
                        }

                    val hasCompleted =
                        tasksForDate.isNotEmpty() &&
                                tasksForDate.all {
                                    it.completed
                                }

                    if (hasPending) {

                        val pink =
                            Color.parseColor("#E91E63")

                        container.txtDay.setTextColor(pink)
                        container.txtDate.setTextColor(pink)

                    } else if (hasCompleted) {

                        container.txtDay.setTextColor(Color.GRAY)
                        container.txtDate.setTextColor(Color.GRAY)
                    }

                    if (data.date == LocalDate.now()) {

                        val circle =
                            GradientDrawable()

                        circle.shape =
                            GradientDrawable.OVAL

                        circle.setColor(
                            Color.parseColor("#E0E0E0")
                        )

                        container.txtDate.background =
                            circle

                        container.txtDate.setTextColor(Color.WHITE)
                        container.txtDay.setTextColor(Color.GRAY)
                    }
                }
            }
        handler.post(timeRunnable)

    }
    override fun onResume() {
        super.onResume()

        android.util.Log.d(
            "TASK",
            "onResume size = ${taskList.size}"
        )

        adapter.notifyDataSetChanged()
    }
    override fun onDestroy() {
        super.onDestroy()

        handler.removeCallbacks(timeRunnable)
    }
}
