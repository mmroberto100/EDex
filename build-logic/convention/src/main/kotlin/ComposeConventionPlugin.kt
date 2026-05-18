import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.findByType

class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            val composeBom = libs.findLibrary("androidx-compose-bom").get()
            val tooling = libs.findLibrary("androidx-compose-ui-tooling").get()
            val toolingPreview = libs.findLibrary("androidx-compose-ui-tooling-preview").get()
            val testManifest = libs.findLibrary("androidx-compose-ui-test-manifest").get()
            val testJunit4 = libs.findLibrary("androidx-compose-ui-test-junit4").get()

            extensions.findByType<ApplicationExtension>()?.buildFeatures?.compose = true
            extensions.findByType<LibraryExtension>()?.buildFeatures?.compose = true

            dependencies {
                add("implementation", platform(composeBom))
                add("androidTestImplementation", platform(composeBom))
                add("implementation", toolingPreview)
                add("debugImplementation", tooling)
                add("debugImplementation", testManifest)
                add("androidTestImplementation", testJunit4)
            }
        }
    }
}
