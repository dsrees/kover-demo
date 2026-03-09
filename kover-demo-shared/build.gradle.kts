
import com.android.build.api.dsl.androidLibrary
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.sqldelight)
}

kotlin {
    androidLibrary {
        namespace = "com.github.dsrees.koverdemo.shared"
        compileSdk =
            libs.versions.android.compileSdk
                .get()
                .toInt()
        minSdk =
            libs.versions.android.minSdk
                .get()
                .toInt()

        // Opt-in for host (unit) tests
        withHostTest { }

        compilerOptions {
            jvmTarget = JvmTarget.JVM_21
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "KoverDemoShared"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.cash.sqldelight.android.driver)
        }

        getByName("androidHostTest").dependencies {
            implementation(libs.cash.sqldelight.jvm.driver)
        }

        commonMain.dependencies {
            implementation(projects.koverDemoLib)
            implementation(libs.cash.sqldelight.coroutines)
            implementation(libs.koin.core)
            implementation(libs.kotlin.coroutines)
        }

        commonTest.dependencies {
            implementation(libs.koin.test)

            implementation(libs.kotlin.coroutines.test)
            implementation(libs.kotlin.test)
        }

        iosMain.dependencies {
            implementation(libs.cash.sqldelight.native.driver)
        }
    }
}

sqldelight {
    databases {
        create("KoverDemoDatabase") {
            packageName.set("com.github.dsrees.koverdemo")
            generateAsync.set(true)
        }
    }
}
