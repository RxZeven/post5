package com.rija.post5

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {


    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var postAdapter: PostAdapter
    private val postList = mutableListOf<Post>()

    private lateinit var storiesRecyclerView: RecyclerView
    private lateinit var storyAdapter: StoryAdapter
    private val storyList = mutableListOf<Story>()

    private var selectedImageUri: Uri? = null
    private var bottomSheetImageView: ImageView? = null
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            bottomSheetImageView?.setImageURI(it)
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        recyclerView = findViewById(R.id.recycler_view)
        storiesRecyclerView = findViewById(R.id.recycler_view_stories)
        fabAdd = findViewById(R.id.fab_add)


        setupStories()
        setupPosts()


        fabAdd.setOnClickListener {
            showAddOrEditDialog(null)
        }
    }

    private fun setupStories() {
        storyList.add(Story("minda_04", R.drawable.profil1))
        storyList.add(Story("rubi_comm", R.drawable.profil2))
        storyList.add(Story("rizka", R.drawable.profil3))
        storyList.add(Story("amelia", R.drawable.profil4))
        storyList.add(Story("budi_a", R.drawable.profil5))
        storyList.add(Story("minda_04", R.drawable.profil1))
        storyList.add(Story("rubi_comm", R.drawable.profil2))
        storyList.add(Story("rizka", R.drawable.profil3))
        storyList.add(Story("amelia", R.drawable.profil4))
        storyList.add(Story("budi_a", R.drawable.profil5))

        storyAdapter = StoryAdapter(storyList)
        storiesRecyclerView.adapter = storyAdapter
        storiesRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
    }



    private fun setupPosts() {
        postAdapter = PostAdapter(postList) { post, view ->
            showPopupMenu(post, view)
        }
        recyclerView.adapter = postAdapter
        addInitialData()
    }

    private fun getUriFromDrawable(drawableId: Int): Uri {
        return Uri.parse("android.resource://$packageName/$drawableId")
    }

    private fun addInitialData() {
        // Menambahkan beberapa data awal untuk ditampilkan
        postList.add(Post(username = "intan_dwi",
            caption = "Liburan ke pantai 🌊",
            imageUri = getUriFromDrawable(R.drawable.potingan1)))
        postList.add(Post(username = "minda_04",
            caption = "Hari yang menyenangkan! ☀️",
            imageUri = getUriFromDrawable(R.drawable.postingan2)))
        postAdapter.notifyDataSetChanged()
    }

    private fun showAddOrEditDialog(postToEdit: Post?) {
        val dialog = BottomSheetDialog(this)
        // PERBAIKI JUGA INI: Pastikan nama layout dialog sudah benar
        val view = layoutInflater.inflate(R.layout.add_postt, null)
        dialog.setContentView(view)

        val etUsername = view.findViewById<EditText>(R.id.et_username)
        val etCaption = view.findViewById<EditText>(R.id.et_caption)
        val btnAddImage = view.findViewById<Button>(R.id.btn_add_image)
        bottomSheetImageView = view.findViewById(R.id.iv_preview)
        val btnSave = view.findViewById<Button>(R.id.btn_save)

        if (postToEdit != null) {
            // Mode Edit
            etUsername.setText(postToEdit.username)
            etCaption.setText(postToEdit.caption)
            selectedImageUri = postToEdit.imageUri
            bottomSheetImageView?.setImageURI(selectedImageUri)
            btnSave.text = "Simpan Perubahan"
        } else {
            // Mode Tambah
            btnSave.text = "Simpan"
        }

        btnAddImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        btnSave.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val caption = etCaption.text.toString().trim()

            if (username.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Isi semua kolom dan pilih gambar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (postToEdit != null) {
                // Update Post
                postToEdit.username = username
                postToEdit.caption = caption
                postToEdit.imageUri = selectedImageUri
                postAdapter.updatePost(postToEdit)
                Toast.makeText(this, "Post diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                // Add New Post
                val newPost = Post(username = username, caption = caption, imageUri = selectedImageUri)
                postAdapter.addPost(newPost)
                recyclerView.scrollToPosition(0) // Scroll ke atas
            }

            selectedImageUri = null // Reset
            dialog.dismiss()
        }

        dialog.setOnDismissListener {
            selectedImageUri = null
            bottomSheetImageView = null
        }

        dialog.show()
    }

    private fun showPopupMenu(post: Post, view: View) {
        val popupMenu = PopupMenu(this, view)
        // PERBAIKI JUGA INI: Pastikan nama file menu sudah benar
        popupMenu.menuInflater.inflate(R.menu.menu, popupMenu.menu)
        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_edit -> {
                    showAddOrEditDialog(post)
                    true
                }
                R.id.menu_delete -> {
                    postAdapter.removePost(post)
                    Toast.makeText(this, "Post dihapus", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        popupMenu.show()
    }
}
