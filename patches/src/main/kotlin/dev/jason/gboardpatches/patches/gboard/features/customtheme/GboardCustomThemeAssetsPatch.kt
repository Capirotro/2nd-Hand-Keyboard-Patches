package dev.jason.gboardpatches.patches.gboard.features.customtheme

import app.morphe.patcher.patch.ResourcePatchContext
import app.morphe.patcher.patch.resourcePatch
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD

internal val gboardCustomThemeAssetsPatch = resourcePatch(
    description = "複製 Custom Theme catalog、內建主題包與預覽圖到 target APK。"
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    finalize { copyCustomThemeAssets() }
}

context(context: ResourcePatchContext)
private fun copyCustomThemeAssets() = with(context) {
    val loader = object {}.javaClass.classLoader
    for (relativePath in CUSTOM_THEME_ASSET_FILES) {
        val bytes = loader.getResourceAsStream("$RESOURCE_ROOT/$relativePath")?.use { it.readBytes() }
            ?: error("Custom Theme asset not found: $relativePath")
        val target = this["assets/gboard-custom-themes/$relativePath", false]
        target.parentFile?.mkdirs()
        target.outputStream().use { it.write(bytes) }
    }
}

private const val RESOURCE_ROOT = "custom-theme-assets"

internal val CUSTOM_THEME_ASSET_FILES = listOf(
    "catalog.json",
    "themes/jiboard-builtin-themes.zip",
    "previews/jiboard/liquid_glass.png",
    "previews/jiboard/rgb_neon.png",
    "previews/jiboard/transparent.png",
)
