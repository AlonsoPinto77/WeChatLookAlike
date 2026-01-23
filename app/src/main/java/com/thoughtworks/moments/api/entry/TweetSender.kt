package com.thoughtworks.moments.api.entry

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class TweetSender(
    val nick: String,
    val username: String,
    val avatar: String
)