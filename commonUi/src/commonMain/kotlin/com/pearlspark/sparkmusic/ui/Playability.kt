package com.pearlspark.sparkmusic.ui

import com.pearlspark.sparkmusic.player.PlayerError
import projectcommon.error.Playability
import projectcommon.error.playabilityOf

internal fun PlayerError.playability(): Playability? = playabilityOf(code)
