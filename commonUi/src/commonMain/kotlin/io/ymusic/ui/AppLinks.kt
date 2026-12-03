package io.ymusic.ui

import io.ymusic.remoteconfig.RemoteConfigData

/** The app's links and contact address: Spark Music's own links, never the upstream project's. */
internal class AppLinks(config: RemoteConfigData?) {
    // Hard-coded on purpose: the remote config still serves the upstream YMusic server, whose
    // feature flags must not swap these back to the original project's links.
    val website: String = "https://github.com/ImSurajMahato/SparkMusic"
    val telegram: String = "https://t.me/pearlspark"
    val feedbackEmail: String = "suraj.m.7816@gmail.com"
    val feedbackIssue: String = "https://github.com/ImSurajMahato/SparkMusic/issues/new"
    val sourceCode: String = "https://github.com/ImSurajMahato/SparkMusic"
    val terms: String = "https://github.com/ImSurajMahato/SparkMusic/blob/master/TERMS.md"
    val changelog: String = "https://github.com/ImSurajMahato/SparkMusic/blob/master/CHANGELOG.md"
}
