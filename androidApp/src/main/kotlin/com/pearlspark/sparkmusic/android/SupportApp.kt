package com.pearlspark.sparkmusic.android

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import kmpcommon.log.Logger

/**
 * The donate entry point. Spark Music has no companion app: support lives on the project's own
 * Telegram channel.
 */
internal object SupportApp {

    /**
     * Open support. Started from [activity], in the app's own task.
     */
    fun openDonation(activity: Activity, fallbackUrl: String?, logger: Logger?) {
        // Spark Music: the original app's support package and store page are gone; support lives
        // on the project's own Telegram channel.
        try {
            activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/pearlspark")))
        } catch (error: ActivityNotFoundException) {
            logger?.fork("donation")?.log(Logger.Level.WARN, "nothing opens the support link", error)
        }
    }
}
