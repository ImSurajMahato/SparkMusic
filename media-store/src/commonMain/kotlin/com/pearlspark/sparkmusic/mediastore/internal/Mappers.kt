package com.pearlspark.sparkmusic.mediastore.internal

import com.pearlspark.sparkmusic.mediastore.model.MediaStoreBucket
import com.pearlspark.sparkmusic.mediastore.model.MediaStoreItem
import com.pearlspark.sparkmusic.mediastore.model.Playlist
import com.pearlspark.sparkmusic.mediastore.model.PlaylistItem
import kmpcommon.uri.Uri
import com.pearlspark.sparkmusic.mediastore.db.Bucket as DbBucket
import com.pearlspark.sparkmusic.mediastore.db.MediaItem as DbMediaItem
import com.pearlspark.sparkmusic.mediastore.db.Playlist as DbPlaylist
import com.pearlspark.sparkmusic.mediastore.db.PlaylistItem as DbPlaylistItem

// SQLite stores every integer as Long; narrow the fields the model exposes as Int.
internal fun DbBucket.toModel() = MediaStoreBucket(
    id = id,
    parentId = parentId,
    uri = Uri.parse(uri),
    name = name,
    aliasName = aliasName,
    excluded = excluded != 0L,
    createdAt = createdAt,
)

internal fun DbMediaItem.toModel() = MediaStoreItem(
    id = id,
    bucketId = bucketId,
    uri = Uri.parse(uri),
    title = title,
    mimeType = mimeType,
    artist = artist,
    album = album,
    genre = genre,
    trackNumber = trackNumber?.toInt(),
    year = year?.toInt(),
    durationMs = durationMs,
    audioCodec = audioCodec,
    videoCodec = videoCodec,
    subtitleCodec = subtitleCodec,
    bitrate = bitrate?.toInt(),
    width = width?.toInt(),
    height = height?.toInt(),
    thumbnailStreamIndex = thumbnailStreamIndex?.toInt(),
    youtubeVid = youtubeVid,
    youtubeItags = youtubeItags,
    fileSize = fileSize,
    lastModified = lastModified,
    createdAt = createdAt,
    loudnessGainDb = loudnessGainDb,
)

internal fun DbPlaylist.toModel() = Playlist(id = id, name = name, createdAt = createdAt)

internal fun DbPlaylistItem.toModel() = PlaylistItem(
    playlistId = playlistId,
    code = code,
    sortKey = sortKey,
    addedAt = addedAt,
)
