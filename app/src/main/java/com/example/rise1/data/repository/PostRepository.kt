package com.example.rise1.data.repository

import com.example.rise1.data.model.Post

interface PostRepository {
    suspend fun getPosts(): Result<List<Post>>

    /*
     * TODO: EXERCISE 1 - Add repository method to fetch post details.
     * 
     * Instructions:
     * 1. Declare a suspend function 'getPostDetail' taking 'id: Int' as a parameter.
     * 2. Wrap the return type in Kotlin's 'Result<Post>' to support clean error handling.
     * 
     * Example:
     * suspend fun getPostDetail(id: Int): Result<Post>
     */

    suspend fun getPostDetails(id : Int): Result<Post>
}
