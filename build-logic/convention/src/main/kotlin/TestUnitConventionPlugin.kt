import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType

class TestUnitConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            tasks.withType<Test>().configureEach {
                useJUnitPlatform()
            }

            val junitBom = libs.findLibrary("junit-bom").get()
            val jupiterApi = libs.findLibrary("junit-jupiter-api").get()
            val jupiterParams = libs.findLibrary("junit-jupiter-params").get()
            val jupiterEngine = libs.findLibrary("junit-jupiter-engine").get()
            val platformLauncher = libs.findLibrary("junit-platform-launcher").get()
            val turbine = libs.findLibrary("turbine").get()
            val assertk = libs.findLibrary("assertk").get()
            val coroutinesTest = libs.findLibrary("kotlinx-coroutines-test").get()

            dependencies {
                add("testImplementation", platform(junitBom))
                add("testImplementation", jupiterApi)
                add("testImplementation", jupiterParams)
                add("testImplementation", turbine)
                add("testImplementation", assertk)
                add("testImplementation", coroutinesTest)
                add("testRuntimeOnly", jupiterEngine)
                add("testRuntimeOnly", platformLauncher)
            }
        }
    }
}
