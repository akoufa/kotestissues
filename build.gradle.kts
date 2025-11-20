plugins {
    kotlin("jvm") version "2.2.20"
    id("io.kotest") version "6.0.4"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.kotest:kotest-framework-engine:6.0.4")
    testImplementation("io.kotest:kotest-runner-junit5:6.0.4")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("kotest.framework.config.fqn", "com.example.kotestissues.ProjectConfig")
}
kotlin {
    jvmToolchain(21)
}