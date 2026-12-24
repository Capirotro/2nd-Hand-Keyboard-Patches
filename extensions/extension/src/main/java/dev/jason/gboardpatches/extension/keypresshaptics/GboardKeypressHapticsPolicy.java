package dev.jason.gboardpatches.extension.keypresshaptics;

public final class GboardKeypressHapticsPolicy {
    public static final String FLAG_NAME = "vibration_effect_min_sdk";
    // Gboard rollout flags that gate keypress audio and key-press animation paths across releases.
    private static final String[] SOUND_FLAG_NAMES = {
            "enable_key_press_sound",
            "enable_keypress_sound",
            "key_press_sound",
            "keypress_sound",
            "keypress_sound_effect",
    };
    private static final String[] ANIMATION_FLAG_NAMES = {
            "enable_key_press_animation",
            "enable_keypress_animation",
            "key_press_animation",
            "keypress_animation",
            "keypress_press_animation",
            "enable_keyboard_key_animation",
    };

    private GboardKeypressHapticsPolicy() {}

    public static boolean isTarget(String name, Object value) {
        return FLAG_NAME.equals(name) && value instanceof Long && ((Long) value).longValue() == 1024L;
    }

    public static boolean isSoundTarget(String name) {
        return contains(SOUND_FLAG_NAMES, name);
    }

    public static boolean isAnimationTarget(String name) {
        return contains(ANIMATION_FLAG_NAMES, name);
    }

    public static Object maybeOverride(String name, Object value, Boolean enabled) {
        return isTarget(name, value) && Boolean.TRUE.equals(enabled) ? Long.valueOf(30L) : value;
    }

    /** Enables a boolean sound/animation flag when the option is on; otherwise preserves stock. */
    public static Object maybeOverrideFeedback(Object value, Boolean enabled) {
        if (!(value instanceof Boolean) || !Boolean.TRUE.equals(enabled)) return value;
        return Boolean.TRUE;
    }

    private static boolean contains(String[] names, String name) {
        if (name == null) return false;
        for (String candidate : names) {
            if (candidate.equals(name)) return true;
        }
        return false;
    }
}
