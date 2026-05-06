plugins {
    // Підключення плагіна для Android-застосунку
    alias(libs.plugins.android.application)
    // Підключення підтримки Jetpack Compose для Kotlin
    alias(libs.plugins.kotlin.compose)
}

android {
    // Визначення унікального ідентифікатора пакета застосунку
    namespace = "com.example.lab_3"
    // Версія SDK, що використовується для компіляції проєкту
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.lab_3"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        // Активація підтримки функціоналу Jetpack Compose
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // Керування версіями бібліотек Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Підключення модуля навігації для Jetpack Compose
    implementation(libs.androidx.navigation.compose)
    // Підключення компонентів для роботи з ViewModel у Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Залежності для тестування застосунку
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}