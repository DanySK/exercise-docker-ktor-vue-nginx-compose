plugins {
  kotlin("jvm") version "1.9.24"
  kotlin("plugin.serialization") version "1.9.24"
  application
  id("com.github.johnrengelman.shadow") version "8.1.1"
}

repositories {
  mavenCentral()
}

dependencies {
  implementation("io.ktor:ktor-server-core-jvm:2.3.12")
  implementation("io.ktor:ktor-server-netty-jvm:2.3.12")
  implementation("io.ktor:ktor-server-content-negotiation-jvm:2.3.12")
  implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:2.3.12")
  implementation("ch.qos.logback:logback-classic:1.5.6")
  testImplementation(kotlin("test"))
}

application {
  mainClass.set("AppKt")
}

tasks.withType<Jar> {
  duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}
