plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // ⬇️ Plugin de Google Maps Secrets (aplicado aquí) ⬇️
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
    // ⬇️ Plugin para que funcione Room ⬇️
    id("com.google.devtools.ksp") version "1.9.22-1.0.17"
}

android {
    // ⬇️ *** TU PAQUETE NUEVO *** ⬇️
    namespace = "mx.edu.utng.doloreshidalgoturismo"
    compileSdk = 34

    defaultConfig {
        applicationId = "mx.edu.utng.doloreshidalgoturismo"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }

    // El manual pide Java 17 [cite: 40-41]
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    // Necesario para Java 17
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Jetpack Compose [cite: 45-50]
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended-android:1.6.7")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.activity:activity-compose:1.8.2")

    // Google Maps para Compose [cite: 51-53]
    implementation("com.google.maps.android:maps-compose:4.3.3")
    implementation("com.google.android.gms:play-services-maps:18.2.0")

    // Room Database (para guardar los marcadores) [cite: 54-57]
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    // ⬇️ Reemplazamos 'annotationProcessor' por 'ksp' ⬇️
    ksp("androidx.room:room-compiler:2.6.1")

    // ViewModel y LiveData [cite: 58-60]
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // Coroutines (para operaciones asíncronas) [cite: 61-63]
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Dependencias base que podrías necesitar (no están en el manual pero son estándar)
    implementation("androidx.core:core-ktx:1.13.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}