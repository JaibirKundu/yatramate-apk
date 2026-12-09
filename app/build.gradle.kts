plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.astracode.generated"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.astracode.generated.yatramate"
        minSdk = 26
        targetSdk = 35
        val ciRunNumber = (project.findProperty("versionCode")?.toString()?.toIntOrNull()
            ?: System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull())
            ?.coerceAtLeast(1)
        versionCode = ciRunNumber ?: 2
        versionName = "1.2.${ciRunNumber ?: 0}"
    }

    signingConfigs {
        create("staticDebug") {
            storeFile = rootProject.file("astracode-static.keystore")
            storePassword = "astracode123"
            keyAlias = "astracode"
            keyPassword = "astracode123"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("staticDebug")
        }
        debug {
            signingConfig = signingConfigs.getByName("staticDebug")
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
        compose = true
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
}