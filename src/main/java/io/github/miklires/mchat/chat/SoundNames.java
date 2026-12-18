package io.github.miklires.mchat.chat;

import java.util.Locale;

final class SoundNames {
    private SoundNames() {}

    static String legacyName(String minecraftPath) {
        return minecraftPath.replace('.', '_').toUpperCase(Locale.ROOT);
    }
}
