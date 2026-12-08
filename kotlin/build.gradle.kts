import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
    kotlin("jvm") version "2.5.0"
    id("org.jlleitschuh.gradle.ktlint") version "15.0.1"
}

ktlint {
    version = "2.0.0"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.guava:guava:33.8.0-jre")
    implementation("org.jgrapht:jgrapht-core:1.5.3")
    implementation(files("/usr/lib64/z3/com.microsoft.z3.jar"))
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.assertj:assertj-core:3.27.7")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()

    environment("LD_LIBRARY_PATH", "/usr/lib64/z3")

    testLogging {
        events(
            TestLogEvent.FAILED,
            TestLogEvent.PASSED,
            TestLogEvent.SKIPPED,
            TestLogEvent.STANDARD_OUT,
        )
    }
}
