plugins {
    kotlin("jvm") version "1.9.22" apply false
    kotlin("kapt") version "1.9.22" apply false
    id("com.google.protobuf") version "0.9.4" apply false
}

allprojects {
    repositories {
        mavenCentral()
    }
}
