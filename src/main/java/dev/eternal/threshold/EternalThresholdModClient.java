package dev.eternal.threshold;

import dev.eternal.threshold.entity.ModBossEntity;
import dev.eternal.threshold.entity.ModBosses;
import dev.eternal.threshold.entity.ModNpcEntity;
import dev.eternal.threshold.entity.ModNpcs;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.EntityType;
import net.minecraft.util.Identifier;

public class EternalThresholdModClient implements ClientModInitializer {
    private static final Identifier BOSS_TEXTURE = new Identifier("minecraft", "textures/entity/zombie/zombie.png");
    private static final Identifier NPC_TEXTURE = new Identifier("minecraft", "textures/entity/player/wide/steve.png");

    @Override
    public void onInitializeClient() {
        registerBossRenderer(ModBosses.PRIMORDIAL_GOLEM);
        registerBossRenderer(ModBosses.SILVARA_WARDEN);
        registerBossRenderer(ModBosses.ASTRAL_STALKER);
        registerBossRenderer(ModBosses.IGNIS_ARCHMAGE);
        registerBossRenderer(ModBosses.SLAG_COLOSSUS);
        registerBossRenderer(ModBosses.BONE_LEVIATHAN);
        registerBossRenderer(ModBosses.CHRONOS_AUTOMATON);
        registerBossRenderer(ModBosses.ETHER_ARCHIVIST);
        registerBossRenderer(ModBosses.MIRROR_ARCHON);
        registerBossRenderer(ModBosses.ABYSS_DEVOURER);
        registerBossRenderer(ModBosses.PANTHEON_ARBITER);
        registerBossRenderer(ModBosses.LUCIFER_DEVIL);
        registerBossRenderer(ModBosses.ELOHIM_GOD);
        registerBossRenderer(ModBosses.FROST_TITAN);
        registerBossRenderer(ModBosses.IRON_MATRIARCH);
        registerBossRenderer(ModBosses.PLAGUE_ORACLE);
        registerBossRenderer(ModBosses.PLASMA_SERAPH);
        registerBossRenderer(ModBosses.ECLIPSE_KNIGHT);
        registerBossRenderer(ModBosses.SERAPH_COMMANDER);
        registerNpcRenderer(ModNpcs.NPC_ELDER_KORSAR);
        registerNpcRenderer(ModNpcs.NPC_SMITH_TORIN);
        registerNpcRenderer(ModNpcs.NPC_END_HERMIT);
        registerNpcRenderer(ModNpcs.NPC_ALCHEMIST_MIRA);
        registerNpcRenderer(ModNpcs.NPC_ENCHANTER_VERON);
        registerNpcRenderer(ModNpcs.NPC_ENGINEER_BARTON);
        registerNpcRenderer(ModNpcs.NPC_NECROMANCER_VOR);
        registerNpcRenderer(ModNpcs.NPC_QUANTUM_ARIA);
        registerNpcRenderer(ModNpcs.NPC_MIRROR_SAGE);
        registerNpcRenderer(ModNpcs.NPC_PANTHEON_CHEF);
    }

    private static void registerBossRenderer(EntityType<ModBossEntity> type) {
        EntityRendererRegistry.register(type, ctx ->
                new MobEntityRenderer<ModBossEntity, BipedEntityModel<ModBossEntity>>(
                        ctx,
                        new BipedEntityModel<>(ctx.getPart(EntityModelLayers.ZOMBIE)),
                        0.7F
                ) {
                    @Override
                    public Identifier getTexture(ModBossEntity entity) {
                        return BOSS_TEXTURE;
                    }
                }
        );
    }

    private static void registerNpcRenderer(EntityType<ModNpcEntity> type) {
        EntityRendererRegistry.register(type, ctx ->
                new MobEntityRenderer<ModNpcEntity, PlayerEntityModel<ModNpcEntity>>(
                        ctx,
                        new PlayerEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER), false),
                        0.5F
                ) {
                    @Override
                    public Identifier getTexture(ModNpcEntity entity) {
                        return NPC_TEXTURE;
                    }
                }
        );
    }
}
