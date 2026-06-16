package com.example.rise1.ui.screens.posts

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rise1.data.model.Post
import com.example.rise1.data.repository.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface PostDetailUiState {
    object Loading : PostDetailUiState
    data class Success(val post: Post) : PostDetailUiState
    data class Error(val message: String) : PostDetailUiState
}

@HiltViewModel
class PostDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    /*
     * TODO: EXERCISE 1 - Inject the PostRepository here.
     * Un-comment the line below:
     * private val repository: PostRepository
     */
    private val repository: PostRepository
) : ViewModel() {

    // Retrieve the postId passed from navigation
    private val postIdString: String = checkNotNull(savedStateHandle["postId"])
    val postId: Int = postIdString.toIntOrNull() ?: 1

    private val _uiState = MutableStateFlow<PostDetailUiState>(PostDetailUiState.Loading)
    val uiState: StateFlow<PostDetailUiState> = _uiState.asStateFlow()

    init {
        fetchPostDetail(postId)
    }

    private fun loadMockPostDetail() {
        // Initially, we just return a static mock post to demonstrate UI.
        val mockPost = Post(
            userId = 1,
            id = postId,
            title = "Mock Post Title for ID $postId",
            body = "This is a static mock body. The student needs to integrate the Retrofit API to fetch this post dynamically from the network using the repository."
        )
        _uiState.value = PostDetailUiState.Success(mockPost)
    }

    /*
     * TODO: EXERCISE 1 - Fetch real post detail from the repository.
     * 
     * Instructions:
     * 1. Un-comment the constructor injection for 'repository' above.
     * 2. Replace the call to 'loadMockPostDetail()' in the init block with 'fetchPostDetail(postId)'.
     * 3. Implement 'fetchPostDetail(id: Int)' using viewModelScope.launch.
     * 4. Call repository.getPostDetail(id) and update _uiState with Success/Error.
     * 
     Hint: */

    fun fetchPostDetail(id: Int) {
        viewModelScope.launch {
            _uiState.value = PostDetailUiState.Loading
            repository.getPostDetails(id)
                .onSuccess { post ->
                    _uiState.value = PostDetailUiState.Success(post)
                }
                .onFailure { exception ->
                    _uiState.value = PostDetailUiState.Error(
                        exception.localizedMessage ?: "Failed to fetch post details"
                    )
                }
        }
    }

}
