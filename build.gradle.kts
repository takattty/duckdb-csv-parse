plugins {
    id("java")
    id("application")
    id("com.diffplug.spotless") version "8.0.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

java {
    toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.duckdb:duckdb_jdbc:1.3.0.0")

    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

spotless {
    // オプション: Java以外のファイル（Gradle、設定ファイルなど）のフォーマット
    // 必要な場合のみ使用
    format("misc") {
        target(
            "*.gradle",
            "*.gradle.kts",
            ".gitattributes",
            ".gitignore",
            "**/*.yml",
            "**/*.yaml",
            "**/*.md"
        )

        // 行末の空白を削除
        trimTrailingWhitespace()

        // ファイル末尾に改行を追加
        endWithNewline()
    }
    java {
        // google-java-formatの設定
        googleJavaFormat("1.30.0")

        // 型アノテーションのフォーマット修正
        formatAnnotations()

        // デフォルトのGoogle java Formatの内部エンジンを利用
        removeUnusedImports()

        // インポートの順番を整理
        importOrder()
    }
}
