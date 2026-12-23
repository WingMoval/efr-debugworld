package dev.debugworld.backport;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MetadataTest {
    @Test
    public void modIdentityIsStable() {
        assertEquals("debugworld", DebugWorld.MOD_ID);
        assertEquals("Debug World Backport", DebugWorld.NAME);
        assertEquals("0.1.0-dev", DebugWorld.VERSION);
    }
}