package com.example.gamevault.model

import com.google.gson.annotations.SerializedName

data class User(
    val email: String,
    val username: String,
    val password: String? = null
)

data class Comment(
    val id: Int?,
    @SerializedName("animeid") val animeId: Int,
    val title: String,
    val content: String,
    val email: String,
    val username: String
)

data class CommentUpdate(
    val title: String,
    val content: String
)
