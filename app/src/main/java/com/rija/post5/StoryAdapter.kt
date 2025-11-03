package com.rija.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class StoryAdapter(private val storyList: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    inner class StoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivProfile: ImageView = itemView.findViewById(R.id.iv_story_profile)
        private val tvUsername: TextView = itemView.findViewById(R.id.tv_story_username)

        fun bind(story: Story) {
            ivProfile.setImageResource(story.profileImage)
            tvUsername.text = story.username

            // Menambahkan interaksi klik
            itemView.setOnClickListener {
                Toast.makeText(
                    itemView.context,
                    "Story dari ${story.username} diklik!",
                    Toast.LENGTH_SHORT
                ).show()
                // Di sini Anda bisa menambahkan logika untuk membuka halaman story
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(storyList[position])
    }

    override fun getItemCount(): Int = storyList.size
}