package dev.eternal.threshold;

import dev.eternal.threshold.block.ModBlocks;
import dev.eternal.threshold.enchantment.ModEnchantments;
import dev.eternal.threshold.entity.ModBosses;
import dev.eternal.threshold.entity.ModNpcs;
import dev.eternal.threshold.item.ModItemGroups;
import dev.eternal.threshold.item.ModItems;
import dev.eternal.threshold.recipe.ModRecipeTypes;
import dev.eternal.threshold.world.ModDimensions;
import dev.eternal.threshold.world.ModWorldGen;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EternalThresholdMod implements ModInitializer {
    public static final String MOD_ID = "eternal_threshold";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) for Minecraft 1.20.1", "Предел Вечности", MOD_ID);
        ModItems.register();
        ModBlocks.register();
        ModItemGroups.register();
        ModEnchantments.register();
        ModRecipeTypes.register();
        ModBosses.register();
        ModNpcs.register();
        ModDimensions.register();
        ModWorldGen.register();
    }
}
