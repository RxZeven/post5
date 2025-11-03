package com.rija.post5

import android.net.Uri

data class Post(
    var id: Long = System.currentTimeMillis(),
    var username: String,
    var caption: String,
    var imageUri: Uri?
)