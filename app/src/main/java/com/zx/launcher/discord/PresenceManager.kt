package com.zx.launcher.discord

/**
 * Discord Rich Presence hook. Create an application in the Discord Developer Portal;
 * its name and icon are what show on the profile ("Playing Zx Launcher").
 * Implement this with the Discord Social SDK. Presence does NOT grant profile badges.
 */
interface PresenceManager {
    fun start()
    fun setPlaying(version: String, startMs: Long)
    fun clear()
}

class NoopPresence : PresenceManager {
    override fun start() {}
    override fun setPlaying(version: String, startMs: Long) {}
    override fun clear() {}
}
