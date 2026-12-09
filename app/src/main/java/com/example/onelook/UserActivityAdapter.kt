package com.example.onelook

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.progressindicator.CircularProgressIndicator

class UserActivityAdapter : RecyclerView.Adapter<UserActivityAdapter.UserActivityViewHolder>() {

    private var items: List<UserActivity> = emptyList()

    fun submitList(newItems: List<UserActivity>) {
        items = newItems
        notifyDataSetChanged()
    }

    class UserActivityViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val icon: ImageView = view.findViewById(R.id.activityIcon)
        private val title: TextView = view.findViewById(R.id.activityTitle)
        private val duration: TextView = view.findViewById(R.id.activityDuration)
        private val continueButton: TextView = view.findViewById(R.id.continueButton)
        private val checkIcon: ImageView = view.findViewById(R.id.checkIcon)
        private val progressLayout: View = view.findViewById(R.id.progressLayout)
        private val progressIndicator: CircularProgressIndicator = view.findViewById(R.id.progressIndicator)
        private val progressText: TextView = view.findViewById(R.id.progressText)

        fun bind(item: UserActivity) {
            val context = itemView.context
            icon.setImageResource(item.icon)
            title.setText(item.title)

            if (item.isCompleted) {
                // завершена активність: час і галочка
                val hours = item.durationMinutes / 60
                val minutes = item.durationMinutes % 60
                duration.text = context.getString(R.string.duration_format, hours, minutes)
                duration.visibility = View.VISIBLE
                continueButton.visibility = View.GONE
                checkIcon.visibility = View.VISIBLE
                progressLayout.visibility = View.GONE
            } else {
                // незавершена: кнопка продовження і відсоток
                duration.visibility = View.GONE
                continueButton.visibility = View.VISIBLE
                checkIcon.visibility = View.GONE
                progressLayout.visibility = View.VISIBLE
                progressIndicator.progress = item.progress
                progressText.text = context.getString(R.string.percent_format, item.progress)
                continueButton.setOnClickListener {
                    Toast.makeText(context, R.string.coming_soon, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserActivityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user_activity, parent, false)
        return UserActivityViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserActivityViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
