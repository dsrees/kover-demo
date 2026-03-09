import kotlinx.kover.gradle.plugin.KoverGradlePlugin

plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.kotlinAndroid) apply false
    alias(libs.plugins.kotlinComposeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kover) apply false
    alias(libs.plugins.sqldelight) apply false
}

subprojects {
//    tasks.withType<Test>().configureEach {
//        (this as? AndroidUnitTest)?.variantName = "android"
//    }

    // uncommenting this line will fail sync
    apply<KoverGradlePlugin>()
}
