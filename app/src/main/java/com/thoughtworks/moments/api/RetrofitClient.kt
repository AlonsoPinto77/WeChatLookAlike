package com.thoughtworks.moments.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitClient {


  private const val BASE_URL = "http://192.168.31.182:2727/"
  private var _instance: Retrofit? = null

  val instance: Retrofit
    get() {
      if (_instance == null) {
        _instance = Retrofit.Builder()
          .baseUrl(BASE_URL)
          .client(OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().also {
              it.setLevel(HttpLoggingInterceptor.Level.BASIC)
            })
            .build())
          .addConverterFactory(MoshiConverterFactory.create())
          .build()
      }
      return _instance!!
    }
}