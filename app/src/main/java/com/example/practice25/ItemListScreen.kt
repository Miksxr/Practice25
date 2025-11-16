package com.example.practice25

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.TextField

@Composable
fun ItemListScreen(viewModel: MainViewModel) {
    val items by viewModel.items.collectAsState()

    var isAddDialogOpen by remember { mutableStateOf(false) }
    var editItem by remember { mutableStateOf<Item?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { isAddDialogOpen = true }) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { paddingValues ->
        LazyColumn(Modifier.padding(paddingValues)) {
            items(items) { item ->
                ItemCard(
                    item = item,
                    onEdit = { editItem = item },
                    onDelete = { viewModel.deleteItem(item) }
                )
            }
        }
    }

    if (isAddDialogOpen) {
        AddOrEditDialog(
            onDismiss = { isAddDialogOpen = false },
            onConfirm = { title, desc ->
                viewModel.addItem(title, desc)
                isAddDialogOpen = false
            }
        )
    }

    editItem?.let { item ->
        AddOrEditDialog(
            item = item,
            onDismiss = { editItem = null },
            onConfirm = { title, desc ->
                viewModel.updateItem(item.copy(title = title, description = desc))
                editItem = null
            }
        )
    }
}

@Composable
fun ItemCard(
    item: Item,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(item.description)

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onEdit) { Text("Редактировать") }
                TextButton(onClick = onDelete) { Text("Удалить") }
            }
        }
    }
}

@Composable
fun AddOrEditDialog(
    item: Item? = null,
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(item?.title ?: "") }
    var description by remember { mutableStateOf(item?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (item == null) "Добавить" else "Редактировать") },
        text = {
            Column {
                TextField(value = title, onValueChange = { title = it }, label = { Text("Название") })
                TextField(value = description, onValueChange = { description = it }, label = { Text("Описание") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(title, description) }) {
                Text("Сохранить")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) { Text("Отмена") }
        }
    )
}

