plugins {
    id("com.android.application")
}

// Nomor versi naik otomatis setiap kali GitHub Actions membangun APK.
val buildNumber = System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull() ?: 1

android {
    namespace = "io.github.rihanmustafatech.pajakop"
    compileSdk = 35

    defaultConfig {
        applicationId = "io.github.rihanmustafatech.pajakop"
        minSdk = 24
        targetSdk = 35
        versionCode = buildNumber
        versionName = "1.0.$buildNumber"
    }

    // Kunci tanda tangan tetap: APK versi baru bisa dipasang menimpa versi lama.
    signingConfigs {
        create("app") {
            storeFile = file("pajakop.keystore")
            storePassword = "pajakop123"
            keyAlias = "pajakop"
            keyPassword = "pajakop123"
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("app")
        }
        getByName("debug") {
            signingConfig = signingConfigs.getByName("app")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }
}
