plugins {
    id("com.android.application")
    kotlin("android")
    kotlin("kapt")
}

android {
    compileSdk = 34
    defaultConfig {
        applicationId "com.assistent.skynetapp"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "0.4"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            // Use signing config when provided via environment on CI
            signingConfig = signingConfigs.getByName("release")
        }
    }
    namespace = "com.assistent.skynetapp"
    signingConfigs {
        create("release") {
            // Bitrise: set these environment variables in the app's Code Signing settings or in Workflow Env Vars
            val keystorePath = System.getenv("ANDROID_KEYSTORE_PATH") ?: ""
            if (keystorePath.isNotBlank()) {
                storeFile = file(keystorePath)
            }
            storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
            keyAlias = System.getenv("ANDROID_KEY_ALIAS")
            keyPassword = System.getenv("ANDROID_KEY_PASSWORD")
        }
    }

}

repositories {
    // If you add AARs (e.g., Picovoice/Porcupine), you may need to add flatDir or maven repo entries here.
}

dependencies {
    implementation("androidx.core:core-ktx:1.10.1")
    implementation("androidx.compose.ui:ui:1.5.0")
    implementation("androidx.compose.material:material:1.5.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
    implementation("androidx.activity:activity-compose:1.8.0")
    implementation("androidx.room:room-runtime:2.5.2")
    kapt("androidx.room:room-compiler:2.5.2")
    implementation("androidx.room:room-ktx:2.5.2")
    implementation("com.google.accompanist:accompanist-permissions:0.30.1")

    // Networking & JSON (Gemini placeholder)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.google.code.gson:gson:2.10.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ExoPlayer for audio
    implementation("com.google.android.exoplayer:exoplayer:2.19.0")

    // ===== Optional / recommended offline wake-word & speech libs =====\n    implementation("ai.picovoice:porcupine-android:3.0.3")\n    implementation("com.alphacephei:vosk-android:0.3.70")\n
    // Porcupine (Picovoice) and Vosk have platform-specific artifacts (AARs or native libs).
    // Add their AAR/native libs to app/libs/ and configure flatDir/maven repo if you obtain them.
    // Example (if you add Porcupine AAR):
    // implementation(name = "porcupine-android-x.x.x", ext = "aar")
    //
    // Vosk example (if using maven artifact):
    // implementation("org.vosk:vosk-android:0.3.42") // add when available

    // ===== Spotify / Media integration =====
    // For full Spotify playback you must register your app and add Spotify SDK.
    // Example placeholder (uncomment after adding SDK):
    // implementation("com.spotify.android:spotify-app-remote-release:0.7.0")
}
