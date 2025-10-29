import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile
import org.jetbrains.kotlin.gradle.tasks.KotlinNativeCompile

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    id("org.jetbrains.dokka") version "2.0.0-test"
}

kotlin {
    jvm()
    // Add a minimal Kotlin/Native target
    macosArm64()

    // Enable default hierarchical source sets (creates nativeMain/nativeTest, etc.)
    applyDefaultHierarchyTemplate()

    compilerOptions {
    }
    
    sourceSets {
        commonMain.dependencies {
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        jvmMain.dependencies {
        }
        // Configure the shared native source set if you need dependencies
        nativeMain.dependencies {
        }
    }
}

tasks.withType<KotlinJvmCompile>().configureEach {
    compilerOptions.freeCompilerArgs.add("-Xnested-type-aliases")
}
tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.freeCompilerArgs.add("-Xnested-type-aliases")
}
