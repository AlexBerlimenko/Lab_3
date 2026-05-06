package com.example.lab_3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Екран додавання або редагування контакту
@Composable
fun AddContactScreen(
    contactId: Int? = null, // ID для редагування (null для нового)
    viewModel: ContactsViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    // Завантаження даних у разі редагування
    val editingContact = contactId?.let { viewModel.getContactById(it) }

    // Стани полів введення
    var name by remember { mutableStateOf(editingContact?.name ?: "") }
    var phone by remember { mutableStateOf(editingContact?.phone ?: "") }
    var email by remember { mutableStateOf(editingContact?.email ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Заголовок залежно від режиму
        Text(
            text = if (contactId == null) "Новий контакт" else "Редагування контакту",
            style = MaterialTheme.typography.headlineSmall
        )

        // Поле для імені
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Ім'я") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Поле для телефону
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Телефон") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Поле для email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email (опціонально)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Кнопка збереження
            Button(
                onClick = {
                    if (contactId == null) {
                        viewModel.addContact(name, phone, email)
                    } else {
                        viewModel.updateContact(contactId, name, phone, email)
                    }
                    onSave()
                },
                modifier = Modifier.weight(1f),
                enabled = name.isNotBlank() && phone.isNotBlank()
            ) {
                Text("Зберегти")
            }

            // Кнопка скасування
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f)
            ) {
                Text("Скасувати")
            }
        }
    }
}