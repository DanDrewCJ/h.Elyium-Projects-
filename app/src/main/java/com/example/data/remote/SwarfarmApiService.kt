package com.example.data.remote

import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url
import java.util.concurrent.TimeUnit

interface SwarfarmApiService {

  @GET("api/v2/monsters/")
  suspend fun getMonstersPage(
    @Query("obtainable") obtainable: Boolean = true,
    @Query("page") page: Int = 1,
    @Query("format") format: String = "json"
  ): ResponseBody

  @GET("api/v2/monsters/")
  suspend fun getMonstersPageByAwaken(
    @Query("obtainable") obtainable: Boolean = true,
    @Query("awaken_level") awakenLevel: Int,
    @Query("page") page: Int = 1,
    @Query("format") format: String = "json"
  ): ResponseBody

  @GET
  suspend fun getByAbsoluteUrl(@Url url: String): ResponseBody

  companion object {
    const val BASE_URL = "https://swarfarm.com/"
    const val MONSTER_IMAGE_BASE = "https://swarfarm.com/static/herders/images/monsters/"

    fun create(): SwarfarmApiService {
      val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .addInterceptor { chain ->
          val req = chain.request().newBuilder()
            .header("Accept", "application/json")
            .header("User-Agent", "SkyArenaLab/1.0 (Android)")
            .build()
          chain.proceed(req)
        }
        .build()

      return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .build()
        .create(SwarfarmApiService::class.java)
    }
  }
}
