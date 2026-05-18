plugins {
    id("edex.android.library")
    id("edex.compose")
}

android {
    namespace = "com.mmunoz.edex.core.designsystem"
}

dependencies {
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.text.google.fonts)
}
