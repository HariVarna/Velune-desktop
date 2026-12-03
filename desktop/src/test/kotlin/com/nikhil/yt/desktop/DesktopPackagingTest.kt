package com.nikhil.yt.desktop

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files

class DesktopPackagingTest {
    @Test
    fun windowIconResourceIsBundled() {
        val stream = DesktopAppController::class.java.classLoader.getResourceAsStream("velune.png")
        assertNotNull("Expected velune.png resource on desktop classpath", stream)
        val bytes = stream!!.use { it.readBytes() }
        assertTrue("Expected non-empty velune.png icon", bytes.isNotEmpty())
    }

    @Test
    fun persistedSettingsDefaultsAreValid() {
        val state = DesktopPersistedState()
        assertEquals(ThemeMode.DARK, state.settings.themeMode)
        assertEquals(VeluneThemeStyle.MODERN, state.settings.themeStyle)
        assertEquals(IslandAnchor.TOP_CENTER, state.settings.islandAnchor)
    }

    @Test
    fun timeFormattingWorks() {
        assertEquals("0:00", formatTimeMs(0L))
        assertEquals("3:25", formatTimeMs(205_000L))
    }

    @Test
    fun bundledFfplayResourceIsPreferred() {
        val isWindows = System.getProperty("os.name").lowercase().contains("win")
        val exeName = if (isWindows) "ffplay.exe" else "ffplay"
        val tempDir = Files.createTempDirectory("velune-res-test").toFile()
        val dummyFfplay = tempDir.resolve(exeName).apply { writeBytes(byteArrayOf(1, 2, 3)) }
        val prevProp = System.getProperty("compose.application.resources.dir")
        val player = DesktopAudioPlayer(onTrackEnded = {})
        try {
            System.setProperty("compose.application.resources.dir", tempDir.absolutePath)
            assertEquals(dummyFfplay.absolutePath, player.findFfplayExecutable())
        } finally {
            if (prevProp == null) {
                System.clearProperty("compose.application.resources.dir")
            } else {
                System.setProperty("compose.application.resources.dir", prevProp)
            }
            player.shutdown()
            tempDir.deleteRecursively()
        }
    }
}
