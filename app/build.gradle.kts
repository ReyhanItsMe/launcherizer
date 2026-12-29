import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// ---------------------------------------------------------------------------
// Signing config (release)
// Passwords are NEVER hardcoded here.
// Resolution order for every value:
//   1. Environment variable
//   2. keystore.properties in the project root (git-ignored, see
//      keystore.properties.example)
// Env vars: KEYSTORE_PASS, KEY_ALIAS, KEY_PASS, KEYSTORE_FILE (optional)
// keystore.properties keys: storePassword, keyAlias, keyPassword, storeFile
// ---------------------------------------------------------------------------
val keystoreProperties = Properties()
val keystorePropertiesFile = rootProject.file("keystore.properties")
if (keystorePropertiesFile.exists()) {
    keystorePropertiesFile.inputStream().use { keystoreProperties.load(it) }
}

fun envOrProperty(envName: String, propertyKey: String): String? =
    System.getenv(envName)?.takeIf { it.isNotBlank() }
        ?: keystoreProperties.getProperty(propertyKey)?.takeIf { it.isNotBlank() }

android {
    namespace = "com.laucherizer.max"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.laucherizer.max"
        minSdk = 30
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        // TODO: testInstrumentationRunner only when instrumented tests are added.
    }

    signingConfigs {
        create("release") {
            val storeFilePath = envOrProperty("KEYSTORE_FILE", "storeFile")
                ?: "secrets/release.jks"
            storeFile = rootProject.file(storeFilePath)
            storePassword = envOrProperty("KEYSTORE_PASS", "storePassword")
            keyAlias = envOrProperty("KEY_ALIAS", "keyAlias") ?: "laucherizer"
            keyPassword = envOrProperty("KEY_PASS", "keyPassword")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isDebuggable = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        viewBinding = true
        compose = false
    }
}

dependencies {
    // Scaffold only: intentionally NO dependencies.
    // TODO: add dependencies only together with the feature that needs them.
    // No network dependencies. The INTERNET permission in the manifest is a
    // declaration only; no networking code exists in this scaffold.
}
