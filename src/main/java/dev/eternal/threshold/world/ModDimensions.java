package dev.eternal.threshold.world;

import dev.eternal.threshold.EternalThresholdMod;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;

public class ModDimensions {
    public static final RegistryKey<World> TWILIGHT_REACH = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("twilight_reach"));
    public static final RegistryKey<World> ASHEN_RIFT = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("ashen_rift"));
    public static final RegistryKey<World> BONE_WASTES = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("bone_wastes"));
    public static final RegistryKey<World> QUANTUM_CITADEL = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("quantum_citadel"));
    public static final RegistryKey<World> MIRROR_LABYRINTH = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("mirror_labyrinth"));
    public static final RegistryKey<World> FORGOTTEN_PANTHEON = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("forgotten_pantheon"));
    public static final RegistryKey<World> GEHENNA = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("gehenna"));
    public static final RegistryKey<World> HIGH_HEAVENS = RegistryKey.of(RegistryKeys.WORLD, EternalThresholdMod.id("high_heavens"));

    public static void register() {
        EternalThresholdMod.LOGGER.info("Registered {} custom dimension keys", 8);
    }
}
