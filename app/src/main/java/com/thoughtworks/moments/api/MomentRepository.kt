package com.thoughtworks.moments.api

import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.User

open class MomentRepository(private val momentService: MomentService = RetrofitClient.instance.create(MomentService::class.java)) {

  open suspend fun fetchUser(): User {
    return momentService.user("jsmith")
  }

  open suspend fun fetchTweets(): List<Tweet> {
    return momentService.tweets("jsmith").filter { !it.content.isNullOrEmpty() }
  }

}