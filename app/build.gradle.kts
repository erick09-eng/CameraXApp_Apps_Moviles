plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Se comenta el plugin de compose porque tu código usa XML/ViewBinding
    // alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.android.example.cameraxapp"
    compileSdk = 36 // Manteniendo tu configuración actual

    defaultConfig {
        applicationId = "com.android.example.cameraxapp"
        minSdk = 21
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true // Necesario para ActivityMainBinding
        compose = false    // Desactivado para dar prioridad a XML
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Librerías de Interfaz (Lo que faltaba para quitar el rojo)
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity-ktx:1.8.0")

    // CameraX (Tus dependencias originales)
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.video)
    implementation(libs.androidx.camera.view)
    implementation(libs.androidx.camera.extensions)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}