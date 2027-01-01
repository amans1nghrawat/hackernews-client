package com.amans1nghrawat.hackernews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amans1nghrawat.hackernews.ui.theme.HackerNewsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HackerNewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val titles = listOf(
        "Show HN: I built my first Android app",
        "Kotlin is now my favorite language",
        "Why offline-first matters",
        "The hidden cost of bad caching",
        "I got an internship - here's how",
        "Native Android is the future!",
        "I'm learning Kotlin fundamentals",
        "Instead of flutter, i chose to learn native development",
        "KMP may be the future of cross-platform development",
        "I'm leaning by building projects",
        "Skipping the tutorial hell",
        "Projects are evidences to your journey",
        "Also, maintaining a journal for progress",
        "Compose is better than XML",
        "I love building apps",
        "This is my Day 2 of building",
        "I'll be consistent to learning",
        "Column is a composable function",
        "This is a Hacker news client",
        "What is Retrofit?",
        "There's a repo for this in GitHub"

    )
    Column(
        modifier = modifier.verticalScroll(rememberScrollState())
    ) {
        titles.forEach { title ->
            Text(
                text = title,
                fontSize = 18.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HackerNewsTheme {
        Greeting("Android")
    }
}