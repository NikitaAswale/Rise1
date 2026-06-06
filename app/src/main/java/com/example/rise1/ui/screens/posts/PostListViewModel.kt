package com.example.rise1.ui.screens.posts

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

sealed interface PostListUiState {
    object Loading : PostListUiState
    data class Success(val posts: List<Post>) : PostListUiState
    data class Error(val message: String) : PostListUiState
}

@HiltViewModel
class PostListViewModel @Inject constructor(
    private val repository: PostRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PostListUiState>(PostListUiState.Loading)
    val uiState: StateFlow<PostListUiState> = _uiState.asStateFlow()

    /*
     * TODO: EXERCISE 2 - Define state for list visibility (show/hide).
     * 
     * Instructions:
     * 1. Declare a private _isListVisible MutableStateFlow initialized to true.
     * 2. Expose it as a read-only StateFlow: val isListVisible: StateFlow<Boolean>
     * 3. Create a function 'toggleListVisibility()' that toggles the value.
     * 
     * Un-comment and complete the code below for Exercise 2:
     */
    /*
    private val _isListVisible = MutableStateFlow(true)
    val isListVisible: StateFlow<Boolean> = _isListVisible.asStateFlow()

    fun toggleListVisibility() {
        _isListVisible.value = !_isListVisible.value
    }
    */

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            _uiState.value = PostListUiState.Loading
            repository.getPosts()
                .onSuccess { posts ->
                    _uiState.value = PostListUiState.Success(posts)
                }
                .onFailure { exception ->
                    _uiState.value = PostListUiState.Error(
                        exception.localizedMessage ?: "An unexpected error occurred"
                    )
                }
        }
    }
}
