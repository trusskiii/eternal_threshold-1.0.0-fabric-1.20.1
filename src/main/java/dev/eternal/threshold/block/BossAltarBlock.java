package dev.eternal.threshold.block;

import dev.eternal.threshold.entity.ModBossEntity;
import java.util.function.Supplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BossAltarBlock extends Block {
    private final Supplier<EntityType<ModBossEntity>> bossSupplier;
    private final String bossName;

    public BossAltarBlock(Settings settings, Supplier<EntityType<ModBossEntity>> bossSupplier, String bossName) {
        super(settings);
        this.bossSupplier = bossSupplier;
        this.bossName = bossName;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (world.isClient) {
            return ActionResult.SUCCESS;
        }
        if (hand == Hand.MAIN_HAND && world instanceof ServerWorld serverWorld) {
            ModBossEntity boss = this.bossSupplier.get().create(serverWorld);
            if (boss != null) {
                boss.refreshPositionAndAngles(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, world.random.nextFloat() * 360.0F, 0.0F);
                boss.setCustomName(Text.literal(this.bossName));
                boss.setCustomNameVisible(true);
                serverWorld.spawnEntity(boss);
                serverWorld.playSound(null, pos, SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.HOSTILE, 1.5F, 0.85F);
                serverWorld.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5D, pos.getY() + 1.5D, pos.getZ() + 0.5D, 45, 0.8D, 1.0D, 0.8D, 0.06D);
                player.sendMessage(Text.literal("Призван босс: " + this.bossName), true);
            }
            return ActionResult.CONSUME;
        }
        return ActionResult.PASS;
    }
}
