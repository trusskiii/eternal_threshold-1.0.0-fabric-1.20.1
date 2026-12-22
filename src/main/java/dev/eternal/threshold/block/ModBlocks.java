package dev.eternal.threshold.block;

import dev.eternal.threshold.EternalThresholdMod;
import dev.eternal.threshold.entity.ModBosses;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBlocks {
    public static final Block STEAM_PRESS = registerBlock("steam_press", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));
    public static final Block RUNIC_WORKBENCH = registerBlock("runic_workbench", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));
    public static final Block ALCHEMY_CAULDRON = registerBlock("alchemy_cauldron", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));
    public static final Block QUANTUM_SYNTHESIZER = registerBlock("quantum_synthesizer", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));
    public static final Block BEDROCK_FORGE = registerBlock("bedrock_forge", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));
    public static final Block APOTHEOSIS_ALTAR = registerBlock("apotheosis_altar", new Block(FabricBlockSettings.create().strength(6.0F, 1200.0F).requiresTool()));

    // Placeable Ore Blocks (Acts 1-7)
    public static final Block AETHER_ORE = registerBlock("aether_ore", new Block(FabricBlockSettings.create().strength(4.0F, 6.0F).requiresTool()));
    public static final Block RUNIC_IRON_ORE = registerBlock("runic_iron_ore", new Block(FabricBlockSettings.create().strength(5.0F, 8.0F).requiresTool()));
    public static final Block TWILIGHT_CRYSTAL_ORE = registerBlock("twilight_crystal_ore", new Block(FabricBlockSettings.create().strength(5.5F, 9.0F).requiresTool()));
    public static final Block ASHEN_TITANIUM_ORE = registerBlock("ashen_titanium_ore", new Block(FabricBlockSettings.create().strength(7.0F, 18.0F).requiresTool()));
    public static final Block BONE_FOSSIL_ORE = registerBlock("bone_fossil_ore", new Block(FabricBlockSettings.create().strength(6.5F, 16.0F).requiresTool()));
    public static final Block QUANTUM_SILICON_ORE = registerBlock("quantum_silicon_ore", new Block(FabricBlockSettings.create().strength(9.0F, 30.0F).requiresTool()));
    public static final Block MIRROR_QUARTZ_ORE = registerBlock("mirror_quartz_ore", new Block(FabricBlockSettings.create().strength(10.0F, 40.0F).requiresTool()));
    public static final Block PRIMORDIAL_BEDROCK_ORE = registerBlock("primordial_bedrock_ore", new Block(FabricBlockSettings.create().strength(24.0F, 1200.0F).requiresTool()));
    public static final Block STARLIGHT_ORE = registerBlock("starlight_ore", new Block(FabricBlockSettings.create().strength(4.5F, 8.0F).requiresTool()));
    public static final Block VERDANT_JADE_ORE = registerBlock("verdant_jade_ore", new Block(FabricBlockSettings.create().strength(5.5F, 10.0F).requiresTool()));
    public static final Block OBSIDIAN_EMBER_ORE = registerBlock("obsidian_ember_ore", new Block(FabricBlockSettings.create().strength(8.0F, 35.0F).requiresTool()));
    public static final Block STORM_COBALT_ORE = registerBlock("storm_cobalt_ore", new Block(FabricBlockSettings.create().strength(7.5F, 22.0F).requiresTool()));
    public static final Block CRIMSON_SOUL_ORE = registerBlock("crimson_soul_ore", new Block(FabricBlockSettings.create().strength(8.5F, 28.0F).requiresTool()));
    public static final Block VOID_MITHRIL_ORE = registerBlock("void_mithril_ore", new Block(FabricBlockSettings.create().strength(11.0F, 45.0F).requiresTool()));
    public static final Block SOLAR_GOLD_ORE = registerBlock("solar_gold_ore", new Block(FabricBlockSettings.create().strength(12.0F, 60.0F).requiresTool()));
    public static final Block ASTRAL_CHRONITE_ORE = registerBlock("astral_chronite_ore", new Block(FabricBlockSettings.create().strength(18.0F, 600.0F).requiresTool()));

    // Decorative & Utility Chronicle Blocks
    public static final Block ETERNAL_WAYPOINT = registerBlock("eternal_waypoint", new Block(FabricBlockSettings.create().strength(8.0F, 1200.0F).requiresTool().luminance(state -> 12)));
    public static final Block VOID_GLASS_BLOCK = registerBlock("void_glass_block", new Block(FabricBlockSettings.create().strength(4.0F, 600.0F).requiresTool().luminance(state -> 6)));

    public static final Block RUNIC_MOSS_STONE = registerBlock("runic_moss_stone", new Block(FabricBlockSettings.create().strength(3.5F, 12.0F).requiresTool()));
    public static final Block CHARRED_BASALT_BRICKS = registerBlock("charred_basalt_bricks", new Block(FabricBlockSettings.create().strength(4.5F, 20.0F).requiresTool()));
    public static final Block BONE_PORTAL_FRAME = registerBlock("bone_portal_frame", new Block(FabricBlockSettings.create().strength(6.0F, 30.0F).requiresTool()));
    public static final Block QUANTUM_ALLOY_FRAME = registerBlock("quantum_alloy_frame", new Block(FabricBlockSettings.create().strength(10.0F, 600.0F).requiresTool()));
    public static final Block MIRROR_PORTAL_FRAME = registerBlock("mirror_portal_frame", new Block(FabricBlockSettings.create().strength(12.0F, 800.0F).requiresTool()));
    public static final Block CARVED_BEDROCK_FRAME = registerBlock("carved_bedrock_frame", new Block(FabricBlockSettings.create().strength(50.0F, 3600000.0F).requiresTool()));
    public static final Block INFERNAL_SEAL_BLOCK = registerBlock("infernal_seal_block", new Block(FabricBlockSettings.create().strength(50.0F, 3600000.0F).requiresTool()));
    public static final Block CELESTIAL_SEAL_BLOCK = registerBlock("celestial_seal_block", new Block(FabricBlockSettings.create().strength(50.0F, 3600000.0F).requiresTool()));

    // Interactive Boss Summoning Altars
    public static final Block BONE_ALTAR = registerBlock("bone_altar", new BossAltarBlock(FabricBlockSettings.create().strength(8.0F, 1200.0F).requiresTool(), () -> ModBosses.BONE_LEVIATHAN, "Костяной Левиафан"));
    public static final Block MIRROR_ALTAR = registerBlock("mirror_altar", new BossAltarBlock(FabricBlockSettings.create().strength(10.0F, 1200.0F).requiresTool(), () -> ModBosses.MIRROR_ARCHON, "Зеркальный Архонт"));
    public static final Block ABYSS_ALTAR = registerBlock("abyss_altar", new BossAltarBlock(FabricBlockSettings.create().strength(50.0F, 3600000.0F).requiresTool(), () -> ModBosses.ABYSS_DEVOURER, "Пожиратель Бездны"));

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.ITEM, EternalThresholdMod.id(name), new BlockItem(block, new FabricItemSettings()));
        return Registry.register(Registries.BLOCK, EternalThresholdMod.id(name), block);
    }

    public static void register() {
        EternalThresholdMod.LOGGER.info("Registered crafting stations, {} ore blocks, utility blocks, altars, and portal frames", 16);
    }
}
