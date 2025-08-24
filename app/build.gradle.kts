plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.myapplication"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose) // This also brings in activity-compose:1.10.1 or newer via libs
    implementation(platform(libs.androidx.compose.bom)) // This ensures consistent versions for Compose libraries
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // Ensure this is the same BOM as above
    androidTestImplementation(libs.androidx.ui.test.junit4)

    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // The following were duplicates or already covered by the BOM and libs:
    // implementation(platform("androidx.compose:compose-bom:2024.09.00")) // Already declared with libs.androidx.compose.bom
    // implementation("androidx.compose.ui:ui") // Already declared with libs.androidx.ui
    // implementation("androidx.compose.ui:ui-graphics") // Already declared with libs.androidx.ui.graphics
    // implementation("androidx.compose.ui:ui-tooling-preview") // Already declared with libs.androidx.ui.tooling.preview
    // implementation("androidx.compose.material3:material3") // Already declared with libs.androidx.material3
    // implementation("androidx.activity:activity-compose:1.10.1") // Already declared with libs.androidx.activity.compose
    // debugImplementation("androidx.compose.ui:ui-tooling") // Already declared with libs.androidx.ui.tooling
    // debugImplementation("androidx.compose.ui:ui-test-manifest") // Already declared with libs.androidx.ui.test.manifest
}