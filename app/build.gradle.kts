plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.listycity"

    // Must be at least 36 for your dependencies
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.listycity"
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
}

dependencies {
    // normal app dependencies from the template
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // JUnit 4 from the template (fine to keep, some tools expect it)
    testImplementation(libs.junit)

    // Android instrumentation tests
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ✅ JUnit 5 (Jupiter) using the BOM
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // ✅ JUnit Platform launcher (this fixes the “Failed to load JUnit Platform” error)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(files("C:/Users/Aliza Mazher/AppData/Local/Android/Sdk/platforms/android-36/android.jar"))
}

// ✅ Tell Gradle to run unit tests on JUnit 5
tasks.withType<Test> {
    useJUnitPlatform()
}