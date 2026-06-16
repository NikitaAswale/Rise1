package com.example.rise1.data.repository

import com.example.rise1.data.api.PostApiService
import com.example.rise1.data.model.Post
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostRepositoryImpl @Inject constructor(
    private val apiService: PostApiService
) : PostRepository {

    override suspend fun getPosts(): Result<List<Post>> {
        return try {
            val response = apiService.getPosts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /*
     * TODO: EXERCISE 1 - Implement getPostDetail(id: Int) here.
     * 
     * Instructions:
     * 1. Override the 'getPostDetail(id)' method you declared in the PostRepository interface.
     * 2. Wrap the API call in a try-catch block to handle exceptions (like IOExceptions).
     * 3. Return Result.success(response) on success, or Result.failure(exception) on error.
     */

    override suspend fun getPostDetails(id: Int): Result<Post>{
        return try {
            val response1 = apiService.getPostDetail(id)
            Result.success(response1)
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}
