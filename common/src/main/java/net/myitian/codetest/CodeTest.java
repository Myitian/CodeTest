package net.myitian.codetest;

import net.myitian.codetest.config.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Path;

public final class CodeTest {
    public static final String MOD_ID = "codetest";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Path CONFIG_DIR = PlatformUtil.getConfigDirectory().resolve(MOD_ID);
    public static final File CONFIG = CONFIG_DIR.resolve("MainConfig.json").toFile();

    public static void reloadConfig() {
        if (!Config.load(CONFIG)) {
            Config.save(CONFIG);
        }
    }
}