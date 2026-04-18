package com.github.darkpred.nocreativedrift;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = NoCreativeDrift.MODID, name = NoCreativeDrift.NAME, version = NoCreativeDrift.VERSION, clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class NoCreativeDrift {
    public static final String MODID = "nocreativedrift";
    public static final String NAME = "No Creative Drift";
    public static final String VERSION = "1.0";

    public static final Config CONFIG = new Config();
    public static final DriftUtil DRIFT_UTIL = new DriftUtil();

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        CONFIG.init(event.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ClientEventHandler());
    }
}
