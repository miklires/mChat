package io.github.miklires.mchat.chat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SoundNamesTest {
    @Test
    void preservesLegacyNamesWithExistingUnderscores() {
        assertEquals("BLOCK_NOTE_BLOCK_PLING", SoundNames.legacyName("block.note_block.pling"));
        assertEquals("ENTITY_EXPERIENCE_ORB_PICKUP", SoundNames.legacyName("entity.experience_orb.pickup"));
    }
}
