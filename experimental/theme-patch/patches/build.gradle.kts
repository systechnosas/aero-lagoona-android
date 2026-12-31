group = "com.systechno.aeroify"

patches {
    about {
        name = "Aeroify Theme Patch"
        description = "Experimental static Aero Lagoona colors; no playback changes."
        source = "https://github.com/systechnosas/aero-lagoona-android"
        author = "SYSTECHNO"
        contact = "na"
        website = "https://github.com/systechnosas/aero-lagoona-android"
        license = "GPLv3"
    }
}
dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
tasks.test { useJUnitPlatform() }
tasks.named<JavaCompile>("compileTestJava") {
    sourceCompatibility = "21"
    targetCompatibility = "21"
}
tasks.named<org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile>("compileTestKotlin") {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
}
