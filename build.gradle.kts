// Top-level build file where you can add configuration options common to all sub-projects/modules.
// Plugins declared with `apply false` so the build-logic convention plugins can apply them on demand.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
}