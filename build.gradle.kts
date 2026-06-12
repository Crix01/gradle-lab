plugins {
    id("java")
    application
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

group = "org.example"
version = "1.0-SNAPSHOT"

application {
    mainClass = "org.example.Main"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":string-utils"))
    implementation("org.apache.commons:commons-lang3:3.14.0")
    implementation("ch.qos.logback:logback-classic:1.5.6")
    implementation("org.slf4j:slf4j-api:2.0.13")
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    useJUnitPlatform()
    systemProperty("file.encoding", "UTF-8")
}

tasks.shadowJar {
    manifest {
        attributes(Pair("Main-Class", "org.example.Main"))
    }
}

abstract class PrintInfoTask : DefaultTask() {
    @TaskAction
    fun print() {
        println("=============================")
        println("This is my first custom task!")
        println("Project: ${project.name}")
        println("Gradle version: ${project.gradle.gradleVersion}")
        println("=============================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Prints project information"
}

tasks.register("generateBuildInfo") {
    group = "Custom"
    description = "Generates build-passport.properties file"
    
    doLast {
        val resourcesDir = file("src/main/resources")
        resourcesDir.mkdirs()
        
        val file = resourcesDir.resolve("build-passport.properties")
        
        val userName = System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"
        val osName = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        val timestamp = System.currentTimeMillis().toString()
        val greeting = "Hello from Gradle build!"

        val buildNumberFile = file("build-number.txt")
        var buildNumber = 1
        if (buildNumberFile.exists()) {
            buildNumber = buildNumberFile.readText().trim().toIntOrNull() ?: 1
        }
        buildNumberFile.writeText((buildNumber + 1).toString())

        val gitCommitHash = "unknown"
        
        file.writeText(
            """build.user=$userName
build.os=$osName
build.java.version=$javaVersion
build.timestamp=$timestamp
build.greeting=$greeting
build.number=$buildNumber
build.git.commit=$gitCommitHash
"""
        )
        
        println("Generated: ${file.absolutePath}")
        println("Build number: $buildNumber")
    }
}

tasks.named("processResources") {
    dependsOn(tasks.named("generateBuildInfo"))
}