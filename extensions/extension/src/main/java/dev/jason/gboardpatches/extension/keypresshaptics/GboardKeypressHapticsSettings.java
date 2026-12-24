package dev.jason.gboardpatches.extension.keypresshaptics;

import android.content.SharedPreferences;

public final class GboardKeypressHapticsSettings {
    // Retain the accepted experiment's setting across this extraction.
    public static final String PREF_KEY_ENABLED = "pref_modern_keypress_haptics_enabled";
    public static final boolean DEFAULT_ENABLED = false;
    public static final String PREF_KEY_SOUND_ENABLED = "pref_modern_keypress_sound_enabled";
    public static final boolean DEFAULT_SOUND_ENABLED = false;
    public static final String PREF_KEY_ANIMATION_ENABLED = "pref_modern_keypress_animation_enabled";
    public static final boolean DEFAULT_ANIMATION_ENABLED = false;

    private GboardKeypressHapticsSettings() {}

    public static boolean readEnabled(SharedPreferences preferences) {
        return readBoolean(preferences, PREF_KEY_ENABLED, DEFAULT_ENABLED);
    }

    public static boolean readSoundEnabled(SharedPreferences preferences) {
        return readBoolean(preferences, PREF_KEY_SOUND_ENABLED, DEFAULT_SOUND_ENABLED);
    }

    public static boolean readAnimationEnabled(SharedPreferences preferences) {
        return readBoolean(preferences, PREF_KEY_ANIMATION_ENABLED, DEFAULT_ANIMATION_ENABLED);
    }

    private static boolean readBoolean(SharedPreferences preferences, String key,
            boolean defaultValue) {
        if (preferences == null) return defaultValue;
        Object value = preferences.getAll().get(key);
        // Accept preferences stored as either booleans or strings.
        if (value instanceof Boolean) return (Boolean) value;
        if (value instanceof String) return "true".equalsIgnoreCase((String) value);
        return defaultValue;
    }
}
