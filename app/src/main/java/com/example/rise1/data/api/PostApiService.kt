package com.example.rise1.data.api

import com.example.rise1.data.model.Post
import retrofit2.http.GET
import retrofit2.http.Path

interface PostApiService {

    @GET("posts")
    suspend fun getPosts(): List<Post>

    /*
     * TODO: EXERCISE 1 - Add the single post detail API endpoint.
     * 
     * Instructions:
     * 1. Define a GET endpoint matching "posts/{id}".
     * 2. Use the @Path annotation to pass the ID dynamically.
     * 3. Make it a suspend function that returns a Post object.
     * 
     * Example:
     * @GET("posts/{id}")
     * suspend fun getPostDetail(@Path("id") id: Int): Post
     */

    @GET("posts/{id}")
    suspend fun getPostDetail(@Path("id") id : Int): Post
}
