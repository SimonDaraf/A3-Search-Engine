plugins {
    id("java")
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(fileTree("dir" to "lib", "include" to listOf("*.jar")))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.json:json:20171018")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.apache.httpcomponents:httpclient:4.5.14")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}