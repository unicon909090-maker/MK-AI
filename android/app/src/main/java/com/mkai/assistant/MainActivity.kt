package com.mkai.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MKAIApp()
        }
    }
}

@Composable
fun MKAIApp() {
    var message by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(listOf("MK AI: Hello! আমি তোমার AI assistant।"))
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("MK AI", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(messages) { item ->
                    Text(item, modifier = Modifier.padding(8.dp))
                }
            }

            Row {
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("এখানে লিখো...") }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    if (message.isNotBlank()) {
                        messages = messages + "You: $message"
                        message = ""
                    }
                }) {
                    Text("Send")
                }
            }
        }
    }
}
