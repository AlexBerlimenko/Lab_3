package com.example.lab_3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Екран детального перегляду контакту
@Composable
fun DetailsContactScreen(
    contact: Contact,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Картка з інформацією про контакт
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = contact.name,
                    style = MaterialTheme.typography.headlineMedium
                )

                HorizontalDivider()

                // Відображення телефону
                Row {
                    Text("📞 ", style = MaterialTheme.typography.bodyLarge)
                    Text(contact.phone, style = MaterialTheme.typography.bodyLarge)
                }

                // Відображення email
                if (contact.email.isNotBlank()) {
                    Row {
                        Text("✉️ ", style = MaterialTheme.typography.bodyLarge)
                        Text(contact.email, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Кнопка редагування
        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Редагувати")
        }

        // Кнопка видалення
        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Видалити")
        }

        // Кнопка повернення назад
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Назад")
        }
    }
}