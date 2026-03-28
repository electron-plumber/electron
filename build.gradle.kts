
group = "org.springframework"
version = "1.0.0"
description = "xxx"
java.sourceCompatibility = JavaVersion.VERSION_21

plugins {
    java
}

repositories {
    mavenCentral()
}

val xxxVersion:String by extra { "x.x.x" }


dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


tasks.withType<Test> {
    useJUnitPlatform()
}

