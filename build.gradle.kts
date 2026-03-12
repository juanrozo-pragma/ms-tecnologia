plugins {
    id("org.springframework.boot") version "3.3.4"
    id("io.spring.dependency-management") version "1.1.6"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24"
}

group = "com.reto.reactivo"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-webflux")

    implementation("org.springframework.boot:spring-boot-starter-data-r2dbc")
    runtimeOnly("io.asyncer:r2dbc-mysql:1.0.0")

    implementation("org.springframework.boot:spring-boot-starter-validation")

    implementation("org.springdoc:springdoc-openapi-starter-webflux-ui:2.6.0")

    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
    testCompileOnly("org.projectlombok:lombok:1.18.34")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.34")

    // ────────────────────────────────────────────────
    // Testing ─────────────────────────────────────────
    // ────────────────────────────────────────────────

    testImplementation("org.springframework.boot:spring-boot-starter-test")

    testImplementation("io.projectreactor:reactor-test")

    // Mockito inline (necesario para mockear clases finales en Java 17+)
    testImplementation("org.mockito:mockito-inline:5.2.0")

    // WebTestClient para probar RouterFunctions y handlers
    testImplementation("org.springframework.boot:spring-boot-starter-test") {

        // Testcontainers → MySQL + R2DBC support
        testImplementation("org.testcontainers:mysql:1.20.2")
        testImplementation("org.testcontainers:r2dbc:1.20.2")
        testImplementation("org.testcontainers:junit-jupiter:1.20.2")

        // JUnit Platform (normalmente viene con starter-test, pero por si acaso)
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    }

    tasks.withType<Test> {
        useJUnitPlatform()
        testLogging {
            events("passed", "skipped", "failed")
        }
    }

// Opcional: para que Gradle no falle si hay warnings en tests
    tasks.named<Test>("test") {
        systemProperty("spring.output.ansi.enabled", "always")
    }
}