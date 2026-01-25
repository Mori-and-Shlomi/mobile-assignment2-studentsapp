package com.example.studentsapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentsapp.R
import com.example.studentsapp.model.Student
import com.example.studentsapp.repository.StudentRepository

class StudentAdapter(
    private var items: List<Student>,
    private val onItemClick: (Long) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    fun update(newItems: List<Student>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = items[position]
        holder.name.text = student.name
        holder.id.text = student.studentId
        holder.photo.setImageResource(student.photoRes)

        // Use setOnCheckedChangeListener instead of onClick to prevent event bubbling
        holder.check.setOnCheckedChangeListener(null) // Clear any previous listeners
        holder.check.isChecked = student.checked
        holder.check.setOnCheckedChangeListener { _, isChecked ->
            StudentRepository.setChecked(student.uid, isChecked)
        }

        // Row click listener (won't be triggered by checkbox)
        holder.itemView.setOnClickListener { onItemClick(student.uid) }
    }

    override fun getItemCount(): Int = items.size

    class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val photo: ImageView = view.findViewById(R.id.profile_image_view)
        val name: TextView = view.findViewById(R.id.name_text_view)
        val id: TextView = view.findViewById(R.id.student_id_text_view)
        val check: CheckBox = view.findViewById(R.id.checked_checkbox)
    }
}
