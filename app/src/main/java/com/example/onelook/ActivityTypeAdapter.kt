package com.example.onelook

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView

class ActivityTypeAdapter(
    private val onTypeClick: (ActivityType) -> Unit
) : RecyclerView.Adapter<ActivityTypeAdapter.ActivityTypeViewHolder>() {

    private var items: List<ActivityType> = emptyList()
    private var selectedId: Int? = null

    fun submitList(newItems: List<ActivityType>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun setSelected(id: Int?) {
        selectedId = id
        notifyDataSetChanged()
    }

    inner class ActivityTypeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val icon: ImageView = view.findViewById(R.id.typeIcon)
        private val name: TextView = view.findViewById(R.id.typeName)

        fun bind(item: ActivityType) {
            val isSelected = item.id == selectedId
            icon.setImageResource(item.icon)
            name.setText(item.name)

            // isSelected передається дочірнім View, тому селектори кольорів змінюються самі
            itemView.isSelected = isSelected
            val font = if (isSelected) R.font.noto_sans_bold else R.font.noto_sans_regular
            name.typeface = ResourcesCompat.getFont(itemView.context, font)

            itemView.setOnClickListener { onTypeClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityTypeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_activity_type, parent, false)
        return ActivityTypeViewHolder(view)
    }

    override fun onBindViewHolder(holder: ActivityTypeViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
