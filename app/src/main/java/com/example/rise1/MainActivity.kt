package com.example.rise1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rise1.ui.screens.posts.PostDetailScreen
import com.example.rise1.ui.screens.posts.PostListScreen
import com.example.rise1.ui.theme.Rise1Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Rise1Theme {
                NavComponent()
            }
        }
    }
}

@Composable
fun NavComponent() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "posts_list"
    ) {
        composable("posts_list") {
            PostListScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }
        
        composable("post_detail/{postId}") { backStackEntry ->
            val postId = backStackEntry.arguments?.getString("postId") ?: ""
            PostDetailScreen(
                navController = navController,
                postId = postId,
                viewModel = hiltViewModel()
            )
        }
    }
}