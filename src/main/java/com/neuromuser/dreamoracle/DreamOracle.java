package com.neuromuser.dreamoracle;

import com.neuromuser.dreamoracle.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DreamOracle implements ModInitializer {
        public static final String MOD_ID = "dream-oracle";
        public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

        @Override
        public void onInitialize() {
                ModSounds.initialize();
        }
}
