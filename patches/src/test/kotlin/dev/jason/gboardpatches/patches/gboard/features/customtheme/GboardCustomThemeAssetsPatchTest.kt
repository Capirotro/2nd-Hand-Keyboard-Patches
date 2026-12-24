package dev.jason.gboardpatches.patches.gboard.features.customtheme

import java.nio.file.Files
import java.nio.file.Path
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GboardCustomThemeAssetsPatchTest {
    @Test
    fun `mpp embeds catalog built-in theme pack and local preview images without remote previews`() {
        val root = Path.of("src/main/resources/custom-theme-assets")
        val files = Files.walk(root).use { paths ->
            paths.filter(Files::isRegularFile)
                .map { path -> root.relativize(path).toString().replace('\\', '/') }
                .sorted()
                .toList()
        }

        assertEquals(CUSTOM_THEME_ASSET_FILES.sorted(), files)
        assertEquals("catalog.json", files.first())
        assertTrue(files.any { it == "themes/jiboard-builtin-themes.zip" })
        assertTrue(files.containsAll(listOf(
            "previews/jiboard/liquid_glass.png",
            "previews/jiboard/rgb_neon.png",
            "previews/jiboard/transparent.png",
        )))
        assertFalse(Files.exists(root.resolve("previews").resolve("3D_ThemePack")))
        val source = Files.readString(Path.of(
            "src/main/kotlin/dev/jason/gboardpatches/patches/gboard/features/customtheme/" +
                "GboardCustomThemeAssetsPatch.kt"
        ))
        assertTrue(source.contains("assets/gboard-custom-themes/\$relativePath"))
        assertFalse(source.contains("index.txt"))
    }
}
