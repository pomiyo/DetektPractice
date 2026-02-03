plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    id("io.gitlab.arturbosch.detekt")
}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

dependencies {
    // Source: https://mvnrepository.com/artifact/io.gitlab.arturbosch.detekt/detekt-api
    compileOnly("io.gitlab.arturbosch.detekt:detekt-api:1.23.8")
}