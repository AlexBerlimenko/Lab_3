package com.example.lab_3

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

// 1. Опис структури контакта
data class Contact(
    val id: Int,
    val name: String,
    val phone: String,
    val email: String = ""
)

class ContactsViewModel : ViewModel() {
    // 2. Єдиний список контактів для всіх екранів
    private val _contacts = mutableStateListOf<Contact>()
    val contacts: List<Contact> = _contacts

    init {
        // Тестові дані
        _contacts.add(Contact(1, "Марія Сидоренко", "+380 50 123 45 07", "maria@example.com"))
        _contacts.add(Contact(2, "Іван Петренко", "+380 66 987 65 43", ""))
        _contacts.add(Contact(3, "Олена Коваленко", "+380 95 555 11 22", ""))
    }

    // 3. Функції управління даними
    fun getContactById(id: Int): Contact? = _contacts.find { it.id == id }

    fun addContact(name: String, phone: String, email: String) {
        val nextId = (_contacts.maxOfOrNull { it.id } ?: 0) + 1
        _contacts.add(Contact(nextId, name, phone, email))
    }

    fun updateContact(id: Int, name: String, phone: String, email: String) {
        val index = _contacts.indexOfFirst { it.id == id }
        if (index != -1) {
            _contacts[index] = Contact(id, name, phone, email)
        }
    }

    fun deleteContact(id: Int) {
        _contacts.removeAll { it.id == id }
    }
}