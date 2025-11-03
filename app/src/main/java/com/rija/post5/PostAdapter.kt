package com.rija.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PostAdapter(
    private val postList: MutableList<Post>,
    private val onMenuClick: (Post, View) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvUsername: TextView = itemView.findViewById(R.id.tv_username)
        private val ivPostImage: ImageView = itemView.findViewById(R.id.iv_post_image)
        private val tvCaption: TextView = itemView.findViewById(R.id.tv_caption)
        private val ivMenu: ImageView = itemView.findViewById(R.id.iv_menu)

        fun bind(post: Post) {
            tvUsername.text = post.username
            tvCaption.text = post.caption
            Glide.with(itemView.context).load(post.imageUri).into(ivPostImage)

            ivMenu.setOnClickListener {
                onMenuClick(post, it)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post5, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(postList[position])
    }

    override fun getItemCount(): Int = postList.size

    fun addPost(post: Post) {
        postList.add(0, post)
        notifyItemInserted(0)
    }

    fun updatePost(updatedPost: Post) {
        val index = postList.indexOfFirst { it.id == updatedPost.id }
        if (index != -1) {
            postList[index] = updatedPost
            notifyItemChanged(index)
        }
    }

    fun removePost(post: Post) {
        val index = postList.indexOf(post)
        if (index != -1) {
            postList.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}
