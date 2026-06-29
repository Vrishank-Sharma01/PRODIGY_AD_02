package com.aegrome.todolist.adapter

import android.widget.ImageButton
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aegrome.todolist.R
import com.aegrome.todolist.data.Task
import com.aegrome.todolist.MainActivity
import com.aegrome.todolist.data.TaskStorage
import android.content.Intent
import com.aegrome.todolist.ui.EditTaskActivity

class TaskAdapter(
    private val tasks: MutableList<Task>
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val title: TextView =
            itemView.findViewById(R.id.taskTitle)

        val dateTime: TextView =
            itemView.findViewById(R.id.taskDateTime)

        val checkBox: CheckBox =
            itemView.findViewById(R.id.checkTask)

        val editButton: ImageButton =
            itemView.findViewById(R.id.btnEdit)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_task,
                parent,
                false
            )

        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {

        val task = tasks[position]

        holder.title.text = task.title

        holder.dateTime.text =
            "${task.date}  ${task.time}"

        holder.checkBox.setOnCheckedChangeListener(null)

        holder.checkBox.isChecked =
            task.completed

        if (task.completed) {

            holder.title.setTextColor(Color.GRAY)
            holder.dateTime.setTextColor(Color.GRAY)

        } else {

            holder.title.setTextColor(Color.BLACK)
            holder.dateTime.setTextColor(Color.BLACK)
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->

            task.completed = isChecked

            TaskStorage.saveTasks(
                    holder.itemView.context,
                    MainActivity.taskList
                )

            notifyItemChanged(position)
        }
        holder.editButton.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                EditTaskActivity::class.java
            )

            intent.putExtra(
                "taskPosition",
                position
            )

            holder.itemView.context.startActivity(
                intent
            )
        }
    }

    override fun getItemCount(): Int {
        return tasks.size
    }
}