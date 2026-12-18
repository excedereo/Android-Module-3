package com.example.practice3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.res.painterResource

data class Book(val title: String, val description: String, val image: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val books = List(20) { Book("Книга ${it + 1}", "Описание книги", android.R.drawable.ic_menu_agenda) }

            LazyColumn(Modifier.safeDrawingPadding().padding(12.dp)) {
                items(books) { book ->
                    Card(Modifier.fillMaxWidth().padding(4.dp)) {
                        Row(Modifier.padding(12.dp)) {
                            Image(painterResource(book.image), null, Modifier.size(48.dp))
                            Column(Modifier.padding(start = 12.dp)) {
                                Text(book.title, style = MaterialTheme.typography.titleMedium)
                                Text(book.description)
                            }
                        }
                    }
                }
            }
        }
    }
}
