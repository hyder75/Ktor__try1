plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.example.ktor_try1"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.ktor_try1"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    val ktorVersion = "2.3.12" // استخدم هذا الإصدار أو أحدث إصدار مستقر
    val koinVersion = "3.5.3"
    implementation("io.insert-koin:koin-androidx-compose:$koinVersion")
// 1. النواة الأساسية لـ Ktor Client (الهيكل العام الذي يربط كل شيء)
    implementation("io.ktor:ktor-client-core:$ktorVersion")

// 2. المحرك (Engine): المسؤول عن فتح قنوات الاتصال (Sockets). اخترنا OkHttp لأنه قوي ومستقر في الأندرويد.
    implementation("io.ktor:ktor-client-okhttp:$ktorVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.1")
// 3. التفاوض على المحتوى (Content Negotiation): الأداة التي تقرر كيف سيتم التعامل مع البيانات القادمة والمرسلة.
    implementation("io.ktor:ktor-client-content-negotiation:$ktorVersion")

// 4. مكتبة السريلة (Serialization): الأداة الفعلية التي تترجم الـ JSON إلى Objects بناءً على طلب Content Negotiation.
    implementation("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")

// 5. مسجل الأحداث (Logging): لطباعة الطلبات (URL, Headers, Body) في الـ Logcat أثناء التطوير (مهم جداً للـ Debugging).
    implementation("io.ktor:ktor-client-logging:$ktorVersion")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}