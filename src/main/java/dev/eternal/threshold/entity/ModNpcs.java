package dev.eternal.threshold.entity;

import dev.eternal.threshold.EternalThresholdMod;
import dev.eternal.threshold.item.ModItems;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;

public class ModNpcs {
    // Старейшина Корсар (Хранитель пророчества, Act 1, overworld)
    public static final EntityType<ModNpcEntity> NPC_ELDER_KORSAR = registerNpc("elder_korsar", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.AETHER_SHARD, 4), new ItemStack(ModItems.AETHER_BREAD, 6), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.DRAGON_SCALE, 2), new ItemStack(ModItems.SOUL_PARCHMENT, 4), 16, 10, 0.05F));
        return list;
    });

    // Кузнец Торин (Мастер латуни и стали, Act 1, overworld)
    public static final EntityType<ModNpcEntity> NPC_SMITH_TORIN = registerNpc("smith_torin", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.BRASS_GEAR, 6), new ItemStack(ModItems.STEEL_PLATE, 4), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.RUNIC_ALLOY, 4), new ItemStack(ModItems.STEEL_DRILL, 1), 16, 10, 0.05F));
        return list;
    });

    // Отшельник Края (Охотник на драконов, Act 1, the_end)
    public static final EntityType<ModNpcEntity> NPC_END_HERMIT = registerNpc("end_hermit", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.DRAGON_SCALE, 3), new ItemStack(ModItems.DRAGON_STEAK, 4), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.DRAGON_SCALE, 6), new ItemStack(ModItems.ELDER_RUNE, 2), 16, 10, 0.05F));
        return list;
    });

    // Алхимик Мира (Травница Сумрака, Act 2, twilight_reach)
    public static final EntityType<ModNpcEntity> NPC_ALCHEMIST_MIRA = registerNpc("alchemist_mira", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.MOON_SILVER, 3), new ItemStack(ModItems.LUNAR_TEA, 3), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.MOON_SILVER, 2), new ItemStack(ModItems.SHADOW_BERRY_PIE, 4), 16, 10, 0.05F));
        return list;
    });

    // Архимаг Верон (Хранитель запретных чар, Act 2, twilight_reach)
    public static final EntityType<ModNpcEntity> NPC_ENCHANTER_VERON = registerNpc("enchanter_veron", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.ELDER_RUNE, 4), new ItemStack(ModItems.ENCHANT_TOME, 1), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.RUNIC_ESSENCE, 12), new ItemStack(ModItems.MANA_RING, 1), 16, 10, 0.05F));
        return list;
    });

    // Инженер Бартон (Главный механик турбин, Act 3, ashen_rift)
    public static final EntityType<ModNpcEntity> NPC_ENGINEER_BARTON = registerNpc("engineer_barton", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.STEEL_PLATE, 6), new ItemStack(ModItems.SILICON_WAFER, 4), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.BRASS_GEAR, 4), new ItemStack(ModItems.ASH_JERKY, 5), 16, 10, 0.05F));
        return list;
    });

    // Костоправ Вор (Смотритель Пустоши, Act 4, bone_wastes)
    public static final EntityType<ModNpcEntity> NPC_NECROMANCER_VOR = registerNpc("necromancer_vor", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.BONE_INGOT, 4), new ItemStack(ModItems.BONE_BROTH, 3), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.PLAGUE_ICHOR, 2), new ItemStack(ModItems.TITAN_BLOOD, 3), 16, 10, 0.05F));
        return list;
    });

    // Ария-07 (Кибер-проводник Цитадели, Act 5, quantum_citadel)
    public static final EntityType<ModNpcEntity> NPC_QUANTUM_ARIA = registerNpc("quantum_aria", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.QUANTUM_CIRCUIT, 2), new ItemStack(ModItems.QUANTUM_RATION, 6), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.PLASMA_CORE, 2), new ItemStack(ModItems.GRAV_CAPACITOR, 1), 16, 10, 0.05F));
        return list;
    });

    // Хранитель Зеркал (Наблюдатель отражений, Act 6, mirror_labyrinth)
    public static final EntityType<ModNpcEntity> NPC_MIRROR_SAGE = registerNpc("mirror_sage", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.MIRROR_SHARD, 4), new ItemStack(ModItems.MIRROR_HONEY, 3), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.ECLIPSE_CREST, 2), new ItemStack(ModItems.ECLIPSE_ARMOR_CLOAK, 1), 16, 10, 0.05F));
        return list;
    });

    // Повар Пантеона (Мастер пиршеств, Act 7, forgotten_pantheon)
    public static final EntityType<ModNpcEntity> NPC_PANTHEON_CHEF = registerNpc("pantheon_chef", () -> {
        TradeOfferList list = new TradeOfferList();
        list.add(new TradeOffer(new ItemStack(ModItems.VOID_CORE, 1), new ItemStack(ModItems.PANTHEON_WINE, 4), 16, 10, 0.05F));
        list.add(new TradeOffer(new ItemStack(ModItems.CELESTIAL_ESSENCE, 2), new ItemStack(ModItems.CELESTIAL_AMBROSIA, 3), 16, 10, 0.05F));
        return list;
    });

    private static EntityType<ModNpcEntity> registerNpc(String name, Supplier<TradeOfferList> offersFactory) {
        return Registry.register(
                Registries.ENTITY_TYPE,
                EternalThresholdMod.id("npc_" + name),
                FabricEntityTypeBuilder.<ModNpcEntity>create(SpawnGroup.CREATURE, (type, world) -> new ModNpcEntity(type, world, offersFactory))
                        .dimensions(EntityDimensions.fixed(0.6F, 1.95F))
                        .build()
        );
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(NPC_ELDER_KORSAR, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_SMITH_TORIN, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_END_HERMIT, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_ALCHEMIST_MIRA, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_ENCHANTER_VERON, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_ENGINEER_BARTON, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_NECROMANCER_VOR, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_QUANTUM_ARIA, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_MIRROR_SAGE, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        FabricDefaultAttributeRegistry.register(NPC_PANTHEON_CHEF, MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D));
        EternalThresholdMod.LOGGER.info("Registered {} interactive NPC traders", 10);
    }
}
