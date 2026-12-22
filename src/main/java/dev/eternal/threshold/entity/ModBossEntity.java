package dev.eternal.threshold.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.VexEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ModBossEntity extends HostileEntity {
    public enum BossArchetype {
        PRIMORDIAL,
        SYLVAN,
        ASTRAL,
        FROST,
        PYRO,
        SLAG,
        IRON_SWARM,
        BONE_LEVIATHAN,
        PLAGUE,
        CHRONOS,
        ARCHIVIST,
        PLASMA,
        MIRROR,
        ECLIPSE,
        ABYSS,
        ARBITER,
        SERAPH,
        DEVIL,
        GOD
    }

    private final ServerBossBar bossBar;
    private final BossArchetype archetype;
    private final String phase2Text;
    private final String phase3Text;
    private int phase = 1;
    private int attackCooldown = 80;
    private int secondaryCooldown = 140;
    private int rewindCooldown = 480;
    private int spiralStep = 0;

    public ModBossEntity(
            EntityType<? extends HostileEntity> entityType,
            World world,
            BossBar.Color barColor,
            BossArchetype archetype,
            String phase2Text,
            String phase3Text
    ) {
        super(entityType, world);
        this.archetype = archetype;
        this.phase2Text = phase2Text;
        this.phase3Text = phase3Text;
        this.bossBar = new ServerBossBar(this.getDisplayName(), barColor, BossBar.Style.NOTCHED_10);
        this.experiencePoints = 250;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.25D, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.85D));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 24.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void setCustomName(Text name) {
        super.setCustomName(name);
        this.bossBar.setName(this.getDisplayName());
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    private void broadcastPhase(ServerWorld world, String message, Formatting color) {
        String label = this.getDisplayName().getString();
        for (ServerPlayerEntity p : world.getPlayers(pl -> pl.squaredDistanceTo(this) <= 2304.0D)) {
            p.sendMessage(Text.literal("[" + label + " · Фаза " + this.phase + "] " + message).formatted(color, Formatting.BOLD), false);
        }
    }

    private void fireRadialBurst(ServerWorld world, int count, double speed, double angleOffset, ParticleEffect trail) {
        Vec3d origin = new Vec3d(this.getX(), this.getBodyY(0.6D), this.getZ());
        world.spawnParticles(trail, origin.x, origin.y, origin.z, 24, 0.5D, 0.4D, 0.5D, 0.08D);
        for (int i = 0; i < count; i++) {
            double angle = angleOffset + (Math.PI * 2.0D * i) / count;
            double vx = Math.cos(angle) * speed;
            double vz = Math.sin(angle) * speed;
            SmallFireballEntity proj = new SmallFireballEntity(world, this, vx, -0.02D, vz);
            proj.setPosition(origin.x + Math.cos(angle) * 1.4D, origin.y, origin.z + Math.sin(angle) * 1.4D);
            world.spawnEntity(proj);
        }
        this.playSound(SoundEvents.ENTITY_BLAZE_SHOOT, 1.3F, 0.75F + this.phase * 0.12F);
    }

    private void performDash(ServerWorld world, LivingEntity target, double power, ParticleEffect trail) {
        Vec3d dir = target.getPos().subtract(this.getPos());
        double len = Math.max(0.1D, dir.length());
        this.setVelocity((dir.x / len) * power, 0.34D, (dir.z / len) * power);
        this.velocityModified = true;
        this.playSound(SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 1.4F, 0.7F);
        world.spawnParticles(trail, this.getX(), this.getBodyY(0.5D), this.getZ(), 32, 0.6D, 0.6D, 0.6D, 0.12D);
    }

    private void performTeleportBehind(ServerWorld world, LivingEntity target, ParticleEffect burst) {
        Vec3d look = target.getRotationVec(1.0F);
        double tx = target.getX() - look.x * 4.0D;
        double ty = target.getY();
        double tz = target.getZ() - look.z * 4.0D;
        world.spawnParticles(burst, this.getX(), this.getBodyY(0.5D), this.getZ(), 28, 0.5D, 0.8D, 0.5D, 0.08D);
        this.requestTeleport(tx, ty, tz);
        world.spawnParticles(burst, tx, ty + 1.0D, tz, 28, 0.5D, 0.8D, 0.5D, 0.08D);
        this.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.4F, 0.9F);
    }

    private void spawnSkyMeteors(ServerWorld world, LivingEntity target, int count) {
        for (int i = 0; i < count; i++) {
            double ox = (world.random.nextDouble() - 0.5D) * 10.0D;
            double oz = (world.random.nextDouble() - 0.5D) * 10.0D;
            double sx = target.getX() + ox;
            double sy = target.getY() + 14.0D + world.random.nextDouble() * 4.0D;
            double sz = target.getZ() + oz;
            SmallFireballEntity meteor = new SmallFireballEntity(world, this, 0.0D, -0.85D, 0.0D);
            meteor.setPosition(sx, sy, sz);
            world.spawnEntity(meteor);
            world.spawnParticles(ParticleTypes.FLAME, target.getX() + ox, target.getY() + 0.3D, target.getZ() + oz, 10, 0.3D, 0.1D, 0.3D, 0.02D);
        }
        this.playSound(SoundEvents.ENTITY_BLAZE_SHOOT, 1.5F, 0.55F);
    }

    private void strikeLightningRing(ServerWorld world, LivingEntity target, int count, double radius) {
        for (int i = 0; i < count; i++) {
            double angle = (Math.PI * 2.0D * i) / count;
            double lx = target.getX() + Math.cos(angle) * radius;
            double lz = target.getZ() + Math.sin(angle) * radius;
            LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(world);
            if (bolt != null) {
                bolt.refreshPositionAfterTeleport(lx, target.getY(), lz);
                world.spawnEntity(bolt);
            }
        }
        this.playSound(SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, 1.5F, 0.9F);
    }

    private void applyGravityVortex(ServerWorld world, double radius, double strength, ParticleEffect particles) {
        world.spawnParticles(particles, this.getX(), this.getBodyY(0.6D), this.getZ(), 40, 1.6D, 1.0D, 1.6D, 0.08D);
        for (ServerPlayerEntity p : world.getPlayers(pl -> pl.squaredDistanceTo(this) <= radius * radius && !pl.isCreative() && !pl.isSpectator())) {
            Vec3d pull = this.getPos().subtract(p.getPos());
            double len = Math.max(0.5D, pull.length());
            p.addVelocity((pull.x / len) * strength, 0.12D, (pull.z / len) * strength);
            p.velocityModified = true;
        }
    }

    private void summonMinions(ServerWorld world, String kind, int desiredCount) {
        Box box = Box.of(this.getPos(), 26.0D, 16.0D, 26.0D);
        int existing = 0;
        if ("vex".equals(kind)) {
            existing = world.getEntitiesByClass(VexEntity.class, box, e -> e.isAlive()).size();
        } else if ("blaze".equals(kind)) {
            existing = world.getEntitiesByClass(BlazeEntity.class, box, e -> e.isAlive()).size();
        } else if ("wither_skeleton".equals(kind)) {
            existing = world.getEntitiesByClass(WitherSkeletonEntity.class, box, e -> e.isAlive()).size();
        } else if ("skeleton".equals(kind)) {
            existing = world.getEntitiesByClass(SkeletonEntity.class, box, e -> e.isAlive()).size();
        } else {
            existing = world.getEntitiesByClass(CaveSpiderEntity.class, box, e -> e.isAlive()).size();
        }
        int toSpawn = Math.max(0, Math.min(3 - existing, desiredCount));
        for (int i = 0; i < toSpawn; i++) {
            double ox = (world.random.nextDouble() - 0.5D) * 5.0D;
            double oz = (world.random.nextDouble() - 0.5D) * 5.0D;
            LivingEntity minion;
            if ("vex".equals(kind)) {
                minion = EntityType.VEX.create(world);
            } else if ("blaze".equals(kind)) {
                minion = EntityType.BLAZE.create(world);
            } else if ("wither_skeleton".equals(kind)) {
                minion = EntityType.WITHER_SKELETON.create(world);
            } else if ("skeleton".equals(kind)) {
                minion = EntityType.SKELETON.create(world);
            } else {
                minion = EntityType.CAVE_SPIDER.create(world);
            }
            if (minion != null) {
                minion.refreshPositionAndAngles(this.getX() + ox, this.getY() + 1.0D, this.getZ() + oz, world.random.nextFloat() * 360.0F, 0.0F);
                world.spawnEntity(minion);
            }
        }
        if (toSpawn > 0) {
            this.playSound(SoundEvents.ENTITY_EVOKER_CAST_SPELL, 1.3F, 0.9F);
            world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 1.2D, this.getZ(), 28, 1.0D, 0.8D, 1.0D, 0.05D);
        }
    }

    private void applyAura(ServerWorld world, double radius, StatusEffectInstance effect, ParticleEffect particles) {
        world.spawnParticles(particles, this.getX(), this.getBodyY(0.5D), this.getZ(), 45, 2.2D, 0.6D, 2.2D, 0.06D);
        for (ServerPlayerEntity p : world.getPlayers(pl -> pl.squaredDistanceTo(this) <= radius * radius && !pl.isCreative() && !pl.isSpectator())) {
            p.addStatusEffect(new StatusEffectInstance(effect));
        }
    }

    private void runPrimaryAbility(ServerWorld world, LivingEntity target) {
        double spin = this.spiralStep * 0.35D;
        this.spiralStep++;
        switch (this.archetype) {
            case PRIMORDIAL:
                performDash(world, target, 1.35D, ParticleTypes.EXPLOSION);
                break;
            case SYLVAN:
                applyAura(world, 12.0D, new StatusEffectInstance(StatusEffects.POISON, 100, this.phase >= 2 ? 1 : 0), ParticleTypes.WITCH);
                break;
            case ASTRAL:
                performTeleportBehind(world, target, ParticleTypes.PORTAL);
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 50, 0));
                break;
            case FROST:
                fireRadialBurst(world, this.phase >= 2 ? 10 : 8, 0.45D, spin, ParticleTypes.SNOWFLAKE);
                break;
            case PYRO:
                fireRadialBurst(world, this.phase >= 3 ? 14 : 10, 0.52D, spin, ParticleTypes.FLAME);
                break;
            case SLAG:
                performDash(world, target, 1.55D, ParticleTypes.FLAME);
                break;
            case IRON_SWARM:
                fireRadialBurst(world, 8, 0.48D, spin, ParticleTypes.ELECTRIC_SPARK);
                break;
            case BONE_LEVIATHAN:
                performDash(world, target, 1.6D, ParticleTypes.SMOKE);
                fireRadialBurst(world, 8, 0.42D, spin, ParticleTypes.SMOKE);
                break;
            case PLAGUE:
                applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.POISON, 120, 1), ParticleTypes.WITCH);
                applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.NAUSEA, 90, 0), ParticleTypes.WITCH);
                break;
            case CHRONOS:
                fireRadialBurst(world, 10, 0.5D, spin, ParticleTypes.END_ROD);
                break;
            case ARCHIVIST:
                performTeleportBehind(world, target, ParticleTypes.END_ROD);
                fireRadialBurst(world, 8, 0.48D, spin, ParticleTypes.PORTAL);
                break;
            case PLASMA:
                performDash(world, target, 1.75D, ParticleTypes.ELECTRIC_SPARK);
                break;
            case MIRROR:
                performTeleportBehind(world, target, ParticleTypes.END_ROD);
                fireRadialBurst(world, 12, 0.5D, spin, ParticleTypes.END_ROD);
                break;
            case ECLIPSE:
                performDash(world, target, 1.85D, ParticleTypes.SOUL_FIRE_FLAME);
                applyAura(world, 12.0D, new StatusEffectInstance(StatusEffects.DARKNESS, 80, 0), ParticleTypes.SMOKE);
                break;
            case ABYSS:
                applyGravityVortex(world, 18.0D, 0.65D, ParticleTypes.PORTAL);
                applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0), ParticleTypes.SMOKE);
                break;
            case ARBITER:
                performDash(world, target, 1.9D, ParticleTypes.END_ROD);
                fireRadialBurst(world, this.phase >= 2 ? 12 : 8, 0.52D, spin, ParticleTypes.END_ROD);
                break;
            case SERAPH:
                fireRadialBurst(world, 12, 0.58D, spin, ParticleTypes.END_ROD);
                performDash(world, target, 1.7D, ParticleTypes.END_ROD);
                break;
            case DEVIL:
                fireRadialBurst(world, this.phase >= 3 ? 16 : 12, 0.62D, spin, ParticleTypes.SOUL_FIRE_FLAME);
                if (this.phase >= 2) {
                    applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.WITHER, 80, this.phase >= 3 ? 2 : 1), ParticleTypes.SOUL_FIRE_FLAME);
                    this.heal(this.getMaxHealth() * 0.008F);
                }
                break;
            case GOD:
                fireRadialBurst(world, this.phase >= 3 ? 18 : 14, 0.68D, spin, ParticleTypes.END_ROD);
                if (this.phase >= 3) {
                    performTeleportBehind(world, target, ParticleTypes.END_ROD);
                }
                break;
        }
    }

    private void runSecondaryAbility(ServerWorld world, LivingEntity target) {
        switch (this.archetype) {
            case PRIMORDIAL:
                spawnSkyMeteors(world, target, 3);
                break;
            case SYLVAN:
                if (this.phase >= 2) summonMinions(world, "spider", 2);
                break;
            case ASTRAL:
                fireRadialBurst(world, 6, 0.5D, 0.0D, ParticleTypes.PORTAL);
                break;
            case FROST:
                applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1), ParticleTypes.SNOWFLAKE);
                if (this.phase >= 2) performDash(world, target, 1.5D, ParticleTypes.SNOWFLAKE);
                break;
            case PYRO:
                spawnSkyMeteors(world, target, this.phase >= 3 ? 7 : 4);
                break;
            case SLAG:
                fireRadialBurst(world, 8, 0.48D, 0.2D, ParticleTypes.FLAME);
                break;
            case IRON_SWARM:
                summonMinions(world, "vex", 2);
                applyGravityVortex(world, 16.0D, 0.5D, ParticleTypes.ELECTRIC_SPARK);
                break;
            case BONE_LEVIATHAN:
                if (this.phase >= 2) summonMinions(world, "wither_skeleton", 2);
                break;
            case PLAGUE:
                fireRadialBurst(world, 8, 0.45D, 0.0D, ParticleTypes.WITCH);
                if (this.phase >= 2) summonMinions(world, "skeleton", 2);
                break;
            case CHRONOS:
                applyAura(world, 16.0D, new StatusEffectInstance(StatusEffects.SLOWNESS, 110, 1), ParticleTypes.END_ROD);
                applyAura(world, 16.0D, new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 110, 1), ParticleTypes.END_ROD);
                break;
            case ARCHIVIST:
                applyAura(world, 14.0D, new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 100, 1), ParticleTypes.PORTAL);
                break;
            case PLASMA:
                strikeLightningRing(world, target, this.phase >= 2 ? 4 : 2, 3.5D);
                break;
            case MIRROR:
                if (this.phase >= 2) applyGravityVortex(world, 16.0D, 0.55D, ParticleTypes.END_ROD);
                break;
            case ECLIPSE:
                strikeLightningRing(world, target, 4, 4.0D);
                if (this.phase >= 2) performTeleportBehind(world, target, ParticleTypes.SOUL_FIRE_FLAME);
                break;
            case ABYSS:
                fireRadialBurst(world, 12, 0.55D, this.spiralStep * 0.25D, ParticleTypes.PORTAL);
                break;
            case ARBITER:
                strikeLightningRing(world, target, 4, 3.5D);
                break;
            case SERAPH:
                strikeLightningRing(world, target, 4, 4.0D);
                break;
            case DEVIL:
                spawnSkyMeteors(world, target, this.phase >= 3 ? 8 : 5);
                if (this.phase >= 2) summonMinions(world, "blaze", 2);
                performDash(world, target, 1.95D, ParticleTypes.SOUL_FIRE_FLAME);
                break;
            case GOD:
                strikeLightningRing(world, target, this.phase >= 3 ? 6 : 4, 4.5D);
                if (this.phase >= 2) summonMinions(world, "vex", 2);
                if (this.phase >= 3) {
                    applyAura(world, 18.0D, new StatusEffectInstance(StatusEffects.LEVITATION, 45, 0), ParticleTypes.END_ROD);
                    this.playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1.6F, 1.1F);
                }
                break;
        }
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        float ratio = this.getMaxHealth() > 0.0F ? this.getHealth() / this.getMaxHealth() : 0.0F;
        this.bossBar.setPercent(Math.max(0.0F, Math.min(1.0F, ratio)));

        if (!(this.getWorld() instanceof ServerWorld serverWorld)) {
            return;
        }

        // Calamity 3-phase progression (60% Phase 2, 30% Phase 3 Enrage)
        if (this.phase == 1 && ratio <= 0.60F) {
            this.phase = 2;
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 20 * 600, 0));
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 20 * 600, 0));
            this.playSound(SoundEvents.ENTITY_WITHER_SPAWN, 1.4F, 0.9F);
            serverWorld.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 1.5D, this.getZ(), 65, 1.1D, 1.3D, 1.1D, 0.08D);
            broadcastPhase(serverWorld, this.phase2Text, Formatting.GOLD);
        } else if (this.phase == 2 && ratio <= 0.30F) {
            this.phase = 3;
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 20 * 600, 1));
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 20 * 600, 1));
            this.playSound(SoundEvents.ENTITY_WITHER_SPAWN, 1.6F, 0.65F);
            serverWorld.spawnParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 1.6D, this.getZ(), 20, 1.5D, 1.5D, 1.5D, 0.1D);
            broadcastPhase(serverWorld, this.phase3Text, Formatting.RED);
        }

        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive() || target.squaredDistanceTo(this) > 2304.0D) {
            return;
        }

        if (this.archetype == BossArchetype.CHRONOS && this.phase >= 2) {
            this.rewindCooldown--;
            if (this.rewindCooldown <= 0) {
                this.rewindCooldown = 500;
                this.heal(this.getMaxHealth() * 0.08F);
                serverWorld.spawnParticles(ParticleTypes.END_ROD, this.getX(), this.getBodyY(0.6D), this.getZ(), 50, 1.2D, 1.2D, 1.2D, 0.1D);
                this.playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1.5F, 0.8F);
                broadcastPhase(serverWorld, "Временной откат восстановил 8% прочности!", Formatting.AQUA);
            }
        }

        int speedMult = this.phase >= 3 ? 25 : this.phase == 2 ? 12 : 0;
        this.attackCooldown--;
        if (this.attackCooldown <= 0) {
            this.attackCooldown = Math.max(55, (this.archetype == BossArchetype.GOD || this.archetype == BossArchetype.DEVIL ? 90 : 120) - speedMult);
            runPrimaryAbility(serverWorld, target);
        }

        this.secondaryCooldown--;
        if (this.secondaryCooldown <= 0) {
            this.secondaryCooldown = Math.max(85, 165 - speedMult);
            runSecondaryAbility(serverWorld, target);
        }
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        super.onDeath(damageSource);
        this.bossBar.clearPlayers();
    }

    @Override
    public boolean canImmediatelyDespawn(double distanceSquared) {
        return false;
    }
}
