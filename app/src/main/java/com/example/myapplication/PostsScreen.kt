package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.PostsViewModel
import com.example.myapplication.ui.ThemeViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PostsScreen(vm: PostsViewModel) {

    // GIVEN: watch the list of posts
    val posts by vm.posts.collectAsStateWithLifecycle()

    var editing by remember { mutableStateOf<Post?>(null) }
    var showEditor by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { editing = null; showEditor = true }) {
                Icon(Icons.Default.Add, contentDescription = "New post")
            }
        }
    ) { padding ->
        if (posts.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), Alignment.Center) {
                Text("No posts yet. Tap + to write your first one.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(posts, key = { it.id }) { post ->
                    PostCard(
                        post = post,
                        onEdit = { editing = post; showEditor = true },
                        onDelete = { vm.deletePost(post) },
                    )
                }
            }
        }
    }

    if (showEditor) {
        PostEditorDialog(
            initialText = editing?.content ?: "",
            onDismiss = { showEditor = false },
            onSave = { newText ->
                val current = editing
                if (current == null) {
                    vm.addPost(newText)
                } else {
                    vm.editPost(current, newText)
                }
                showEditor = false
            },
        )
    }
}

@Composable
fun ProfileScreen(postsVm: PostsViewModel, themeVm: ThemeViewModel) {

    val posts by postsVm.posts.collectAsStateWithLifecycle()

    val darkTheme by themeVm.isDarkTheme.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Default.AccountCircle, null, Modifier.size(96.dp))
        Spacer(Modifier.height(8.dp))
        Text("Samantha Gayle Oliveros", style = MaterialTheme.typography.headlineSmall)
        Text("@sgoliveros", style = MaterialTheme.typography.bodyMedium)
        Text("BSIT-3-1 · Liceo de Cagayan University",
            style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(16.dp))
        Text("${posts.size} posts", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(24.dp))
        HorizontalDivider()
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Dark theme", modifier = Modifier.weight(1f))
            Switch(
                checked = darkTheme,
                onCheckedChange = { themeVm.onThemeChanged(it) },
            )
        }
    }
}

@Composable
fun PostCard(post: Post, onEdit: () -> Unit, onDelete: () -> Unit) {
    val time = remember(post.createdAt) {
        SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(Date(post.createdAt))
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(post.content, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(6.dp))
            Text(time, style = MaterialTheme.typography.labelSmall)
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEdit) { Text("Edit") }
                TextButton(onClick = onDelete) { Text("Delete") }
            }
        }
    }
}

@Composable
fun PostEditorDialog(
    initialText: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit,
) {
    var text by rememberSaveable { mutableStateOf(initialText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialText.isEmpty()) "New post" else "Edit post") },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("What's on your mind?") },
                minLines = 3,
            )
        },
        confirmButton = {
            TextButton(onClick = { onSave(text.trim()) }, enabled = text.isNotBlank()) {
                Text("Save")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}
