plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.dbp_app_tf"
    compileSdk {
        version = release(34)
    }

    defaultConfig {
        applicationId = "com.example.dbp_app_tf"
        minSdk = 24
        targetSdk = 34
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // --- NÚCLEO ANDROID (Versiones Estables) ---
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.1")

    // --- EL CULPABLE DEL CRASH ---
    // Tu 'libs' estaba usando una versión alpha. Aquí forzamos la estable 1.9.0
    implementation("androidx.activity:activity-compose:1.9.0")

    // --- JETPACK COMPOSE (Interfaz Gráfica) ---
    // Usamos el BOM para coordinar todas las versiones de Compose
    implementation(platform("androidx.compose:compose-bom:2024.04.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // --- NAVEGACIÓN (La que necesitamos para tu Login/Dashboard) ---
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // --- ICONOS MÉDICOS ---
    implementation("androidx.compose.material:material-icons-extended:1.6.8")

    // --- TESTING (Déjalos así, no afectan el crash) ---
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.04.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    //implementation("androidx.navigation:navigation-compose:2.8.0")

    // Y ya que estamos, asegura esta también para los iconos:
    //implementation("androidx.compose.material:material-icons-extended:1.6.8")
}