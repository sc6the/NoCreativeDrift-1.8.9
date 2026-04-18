package com.github.darkpred.nocreativedrift;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class Config {
    private Configuration cfg;

    public boolean disableVerticalDrift = true;
    public boolean disableNonCreativeDrift = true;

    public void init(File file) {
        cfg = new Configuration(file);
        load();
    }

    public void load() {
        cfg.load();
        disableVerticalDrift = cfg.getBoolean("disableVerticalDrift", "general", true,
                "Also kill vertical drift on jump/sneak release");
        disableNonCreativeDrift = cfg.getBoolean("disableNonCreativeDrift", "general", true,
                "Disable drift for non-creative flight too");
        if (cfg.hasChanged()) cfg.save();
    }

    public boolean enableNonCreativeDrift() {
        return !disableNonCreativeDrift;
    }
}
