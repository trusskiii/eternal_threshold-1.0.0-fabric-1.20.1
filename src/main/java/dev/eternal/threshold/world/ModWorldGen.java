package dev.eternal.threshold.world;

import dev.eternal.threshold.EternalThresholdMod;
import dev.eternal.threshold.block.ModBlocks;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ModWorldGen {
    // 16 Procedural Structure Features (8 distinct architectural styles)
    public static final Feature<DefaultFeatureConfig> AETHER_SANCTUARY_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_aether_sanctuary"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.SANCTUARY_SHRINE, "aether_sanctuary", () -> ModBlocks.AETHER_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> STARLIGHT_OBSERVATORY_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_starlight_observatory"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.WATCHTOWER, "starlight_observatory", () -> ModBlocks.STARLIGHT_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> ETERNAL_OBELISK_SITE_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_eternal_obelisk_site"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.ANCIENT_OBELISK, "eternal_obelisk_site", () -> ModBlocks.AETHER_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> STARLIGHT_METEOR_CRATER_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_starlight_meteor_crater"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.ORE_METEOR_CRATER, "starlight_meteor_crater", () -> ModBlocks.STARLIGHT_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> RUNIC_DRUID_CRYPT_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_runic_druid_crypt"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.UNDERGROUND_VAULT, "runic_druid_crypt", () -> ModBlocks.RUNIC_IRON_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> JADE_MOSS_TEMPLE_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_jade_moss_temple"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.SANCTUARY_SHRINE, "jade_moss_temple", () -> ModBlocks.VERDANT_JADE_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> TWILIGHT_PRISM_TOWER_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_twilight_prism_tower"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.WATCHTOWER, "twilight_prism_tower", () -> ModBlocks.TWILIGHT_CRYSTAL_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> ASHEN_EMBER_FOUNDRY_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_ashen_ember_foundry"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.UNDERGROUND_VAULT, "ashen_ember_foundry", () -> ModBlocks.OBSIDIAN_EMBER_ORE, null, true, false)
    );
    public static final Feature<DefaultFeatureConfig> BASALT_TITAN_FORGES_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_basalt_titan_forges"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.ORE_METEOR_CRATER, "basalt_titan_forges", () -> ModBlocks.ASHEN_TITANIUM_ORE, null, true, false)
    );
    public static final Feature<DefaultFeatureConfig> STORM_COBALT_VAULT_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_storm_cobalt_vault"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.UNDERGROUND_VAULT, "storm_cobalt_vault", () -> ModBlocks.STORM_COBALT_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> BONE_LEVIATHAN_ARENA_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_bone_leviathan_arena"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.BOSS_ALTAR_ARENA, "bone_leviathan_arena", () -> ModBlocks.BONE_FOSSIL_ORE, () -> ModBlocks.BONE_ALTAR, false, false)
    );
    public static final Feature<DefaultFeatureConfig> CRIMSON_SOUL_CATACOMBS_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_crimson_soul_catacombs"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.CATACOMB_CRYPT, "crimson_soul_catacombs", () -> ModBlocks.CRIMSON_SOUL_ORE, null, true, false)
    );
    public static final Feature<DefaultFeatureConfig> VOID_MITHRIL_CITADEL_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_void_mithril_citadel"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.FLOATING_CITADEL, "void_mithril_citadel", () -> ModBlocks.VOID_MITHRIL_ORE, null, false, true)
    );
    public static final Feature<DefaultFeatureConfig> MIRROR_ARCHON_TEMPLE_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_mirror_archon_temple"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.BOSS_ALTAR_ARENA, "mirror_archon_temple", () -> ModBlocks.MIRROR_QUARTZ_ORE, () -> ModBlocks.MIRROR_ALTAR, false, true)
    );
    public static final Feature<DefaultFeatureConfig> SOLAR_PANTHEON_MONOLITH_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_solar_pantheon_monolith"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.ANCIENT_OBELISK, "solar_pantheon_monolith", () -> ModBlocks.SOLAR_GOLD_ORE, null, false, false)
    );
    public static final Feature<DefaultFeatureConfig> ABYSS_BEDROCK_SANCTUM_FEATURE = Registry.register(
            Registries.FEATURE,
            EternalThresholdMod.id("structure_abyss_bedrock_sanctum"),
            new ModStructureFeature(ModStructureFeature.StructureStyle.BOSS_ALTAR_ARENA, "abyss_bedrock_sanctum", () -> ModBlocks.PRIMORDIAL_BEDROCK_ORE, () -> ModBlocks.ABYSS_ALTAR, false, false)
    );

    // 16 Ore Vein PlacedFeature Keys
    public static final RegistryKey<PlacedFeature> ORE_AETHER_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_aether_ore"));
    public static final RegistryKey<PlacedFeature> ORE_RUNIC_IRON_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_runic_iron_ore"));
    public static final RegistryKey<PlacedFeature> ORE_TWILIGHT_CRYSTAL_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_twilight_crystal_ore"));
    public static final RegistryKey<PlacedFeature> ORE_ASHEN_TITANIUM_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_ashen_titanium_ore"));
    public static final RegistryKey<PlacedFeature> ORE_BONE_FOSSIL_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_bone_fossil_ore"));
    public static final RegistryKey<PlacedFeature> ORE_QUANTUM_SILICON_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_quantum_silicon_ore"));
    public static final RegistryKey<PlacedFeature> ORE_MIRROR_QUARTZ_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_mirror_quartz_ore"));
    public static final RegistryKey<PlacedFeature> ORE_PRIMORDIAL_BEDROCK_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_primordial_bedrock_ore"));
    public static final RegistryKey<PlacedFeature> ORE_STARLIGHT_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_starlight_ore"));
    public static final RegistryKey<PlacedFeature> ORE_VERDANT_JADE_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_verdant_jade_ore"));
    public static final RegistryKey<PlacedFeature> ORE_OBSIDIAN_EMBER_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_obsidian_ember_ore"));
    public static final RegistryKey<PlacedFeature> ORE_STORM_COBALT_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_storm_cobalt_ore"));
    public static final RegistryKey<PlacedFeature> ORE_CRIMSON_SOUL_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_crimson_soul_ore"));
    public static final RegistryKey<PlacedFeature> ORE_VOID_MITHRIL_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_void_mithril_ore"));
    public static final RegistryKey<PlacedFeature> ORE_SOLAR_GOLD_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_solar_gold_ore"));
    public static final RegistryKey<PlacedFeature> ORE_ASTRAL_CHRONITE_ORE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("ore_astral_chronite_ore"));

    // 16 Structure PlacedFeature Keys
    public static final RegistryKey<PlacedFeature> STRUCTURE_AETHER_SANCTUARY_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_aether_sanctuary"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_STARLIGHT_OBSERVATORY_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_starlight_observatory"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_ETERNAL_OBELISK_SITE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_eternal_obelisk_site"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_STARLIGHT_METEOR_CRATER_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_starlight_meteor_crater"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_RUNIC_DRUID_CRYPT_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_runic_druid_crypt"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_JADE_MOSS_TEMPLE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_jade_moss_temple"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_TWILIGHT_PRISM_TOWER_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_twilight_prism_tower"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_ASHEN_EMBER_FOUNDRY_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_ashen_ember_foundry"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_BASALT_TITAN_FORGES_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_basalt_titan_forges"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_STORM_COBALT_VAULT_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_storm_cobalt_vault"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_BONE_LEVIATHAN_ARENA_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_bone_leviathan_arena"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_CRIMSON_SOUL_CATACOMBS_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_crimson_soul_catacombs"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_VOID_MITHRIL_CITADEL_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_void_mithril_citadel"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_MIRROR_ARCHON_TEMPLE_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_mirror_archon_temple"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_SOLAR_PANTHEON_MONOLITH_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_solar_pantheon_monolith"));
    public static final RegistryKey<PlacedFeature> STRUCTURE_ABYSS_BEDROCK_SANCTUM_KEY = RegistryKey.of(RegistryKeys.PLACED_FEATURE, EternalThresholdMod.id("structure_abyss_bedrock_sanctum"));

    public static void register() {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_AETHER_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_RUNIC_IRON_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_TWILIGHT_CRYSTAL_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_ASHEN_TITANIUM_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_BONE_FOSSIL_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_QUANTUM_SILICON_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_MIRROR_QUARTZ_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_PRIMORDIAL_BEDROCK_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_STARLIGHT_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_VERDANT_JADE_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_OBSIDIAN_EMBER_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_STORM_COBALT_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_CRIMSON_SOUL_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_VOID_MITHRIL_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_SOLAR_GOLD_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_ASTRAL_CHRONITE_ORE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_AETHER_SANCTUARY_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_STARLIGHT_OBSERVATORY_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_ETERNAL_OBELISK_SITE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_STARLIGHT_METEOR_CRATER_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_RUNIC_DRUID_CRYPT_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_JADE_MOSS_TEMPLE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_TWILIGHT_PRISM_TOWER_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_ASHEN_EMBER_FOUNDRY_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_BASALT_TITAN_FORGES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_STORM_COBALT_VAULT_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_BONE_LEVIATHAN_ARENA_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_CRIMSON_SOUL_CATACOMBS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_VOID_MITHRIL_CITADEL_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_MIRROR_ARCHON_TEMPLE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES, STRUCTURE_SOLAR_PANTHEON_MONOLITH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, STRUCTURE_ABYSS_BEDROCK_SANCTUM_KEY);
        EternalThresholdMod.LOGGER.info("Registered {} natural ore veins and {} procedural structures", 16, 16);
    }
}
