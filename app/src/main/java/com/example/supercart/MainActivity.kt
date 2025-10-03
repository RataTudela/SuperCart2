package com.example.supercart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.supercart.ui.theme.Conversation
import com.example.supercart.ui.theme.Message
import com.example.supercart.ui.theme.MessageCard
import com.example.supercart.ui.theme.SuperCartTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperCartTheme {
                Conversation(listOf(
                    Message("Rata", "Hey, take a look at Jetpack Compose, it's great!"),
                    Message("Android", "Yeah, it's the future of UI in Android."),
                    Message("Chamoy", "I love Jetpack Compose 😺"),
                    Message("Rata", "Shall we try it with a LazyColumn?"),
                    Message("Android", "Of course! Much cleaner UI.")
                ))
                }

        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SuperCartTheme {
        Greeting("Android")
    }
}