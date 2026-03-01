package com.example.orbit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun  MyApp() {
    var chapterName by remember { mutableStateOf("") }
    var chapters by remember { mutableStateOf(listOf<String>()) }

    Column() {

        OutlinedTextField(
            value = chapterName,
            label = { Text("章を入力") },
            onValueChange = { newText ->
                chapterName = newText
            }
        )

        Button(
            onClick = {
                if (chapterName.isNotBlank()) {
                    chapters = chapters + chapterName
                    chapterName = ""
                }
            }
        ) {
            Text(stringResource(R.string.add_button))
        }

        for (chapter in chapters) {
            Text(chapter)
        }
    }
}