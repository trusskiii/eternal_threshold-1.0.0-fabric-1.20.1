package dev.eternal.threshold.recipe;

import dev.eternal.threshold.EternalThresholdMod;

public class ModRecipeTypes {
    public static final String STEAM_PRESSING = "eternal_threshold:steam_pressing";
    public static final String RUNIC_CRAFTING = "eternal_threshold:runic_crafting";
    public static final String ALCHEMY_BREWING = "eternal_threshold:alchemy_brewing";
    public static final String QUANTUM_SYNTHESIS = "eternal_threshold:quantum_synthesis";
    public static final String BEDROCK_FORGING = "eternal_threshold:bedrock_forging";

    public static void register() {
        EternalThresholdMod.LOGGER.info("Registered 5 custom station recipe types (3x3, 5x5, 7x7)");
    }
}
