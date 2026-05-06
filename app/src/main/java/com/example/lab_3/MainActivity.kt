package com.example.lab_3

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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab_3.ui.theme.Lab_3Theme

// Головний клас активності, який ініціалізує інтерфейс користувача
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab_3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Об'єкт, що містить константи маршрутів для навігації
sealed class Screen(val route: String) {
    // Маршрут для екрану зі списком контактів
    object ContactsList : Screen("contacts")

    // Маршрут для екрану додавання або редагування контакту з опціональним параметром
    object AddContact : Screen("add?contactId={contactId}") {
        // Функція для формування рядка маршруту з урахуванням наявності ID контакту
        fun createRoute(contactId: Int? = null): String {
            return if (contactId != null) "add?contactId=$contactId" else "add"
        }
    }

    // Маршрут для екрану деталей контакту з обов'язковим параметром ID
    object Details : Screen("details/{contactId}") {
        // Функція для формування рядка маршруту з ID контакту
        fun createRoute(contactId: Int) = "details/$contactId"
    }
}

// Компонент навігації, який керує переходами між екранами
@Composable
fun AppNavigation(modifier: Modifier = Modifier, viewModel: ContactsViewModel = viewModel()) {
    // Створення контролера навігації
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.ContactsList.route, // Початковий екран (список контактів)
        modifier = modifier
    ) {
        // Екран 1: Відображення списку всіх контактів
        composable(Screen.ContactsList.route) {
            ContactListScreen(
                contacts = viewModel.contacts,
                onContactClick = { contactId: Int ->
                    // Перехід до екрану деталей вибраного контакту
                    navController.navigate(Screen.Details.createRoute(contactId))
                },
                onAddClick = {
                    // Перехід до екрану додавання нового контакту
                    navController.navigate(Screen.AddContact.createRoute())
                }
            )
        }

        // Екран 2: Форма для додавання нового або редагування існуючого контакту
        composable(
            route = Screen.AddContact.route,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            // Отримання аргументу contactId з рядка запиту
            val contactIdString = backStackEntry.arguments?.getString("contactId")
            val contactId = contactIdString?.toIntOrNull()

            AddContactScreen(
                contactId = contactId,
                viewModel = viewModel,
                onSave = { navController.popBackStack() }, // Повернення назад після збереження
                onCancel = { navController.popBackStack() } // Повернення назад після скасування
            )
        }

        // Екран 3: Детальна інформація про обраний контакт
        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("contactId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            // Отримання ID контакту з аргументів маршруту
            val contactId = backStackEntry.arguments?.getInt("contactId")
            val contact = contactId?.let { viewModel.getContactById(it) }

            if (contact != null) {
                DetailsContactScreen(
                    contact = contact,
                    onEditClick = {
                        // Перехід до екрану редагування поточного контакту
                        navController.navigate(Screen.AddContact.createRoute(contact.id))
                    },
                    onDeleteClick = {
                        // Видалення контакту та повернення до списку
                        viewModel.deleteContact(contact.id)
                        navController.popBackStack()
                    },
                    onBackClick = {
                        // Повернення до попереднього екрану
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    Lab_3Theme {
        Scaffold { Text("Navigation Preview", modifier = Modifier.padding(it)) }
    }
}