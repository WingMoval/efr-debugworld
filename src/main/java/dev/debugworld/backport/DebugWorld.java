package dev.debugworld.backport;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = DebugWorld.MOD_ID, name = DebugWorld.NAME, version = DebugWorld.VERSION,
        acceptedMinecraftVersions = "[1.7.10]")
public final class DebugWorld {
    public static final String MOD_ID = "debugworld";
    public static final String NAME = "Debug World Backport";
    public static final String VERSION = "0.1.0-dev";
    private static final Logger LOG = LogManager.getLogger(MOD_ID);

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        LOG.info("Debug World Backport {} initialized", VERSION);
    }
}