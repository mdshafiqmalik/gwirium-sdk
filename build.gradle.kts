plugins {
    kotlin("jvm") version "2.2.0"
    `maven-publish`
}

group = "com.gwirium.sdk"
version = "1.0.0"

repositories {
    mavenCentral()
    google()
}

dependencies {
    implementation(kotlin("stdlib"))
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = "com.gwirium.sdk"
            artifactId = "sdk"
            version = "1.0.0"
        }
    }
}