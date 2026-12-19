// versions/common/build.gradle.kts
plugins {
    `java-platform`
    `maven-publish`
    id("com.sphereon.gradle.toml-catalog")
//    alias(libs.plugins.vanniktech.mavenPublish)
}

javaPlatform { allowDependencies() }

dependencies {
    constraints {
        api(platform(project(":versions:common-bom")))

        // Atomicfu (runtime library; Kotlin 2.3+ compiler handles transformations natively)
        api("org.jetbrains.kotlinx:atomicfu:0.32.1")

        // KotlinCrypto
        api("org.kotlincrypto.core:digest:0.8.0")
        api("org.kotlincrypto.hash:sha1:0.8.0")
        api("org.kotlincrypto.hash:sha2:0.8.0")
        api("org.kotlincrypto.hash:sha3:0.8.0")

        // WhyOleg Cryptography
        api("dev.whyoleg.cryptography:cryptography-core:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-serialization-pem:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-serialization-asn1:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-serialization-asn1-modules:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-random:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-optimal:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-cryptokit:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-webcrypto:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-jdk:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-openssl3-api:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-openssl3-shared:0.6.0")
        api("dev.whyoleg.cryptography:cryptography-provider-openssl3-prebuilt:0.6.0")

        // libsodium-bindings — Argon2id password hashing (KMP). whyoleg cryptography-core
        // 0.6.0 doesn't ship Argon2; libsodium-bindings wraps libsodium's
        // crypto_pwhash_argon2id_* on JVM/JS/Native. Used by Argon2idPasswordHasher in
        // lib-identity-auth-impl.
        api("com.ionspin.kotlin:multiplatform-crypto-libsodium-bindings:0.9.5")

        // A-SIT Plus awesn1 (ASN.1 & structural PKI models). 0.4.0 split kotlinx
        // serialization (DER / encodeToPem) into kxs; core+crypto stay structural.
        api("at.asitplus.awesn1:core:0.4.0")
        api("at.asitplus.awesn1:crypto:0.4.0")
        api("at.asitplus.awesn1:kxs:0.4.0")

        // A-SIT Plus signum/supreme (kept for kms-provider-mobile only; supreme pulls indispensable transitively)
        api("at.asitplus.signum:supreme:0.15.0")

        // Android
        api("androidx.startup:startup-runtime:1.2.0")
        api("androidx.datastore:datastore-preferences-core:1.1.7")

        // Other libraries
        api("co.touchlab:kermit:2.0.5")
        api("io.matthewnelson.encoding:base64:2.4.0")
        api("com.mayakapps.kache:kache:2.1.1")
        api("com.mayakapps.kache:file-kache:2.1.1")

        // Unicode normalization (NFC/NFD/NFKC/NFKD) — multiplatform String.normalize(Form)
        api("com.doist.x:normalize:1.3.3")
        api("com.russhwolf:multiplatform-settings:1.3.0")
        api("com.russhwolf:multiplatform-settings-datastore:1.3.0")
        api("com.russhwolf:multiplatform-settings-coroutines:1.3.0")

        api("io.konform:konform:0.11.1")

        // Compose Multiplatform 1.11.1 family. Keep direct library coordinates in the shared
        // catalog because the Gradle plugin's `compose.*` dependency accessors are deprecated.
        api("org.jetbrains.compose.runtime:runtime:1.11.1")
        api("org.jetbrains.compose.foundation:foundation:1.11.1")
        api("org.jetbrains.compose.ui:ui:1.11.1")
        api("org.jetbrains.compose.ui:ui-test:1.11.1")
        api("org.jetbrains.compose.ui:ui-tooling-preview:1.11.1")
        api("org.jetbrains.compose.material3:material3:1.11.0-alpha07")
        api("org.jetbrains.compose.material:material-icons-extended:1.7.3")
        api("org.jetbrains.compose.desktop:desktop-jvm-windows-x64:1.11.1")
        api("org.jetbrains.compose.desktop:desktop-jvm-linux-x64:1.11.1")
        api("org.jetbrains.compose.desktop:desktop-jvm-linux-arm64:1.11.1")
        api("org.jetbrains.compose.desktop:desktop-jvm-macos-x64:1.11.1")
        api("org.jetbrains.compose.desktop:desktop-jvm-macos-arm64:1.11.1")

        // DI
//        api("me.tatarka.inject:kotlin-inject-compiler-ksp:0.9.0")
//        api("me.tatarka.inject:kotlin-inject-runtime:0.9.0")
//        api("me.tatarka.inject:kotlin-inject-runtime-kmp:0.9.0")
//        api("software.amazon.lastmile.kotlin.inject.anvil:runtime:0.1.7")
//        api("software.amazon.lastmile.kotlin.inject.anvil:runtime-optional:0.1.7")
//        api("software.amazon.lastmile.kotlin.inject.anvil:compiler:0.1.7")
        api("software.amazon.app.platform:metro-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:metro-impl:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:kotlin-inject-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:kotlin-inject-impl:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:kotlin-inject-contribute-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:scope-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:di-common-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:presenter-molecule-impl:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:presenter-molecule-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:presenter-backstack-nav3-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:renderer-compose-multiplatform-public:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:kotlin-inject-contribute-impl-code-generators:0.0.17SPH-SNAPSHOT")
        api("com.willowtreeapps.assertk:assertk:0.28.1")


        api("com.michael-bull.kotlin-result:kotlin-result:2.1.0")


        // KTOR
        api("io.ktor:ktor-http:3.5.0")
        api("io.ktor:ktor-client-core:3.5.0")
        api("io.ktor:ktor-client-core-jvm:3.5.0")
        api("io.ktor:ktor-client-core-js:3.5.0")
        api("io.ktor:ktor-client-core-wasm-js:3.5.0")
        api("io.ktor:ktor-client-cio:3.5.0")
        api("io.ktor:ktor-client-cio-jvm:3.5.0")
        api("io.ktor:ktor-client-cio-js:3.5.0")
        api("io.ktor:ktor-client-cio-wasm-js:3.5.0")
        api("io.ktor:ktor-client-okhttp:3.5.0")
        api("io.ktor:ktor-client-okhttp-jvm:3.5.0")
        api("io.ktor:ktor-client-darwin:3.5.0")
        api("io.ktor:ktor-client-js:3.5.0")
        api("io.ktor:ktor-client-js-wasm-js:3.5.0")
        api("io.ktor:ktor-client-java:3.5.0")
        api("io.ktor:ktor-client-logging:3.5.0")
        api("io.ktor:ktor-client-mock:3.5.0")
        api("io.ktor:ktor-client-mock-js:3.5.0")
        api("io.ktor:ktor-client-auth:3.5.0")
        api("io.ktor:ktor-client-content-negotiation:3.5.0")
        api("io.ktor:ktor-client-serialization:3.5.0")
        api("io.ktor:ktor-io:3.5.0")
        api("io.ktor:ktor-server-core:3.5.0")
        api("io.ktor:ktor-server-cio:3.5.0")
        api("io.ktor:ktor-server-netty:3.5.0")
        api("io.ktor:ktor-server-jetty:3.5.0")
        api("io.ktor:ktor-server-content-negotiation:3.5.0")
        api("io.ktor:ktor-serialization-kotlinx-json:3.5.0")
        api("io.ktor:ktor-server-test-host:3.5.0")
        api("io.ktor:ktor-serialization-kotlinx-cbor:3.5.0")
        api("io.ktor:ktor-serialization-kotlinx-protobuf:3.5.0")
        api("io.ktor:ktor-server-auth:3.5.0")
        api("io.ktor:ktor-server-auth-jwt:3.5.0")
        api("io.ktor:ktor-server-status-pages:3.5.0")
        api("io.ktor:ktor-server-cors:3.5.0")
        api("io.ktor:ktor-server-call-logging:3.5.0")

        // JSON Schema (KMP-native, Draft 2020-12, MIT). Used by
        // lib-jsonld-loader's ValidateJsonLdSchemaServiceCommand.
        api("io.github.optimumcode:json-schema-validator:0.5.4")

        // Temporal Java SDK — durable workflow runtime for VDX Phase 8.
        // - temporal-sdk: WorkflowClient, Worker, activity/workflow APIs
        // - temporal-testing: TestWorkflowEnvironment for in-process unit tests
        // - temporal-kotlin: Kotlin coroutine helpers (workflows still authored against the Java API)
        api("io.temporal:temporal-sdk:1.35.0")
        api("io.temporal:temporal-testing:1.35.0")
        api("io.temporal:temporal-kotlin:1.35.0")
        // Required for Temporal's Jackson-based DataConverter to deserialise
        // Kotlin data classes (workflow + activity payloads). Without it the
        // worker silently fails every task with InvalidDefinitionException
        // and the test/server retries forever — the caller-side `workflow.run(...)`
        // hangs because the workflow never reaches a terminal state.
        // See vdx-lib-temporal-impl's TemporalDataConverter.
        api("com.fasterxml.jackson.module:jackson-module-kotlin:2.23.0")

        // Azure
        api("com.azure:azure-sdk-bom:1.3.0")
        api("com.azure:azure-identity:1.18.1")
        api("com.azure:azure-security-keyvault-administration:4.7.3")
        api("com.azure:azure-security-keyvault-certificates:4.8.3")
        api("com.azure:azure-security-keyvault-keys:4.10.7")

        // AWS SDK for Kotlin (FIPS 204 ML-DSA + FIPS 203 ML-KEM KMS support)
        api("aws.sdk.kotlin:bom:1.9.52")
        api("aws.sdk.kotlin:kms:1.9.52")


        // Apps, todo move to separate bom
        api("androidx.core:core-ktx:1.16.0")
        api("androidx.test.ext:junit:1.2.1")
        api("androidx.test.espresso:espresso-core:3.6.1")
        api("androidx.appcompat:appcompat:1.7.1")
        api("androidx.constraintlayout:constraintlayout:2.2.1")
        api("androidx.activity:activity-compose:1.10.1")
        api("androidx.navigation3:navigation3-runtime:1.1.4")
        api("org.jetbrains.androidx.navigation3:navigation3-ui:1.1.1")
        api("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel:2.9.1")
        api("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.9.1")

        // Database
        api("app.cash.sqldelight:runtime:2.3.2")
        api("app.cash.sqldelight:coroutines-extensions:2.3.2")
        api("app.cash.sqldelight:jdbc-driver:2.3.2")
        api("app.cash.sqldelight:sqlite-driver:2.3.2")
        api("app.cash.sqldelight:native-driver:2.3.2")
        api("com.zaxxer:HikariCP:7.0.2")
        api("org.postgresql:postgresql:42.7.14")
        api("com.mysql:mysql-connector-j:9.6.0")
        api("org.xerial:sqlite-jdbc:3.51.3.0")

        // sqlx4k - Native PostgreSQL and MySQL drivers for Kotlin Native
        api("io.github.smyrgeorge:sqlx4k-postgres:0.71.0")
        api("io.github.smyrgeorge:sqlx4k-mysql:0.71.0")
        api("io.github.smyrgeorge:sqlx4k-sqldelight:0.71.0")


        // Keycloak SPI
        api("org.keycloak:keycloak-core:26.7.5")
        api("org.keycloak:keycloak-server-spi:26.7.5")
        api("org.keycloak:keycloak-server-spi-private:26.7.5")
        api("org.keycloak:keycloak-services:26.7.5")
        api("org.keycloak:keycloak-admin-client:26.0.8")

        // JBoss Logging (provided by Keycloak at runtime)
        api("org.jboss.logging:jboss-logging:3.6.1.Final")

        // Testing
        api("io.mockk:mockk:1.14.9")
        api("app.cash.turbine:turbine:1.2.0")
        api("org.junit.jupiter:junit-jupiter-engine:5.13.4")
        api("org.slf4j:slf4j-simple:2.0.16")

        // sqlx4k - Native PostgreSQL and MySQL drivers for Kotlin Native
        api("io.github.smyrgeorge:sqlx4k-postgres:0.71.0")
        api("io.github.smyrgeorge:sqlx4k-mysql:0.71.0")
        api("io.github.smyrgeorge:sqlx4k-sqldelight:0.71.0")

        // TestContainers — 1.21.4 release notes: "makes version 1.21.x works with recent
        // Docker Engine changes." The 2.0.x line publishes only the core jar (no postgresql
        // / junit-jupiter companions yet); 1.21.4 is the latest that ships the full module
        // set including the Postgres + JUnit Jupiter integrations we depend on.
        api("org.testcontainers:testcontainers:1.21.4")
        api("org.testcontainers:postgresql:1.21.4")
        api("org.testcontainers:mysql:1.21.4")
        api("org.testcontainers:junit-jupiter:1.21.4")

        // Docker-java (for Testcontainers) — 3.7.1 is what Testcontainers 2.0.x pins; safe
        // to use with the 1.21.x module set since they share the same client surface.
        api("com.github.docker-java:docker-java-core:3.7.1")
        api("com.github.docker-java:docker-java-transport-httpclient5:3.7.1")
        api("com.github.docker-java:docker-java-api:3.7.1")

        // Spring
        api("org.springframework.boot:spring-boot-starter-web:3.5.16")
        api("org.springframework.boot:spring-boot-starter-test:3.5.16")
        api("org.springframework.boot:spring-boot-starter:3.5.16")
        api("org.springframework.boot:spring-boot-autoconfigure:3.5.16")
        api("org.springframework.boot:spring-boot-starter-jdbc:3.5.16")
        api("org.springframework.boot:spring-boot-starter-security:3.5.16")
        api("org.springframework.boot:spring-boot-starter-oauth2-resource-server:3.5.16")
        // Spring Security as managed by spring-boot-dependencies 3.5.16
        api("org.springframework.security:spring-security-core:6.5.11")
        api("org.springframework.security:spring-security-oauth2-jose:6.5.11")
        api("org.springframework.security:spring-security-oauth2-resource-server:6.5.11")
        api("org.springframework.security:spring-security-test:6.5.11")

        //Jakarta
        api("jakarta.validation:jakarta.validation-api:3.1.1")

        // Reactive
        api("org.reactivestreams:reactive-streams:1.0.4")
        api("io.projectreactor:reactor-core:3.7.17")

        // gRPC
        api("io.grpc:grpc-netty-shaded:1.76.0")
        api("io.grpc:grpc-protobuf:1.76.0")
        api("io.grpc:grpc-stub:1.76.0")
        api("io.grpc:grpc-kotlin-stub:1.4.1")
        api("io.grpc:grpc-services:1.76.0")
        api("io.grpc:grpc-api:1.76.0")
        api("com.google.protobuf:protobuf-kotlin:4.29.3")

        // XML / Trust / SOAP
        api("io.github.pdvrieze.xmlutil:core:1.0.2")
        api("io.github.pdvrieze.xmlutil:serialization:1.0.2")
        api("org.apache.wss4j:wss4j-ws-security-dom:4.0.3")

        // Crypto (Bouncy Castle)
        api("org.bouncycastle:bcprov-jdk18on:1.85.2")
        api("org.bouncycastle:bcpkix-jdk18on:1.85")
        api("org.bouncycastle:bcutil-jdk18on:1.85")

        // SKIE (Swift/Kotlin interop annotations)
        api("co.touchlab.skie:configuration-annotations:0.10.12")

        // Kottage (KMP Key-Value Store)
        api("io.github.irgaly.kottage:kottage:1.11.0")

        // Utility
        api("io.github.g0dkar:qrcode-kotlin:4.5.0")

        // Unicode normalization (for IDN / lib-core-idn-public)
        api("com.doist.x:normalize:1.3.3")

        // Code generation
        api("com.squareup:kotlinpoet:2.3.0")
        api("com.squareup:kotlinpoet-ksp:2.3.0")

        // Okio (file system + KMP I/O); fakefilesystem only used in tests
        api("com.squareup.okio:okio:3.18.1")
        api("com.squareup.okio:okio-nodefilesystem:3.18.1")
        api("com.squareup.okio:okio-fakefilesystem:3.18.1")

        // Logging
        api("ch.qos.logback:logback-classic:1.5.38")

        // Email
        api("org.simplejavamail:simple-java-mail:8.12.6")

        // Template
        api("com.github.spullara.mustache.java:compiler:0.9.14")

        // AndroidX Test
        api("androidx.test:core:1.6.1")
        api("androidx.test:rules:1.7.0")
        api("androidx.test.ext:junit-ktx:1.3.0")

        // Compile Testing
        api("com.github.tschuchortdev:kotlin-compile-testing-ksp:1.6.0")

        // Migrated from repository-local catalogs and build scripts (software inventory, 2026-11-11).
        // Every external library is pinned here so the gbs BOMs are the complete third-party catalog.
        api("ai.koog:agents-core-jvm:1.1.1")
        api("androidx.biometric:biometric:1.1.0")
        api("androidx.camera:camera-camera2:1.4.2")
        api("androidx.camera:camera-core:1.4.2")
        api("androidx.camera:camera-lifecycle:1.4.2")
        api("androidx.camera:camera-view:1.4.2")
        api("androidx.credentials.registry:registry-digitalcredentials-mdoc:1.0.0-alpha05")
        api("androidx.credentials.registry:registry-digitalcredentials-openid:1.0.0-alpha05")
        api("androidx.credentials.registry:registry-digitalcredentials-sdjwtvc:1.0.0-alpha05")
        api("androidx.credentials.registry:registry-provider:1.0.0-alpha05")
        api("androidx.credentials.registry:registry-provider-play-services:1.0.0-alpha05")
        api("androidx.credentials:credentials:1.6.0")
        api("androidx.credentials:credentials-play-services-auth:1.6.0")
        api("androidx.test:runner:1.6.2")
        api("androidx.work:work-runtime-ktx:2.10.1")
        api("app.cash.sqldelight:mysql-dialect:2.3.2")
        api("app.cash.sqldelight:postgresql-dialect:2.3.2")
        api("app.cash.sqldelight:sqlite-3-38-dialect:2.3.2")
        api("app.cash.sqldelight:web-worker-driver:2.3.2")
        api("at.asitplus.signum:indispensable:3.16.3")
        api("com.atlassian.oai:swagger-request-validator-core:2.46.1")
        api("com.github.weisj:jsvg:1.7.2")
        api("com.google.mlkit:barcode-scanning:17.3.0")
        api("com.googlecode.owasp-java-html-sanitizer:owasp-java-html-sanitizer:20260102.1")
        api("com.microsoft.playwright:playwright:1.63.0")
        api("com.nimbusds:nimbus-jose-jwt:10.0.2")
        api("com.yubico:webauthn-server-core:2.9.0")
        api("dev.zacsweers.metro:runtime:1.6.0")
        api("io.github.oshai:kotlin-logging-jvm:7.0.14")
        api("io.ktor:ktor-server-default-headers:3.5.0")
        api("io.ktor:ktor-server-websockets:3.5.0")
        api("io.modelcontextprotocol:kotlin-sdk:0.15.0")
        api("it.krzeminski:snakeyaml-engine-kmp:4.0.1")
        api("net.lingala.zip4j:zip4j:2.11.5")
        api("org.apache.commons:commons-compress:1.28.0")
        api("org.apache.poi:poi-ooxml:5.5.0")
        api("org.eclipse.rdf4j:rdf4j-rio-ntriples:5.3.2")
        api("org.eclipse.rdf4j:rdf4j-rio-rdfxml:5.3.2")
        api("org.eclipse.rdf4j:rdf4j-rio-turtle:5.3.2")
        api("org.graalvm.sdk:graal-sdk:20.0.0")
        api("org.jetbrains.kotlinx:kotlinx-serialization-protobuf:1.10.0")
        api("org.jetbrains:markdown:0.7.17")
        api("org.junit.jupiter:junit-jupiter:5.13.4")
        api("org.junit.platform:junit-platform-launcher:1.13.4")
        api("org.springframework.boot:spring-boot-dependencies:3.5.16")
        api("org.springframework.boot:spring-boot-configuration-processor:3.5.16")
        api("org.yaml:snakeyaml:2.4")
        api("software.amazon.app.platform:di-common-public-js:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:kotlin-inject-impl-js:0.0.17SPH-SNAPSHOT")
        api("software.amazon.app.platform:presenter-molecule-testing:0.0.17SPH-SNAPSHOT")
    }
}

// Ensure the generateTomlCatalog task runs before the publish task
tasks.withType<PublishToMavenRepository>().configureEach {
    dependsOn(tasks.named("generateTomlCatalog"))
}

tasks.withType<PublishToMavenLocal>().configureEach {
    dependsOn(tasks.named("generateTomlCatalog"))
}

