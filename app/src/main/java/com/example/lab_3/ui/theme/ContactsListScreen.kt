package com.example.lab_3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Екран відображення списку контактів із кнопкою додавання
@Composable
fun ContactListScreen(
    contacts: List<Contact>, // Список контактів для відображення
    onContactClick: (Int) -> Unit, // Обробник натискання на контакт (передача ID)
    onAddClick: () -> Unit // Обробник натискання на кнопку додавання
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Вертикальний список
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp), // Відступи навколо списку
            verticalArrangement = Arrangement.spacedBy(8.dp) // Проміжок між елементами списку
        ) {
            // Генерація елементів списку на основі колекції контактів
            items(contacts) { contact ->
                ContactItem(
                    contact = contact,
                    onClick = { onContactClick(contact.id) }
                )
            }
        }

        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("+", style = MaterialTheme.typography.headlineMedium)
        }
    }
}

// Окремий елемент списку, що відображає інформацію про один контакт
@Composable
fun ContactItem(
    contact: Contact, // Об'єкт контакту
    onClick: () -> Unit // Дія при натисканні на картку
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Відображення імені контакту
            Text(
                text = contact.name,
                style = MaterialTheme.typography.titleMedium
            )
            // Відображення номера телефону
            Text(
                text = contact.phone,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant // Колір вторинного тексту
            )
        }
    }
}