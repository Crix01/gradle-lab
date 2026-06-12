plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Здесь можно добавить зависимости, если нужны
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}