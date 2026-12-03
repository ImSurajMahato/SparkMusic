package io.ymusic.android

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import kmpcommon.log.Logger

/**
 * The "Support Development" app, sold on Google Play: having it installed is premium, and it hosts
 * the donation screen. Nothing is verified — installed is enough.
 */
internal object SupportApp {
    const val PACKAGE = "com.kdev.ymusic.support"

    /** Its DonationActivity's action (YMusicLegacy's ACTION_SHOW_DONATION_DIALOG). */
    private const val ACTION_DONATE = "io.ymusic.android.plugin.ACTION_4"

    fun installed(context: Context): Boolean = try {
        context.packageManager.getPackageInfo(PACKAGE, 0)
        true
    } catch (_: PackageManager.NameNotFoundException) {
        false
    }

    /**
     * Its donation screen; or, when it is missing or too old to have one, [fallbackUrl] if the remote
     * config sets one, else its Play Store page.
     * Started from [activity], in YMusic's own task: the dialog is translucent and sits over the app.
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
