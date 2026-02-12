package com.neuromuser.dreamoracle;

import net.fabricmc.api.ClientModInitializer;

public class DreamOracleClient implements ClientModInitializer {
        @Override
        public void onInitializeClient() {
                DreamOracle.LOGGER.info(
                    "Client initialization for {}!", DreamOracle.MOD_ID);
        }
}
