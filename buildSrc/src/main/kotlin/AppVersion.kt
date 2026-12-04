import org.gradle.api.Project

/** The version name every platform ships under: `sparkmusic.versionName` in gradle.properties. */
fun Project.appVersionName(): String = providers.gradleProperty("sparkmusic.versionName").get()

/** The version code every platform ships under: `sparkmusic.versionCode` in gradle.properties. */
fun Project.appVersionCode(): Int = providers.gradleProperty("sparkmusic.versionCode").get().toInt()
