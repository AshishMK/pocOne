plugins {
    alias(libs.plugins.poc.android.application)
    alias(libs.plugins.poc.hilt)
    alias(libs.plugins.poc.android.application.compose)
    alias(libs.plugins.roborazzi)
    alias(libs.plugins.poc.android.application.jacoco)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.demo.poc"


    defaultConfig {
        applicationId = "com.demo.poc"

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "com.demo.poc.core.testing.AppTestRunner"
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
  /*  compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }*/
 /*   buildFeatures {
        compose = true
    }*/
    testOptions.unitTests.isIncludeAndroidResources = true
}

dependencies {
    implementation(project(":feature:home"))
    implementation(projects.core.data)
    implementation(projects.feature.detail)
    implementation(project(":core:designsystem"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.adaptive)
    implementation(libs.androidx.compose.material3.adaptive.layout)
    implementation(libs.androidx.compose.material3.adaptive.navigation)
    implementation(libs.androidx.compose.material3.windowSizeClass)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.tracing.ktx)
    implementation(libs.androidx.window.core)
    implementation(libs.kotlinx.coroutines.guava)
    implementation(libs.coil.kt)
    implementation(libs.kotlinx.serialization.json)

    ksp(libs.hilt.compiler)
    debugImplementation(libs.androidx.compose.ui.testManifest)
    debugImplementation(projects.uiTestHiltManifest)

    kspTest(libs.hilt.compiler)


    testImplementation(libs.kotlin.test)

    testImplementation(libs.androidx.navigation.testing)
    testImplementation(libs.robolectric)
    testImplementation(projects.core.testing)


    androidTestImplementation(projects.core.testing)
 androidTestImplementation(projects.core.dataTest)
   // androidTestImplementation(projects.core.datastoreTest)
    androidTestImplementation(libs.androidx.test.espresso.core)
    androidTestImplementation(libs.androidx.compose.ui.test)
    androidTestImplementation(libs.hilt.android.testing)

    androidTestImplementation(libs.kotlin.test)

}