package com.train.workmanagerdemo

import com.train.workmanagerdemo.model.Post
import okhttp3.Response
import retrofit2.http.GET



interface DemoApi {

    @GET("posts/1")
    suspend fun getPost(): retrofit2.Response<Post>
}