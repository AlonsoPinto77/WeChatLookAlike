package com.thoughtworks.moments.api.entry

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Sender(
    val nick : String?,
    val username : String?,
    val avatar : String?
)