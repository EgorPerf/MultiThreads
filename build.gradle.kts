plugins {
    id("java")
    id("application") // 👈 Исправили здесь! Теперь Kotlin доволен.
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

// Теперь Gradle знает, что это за блок, и метод mainClass будет найден
application {
    mainClass.set("org.example.Main")
}

// Проброс вывода прямо в твой терминал Linux
tasks.named<JavaExec>("run") {
    standardOutput = System.`out`
    errorOutput = System.err
}