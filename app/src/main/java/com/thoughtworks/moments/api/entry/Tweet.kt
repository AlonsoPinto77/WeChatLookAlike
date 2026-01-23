package com.thoughtworks.moments.api.entry

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Tweet(
    val content: String?,
    val sender : Sender,
    val images: List<TweetImage>?,
    val comment: List<Comment>?
)