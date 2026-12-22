package dev.eternal.threshold.world;

import dev.eternal.threshold.EternalThresholdMod;
import dev.eternal.threshold.block.ModBlocks;
import java.util.function.Supplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class ModStructureFeature extends Feature<DefaultFeatureConfig> {
    public enum StructureStyle {
        SANCTUARY_SHRINE,
        WATCHTOWER,
        UNDERGROUND_VAULT,
        BOSS_ALTAR_ARENA,
        ORE_METEOR_CRATER,
        ANCIENT_OBELISK,
        FLOATING_CITADEL,
        CATACOMB_CRYPT
    }

    private final StructureStyle style;
    private final String lootSlug;
    private final Supplier<Block> oreSupplier;
    private final Supplier<Block> altarSupplier;
    private final boolean isNether;
    private final boolean isEnd;

    public ModStructureFeature(
            StructureStyle style,
            String lootSlug,
            Supplier<Block> oreSupplier,
            Supplier<Block> altarSupplier,
            boolean isNether,
            boolean isEnd
    ) {
        super(DefaultFeatureConfig.CODEC);
        this.style = style;
        this.lootSlug = lootSlug;
        this.oreSupplier = oreSupplier;
        this.altarSupplier = altarSupplier;
        this.isNether = isNether;
        this.isEnd = isEnd;
    }

    private void put(StructureWorldAccess world, BlockPos pos, BlockState state) {
        if (pos.getY() > world.getBottomY() + 1 && pos.getY() < world.getTopY() - 2) {
            world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
        }
    }

    private void putChest(StructureWorldAccess world, BlockPos pos, Random random) {
        if (pos.getY() <= world.getBottomY() + 1 || pos.getY() >= world.getTopY() - 2) {
            return;
        }
        world.setBlockState(pos, Blocks.CHEST.getDefaultState(), Block.NOTIFY_LISTENERS);
        BlockEntity be = world.getBlockEntity(pos);
        if (be instanceof ChestBlockEntity chest) {
            chest.setLootTable(new Identifier(EternalThresholdMod.MOD_ID, "chests/" + this.lootSlug), random.nextLong());
        }
    }

    private BlockState primaryWall() {
        if (this.isNether) return ModBlocks.CHARRED_BASALT_BRICKS.getDefaultState();
        if (this.isEnd) return Blocks.END_STONE_BRICKS.getDefaultState();
        return Blocks.STONE_BRICKS.getDefaultState();
    }

    private BlockState accentBlock() {
        if (this.isNether) return ModBlocks.INFERNAL_SEAL_BLOCK.getDefaultState();
        if (this.isEnd) return ModBlocks.QUANTUM_ALLOY_FRAME.getDefaultState();
        return ModBlocks.RUNIC_MOSS_STONE.getDefaultState();
    }

    private BlockState lampBlock() {
        return this.isNether ? Blocks.SOUL_LANTERN.getDefaultState() : Blocks.SEA_LANTERN.getDefaultState();
    }

    private void buildShrine(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState wall = primaryWall();
        BlockState acc = accentBlock();
        BlockState glass = ModBlocks.VOID_GLASS_BLOCK.getDefaultState();

        for (int x = -4; x <= 4; x++) {
            for (int z = -4; z <= 4; z++) {
                put(world, base.add(x, -1, z), Math.abs(x) == 4 || Math.abs(z) == 4 ? acc : wall);
                for (int y = 0; y <= 5; y++) {
                    put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                }
            }
        }
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                put(world, base.add(x, 0, z), acc);
            }
        }
        int[] cs = {-3, 3};
        for (int cx : cs) {
            for (int cz : cs) {
                for (int y = 0; y <= 4; y++) {
                    put(world, base.add(cx, y, cz), wall);
                }
                put(world, base.add(cx, 5, cz), lampBlock());
            }
        }
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (Math.abs(x) == 3 || Math.abs(z) == 3) {
                    put(world, base.add(x, 4, z), acc);
                } else {
                    put(world, base.add(x, 5, z), glass);
                }
            }
        }
        put(world, base.add(1, 0, 1), ore);
        put(world, base.add(-1, 0, -1), ore);
        put(world, base.add(1, -1, -1), ore);
        putChest(world, base.add(0, 1, 0), random);
    }

    private void buildWatchtower(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState wall = primaryWall();
        BlockState acc = accentBlock();
        BlockState glass = ModBlocks.VOID_GLASS_BLOCK.getDefaultState();
        int height = 12;

        for (int x = -4; x <= 4; x++) {
            for (int z = -4; z <= 4; z++) {
                put(world, base.add(x, -1, z), wall);
            }
        }
        for (int y = 0; y <= height; y++) {
            boolean floorLevel = y == 0 || y == 4 || y == 8 || y == height;
            for (int x = -3; x <= 3; x++) {
                for (int z = -3; z <= 3; z++) {
                    boolean edge = Math.abs(x) == 3 || Math.abs(z) == 3;
                    if (edge) {
                        boolean door = y <= 2 && z == 3 && x == 0;
                        boolean window = (y == 2 || y == 6 || y == 10) && (x == 0 || z == 0);
                        if (door) {
                            put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                        } else if (window) {
                            put(world, base.add(x, y, z), glass);
                        } else {
                            put(world, base.add(x, y, z), (y % 4 == 0) ? acc : wall);
                        }
                    } else {
                        put(world, base.add(x, y, z), floorLevel ? wall : Blocks.AIR.getDefaultState());
                    }
                }
            }
        }
        for (int x = -3; x <= 3; x += 2) {
            put(world, base.add(x, height + 1, -3), acc);
            put(world, base.add(x, height + 1, 3), acc);
        }
        put(world, base.add(0, height + 1, 0), ModBlocks.ETERNAL_WAYPOINT.getDefaultState());
        put(world, base.add(-2, 1, -2), ore);
        put(world, base.add(2, 5, -2), ore);
        putChest(world, base.add(0, 9, 0), random);
    }

    private void buildVault(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState wall = this.isNether ? ModBlocks.CHARRED_BASALT_BRICKS.getDefaultState() : Blocks.DEEPSLATE_BRICKS.getDefaultState();
        BlockState acc = this.isNether ? ModBlocks.INFERNAL_SEAL_BLOCK.getDefaultState() : Blocks.POLISHED_DEEPSLATE.getDefaultState();

        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                for (int y = -1; y <= 5; y++) {
                    boolean shell = Math.abs(x) == 5 || Math.abs(z) == 5 || y == -1 || y == 5;
                    if (shell) {
                        boolean corner = Math.abs(x) == 5 && Math.abs(z) == 5;
                        put(world, base.add(x, y, z), corner ? acc : wall);
                    } else {
                        put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                    }
                }
            }
        }
        for (int i = -2; i <= 2; i += 4) {
            put(world, base.add(i, 4, i), lampBlock());
            put(world, base.add(i, 4, -i), lampBlock());
            put(world, base.add(i, 0, 4), ore);
            put(world, base.add(i, 0, -4), ore);
        }
        for (int x = -1; x <= 1; x++) {
            put(world, base.add(x, 0, 5), Blocks.IRON_BARS.getDefaultState());
            put(world, base.add(x, 1, 5), Blocks.IRON_BARS.getDefaultState());
        }
        put(world, base.add(0, 0, 0), acc);
        put(world, base.add(1, 0, 0), ore);
        put(world, base.add(-1, 0, 0), ore);
        putChest(world, base.add(0, 1, 0), random);
    }

    private void buildBossArena(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState floor = this.isEnd ? Blocks.QUARTZ_BLOCK.getDefaultState() : Blocks.POLISHED_BLACKSTONE_BRICKS.getDefaultState();
        BlockState rim = this.isEnd ? ModBlocks.MIRROR_PORTAL_FRAME.getDefaultState() : ModBlocks.CARVED_BEDROCK_FRAME.getDefaultState();

        for (int x = -6; x <= 6; x++) {
            for (int z = -6; z <= 6; z++) {
                int d2 = x * x + z * z;
                if (d2 <= 36) {
                    put(world, base.add(x, -1, z), d2 >= 25 ? rim : floor);
                    for (int y = 0; y <= 6; y++) {
                        put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                    }
                    if (d2 >= 28 && (Math.abs(x) == 4 || Math.abs(z) == 4)) {
                        put(world, base.add(x, 0, z), rim);
                    }
                }
            }
        }
        int[][] corners = {{-4, -4}, {4, -4}, {-4, 4}, {4, 4}};
        for (int[] c : corners) {
            for (int y = 0; y <= 3; y++) {
                put(world, base.add(c[0], y, c[1]), rim);
            }
            put(world, base.add(c[0], 4, c[1]), lampBlock());
            put(world, base.add(c[0], -1, c[1]), ore);
        }
        Block altarBlock = this.altarSupplier != null ? this.altarSupplier.get() : ModBlocks.BONE_ALTAR;
        put(world, base.add(0, 0, 0), altarBlock.getDefaultState());
        put(world, base.add(2, -1, 0), ore);
        put(world, base.add(-2, -1, 0), ore);
        putChest(world, base.add(0, 0, -4), random);
    }

    private void buildMeteorCrater(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                int d2 = x * x + z * z;
                if (d2 <= 25) {
                    if (d2 <= 4) {
                        put(world, base.add(x, -2, z), ore);
                        put(world, base.add(x, -1, z), random.nextInt(2) == 0 ? ore : Blocks.MAGMA_BLOCK.getDefaultState());
                        put(world, base.add(x, 0, z), Blocks.AIR.getDefaultState());
                    } else if (d2 <= 14) {
                        put(world, base.add(x, -1, z), random.nextInt(3) == 0 ? Blocks.CRYING_OBSIDIAN.getDefaultState() : Blocks.OBSIDIAN.getDefaultState());
                        put(world, base.add(x, 0, z), Blocks.AIR.getDefaultState());
                    } else if (random.nextInt(3) == 0) {
                        put(world, base.add(x, 0, z), Blocks.BLACKSTONE.getDefaultState());
                    }
                }
            }
        }
        put(world, base.add(0, 0, 0), ore);
        putChest(world, base.add(2, 0, 1), random);
    }

    private void buildObelisk(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState stone = this.isEnd ? Blocks.QUARTZ_PILLAR.getDefaultState() : Blocks.OBSIDIAN.getDefaultState();
        BlockState acc = ModBlocks.CELESTIAL_SEAL_BLOCK.getDefaultState();

        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                put(world, base.add(x, -1, z), (Math.abs(x) == 3 || Math.abs(z) == 3) ? accentBlock() : primaryWall());
            }
        }
        for (int y = 0; y <= 10; y++) {
            int rad = y <= 2 ? 1 : 0;
            for (int x = -rad; x <= rad; x++) {
                for (int z = -rad; z <= rad; z++) {
                    put(world, base.add(x, y, z), (y == 5 || y == 9) ? acc : stone);
                }
            }
        }
        put(world, base.add(0, 11, 0), ModBlocks.ETERNAL_WAYPOINT.getDefaultState());
        put(world, base.add(2, 0, 2), ore);
        put(world, base.add(-2, 0, -2), ore);
        putChest(world, base.add(2, 0, -2), random);
    }

    private void buildFloatingCitadel(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState floor = Blocks.END_STONE_BRICKS.getDefaultState();
        BlockState trim = ModBlocks.QUANTUM_ALLOY_FRAME.getDefaultState();
        BlockState glass = ModBlocks.VOID_GLASS_BLOCK.getDefaultState();

        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                int d2 = x * x + z * z;
                if (d2 <= 28) {
                    put(world, base.add(x, 0, z), d2 >= 18 ? trim : floor);
                    if (d2 <= 9) {
                        put(world, base.add(x, -1, z), d2 <= 2 ? ore : Blocks.PURPUR_BLOCK.getDefaultState());
                    }
                    for (int y = 1; y <= 6; y++) {
                        put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                    }
                }
            }
        }
        int[] cs = {-3, 3};
        for (int cx : cs) {
            for (int cz : cs) {
                for (int y = 1; y <= 5; y++) {
                    put(world, base.add(cx, y, cz), Blocks.PURPUR_PILLAR.getDefaultState());
                }
                put(world, base.add(cx, 6, cz), Blocks.SEA_LANTERN.getDefaultState());
                put(world, base.add(cx, -1, cz), Blocks.CHAIN.getDefaultState());
                put(world, base.add(cx, -2, cz), Blocks.CHAIN.getDefaultState());
            }
        }
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                put(world, base.add(x, 6, z), glass);
            }
        }
        put(world, base.add(0, 7, 0), ModBlocks.ETERNAL_WAYPOINT.getDefaultState());
        put(world, base.add(1, 0, 1), ore);
        putChest(world, base.add(0, 1, 0), random);
    }

    private void buildCatacomb(StructureWorldAccess world, BlockPos base, Random random, BlockState ore) {
        BlockState wall = Blocks.RED_NETHER_BRICKS.getDefaultState();
        BlockState bone = Blocks.BONE_BLOCK.getDefaultState();

        for (int x = -4; x <= 4; x++) {
            for (int z = -6; z <= 6; z++) {
                for (int y = -1; y <= 4; y++) {
                    boolean isWall = Math.abs(x) == 4 || Math.abs(z) == 6 || y == -1 || y == 4;
                    if (isWall) {
                        boolean rib = (z % 3 == 0) && (Math.abs(x) == 4 || y == 4);
                        put(world, base.add(x, y, z), rib ? bone : wall);
                    } else {
                        put(world, base.add(x, y, z), Blocks.AIR.getDefaultState());
                    }
                }
            }
        }
        for (int z = -3; z <= 3; z += 3) {
            put(world, base.add(-3, 0, z), Blocks.SOUL_LANTERN.getDefaultState());
            put(world, base.add(3, 0, z), Blocks.SOUL_LANTERN.getDefaultState());
            put(world, base.add(-3, -1, z), ore);
            put(world, base.add(3, -1, z), ore);
        }
        put(world, base.add(0, 0, -4), ore);
        putChest(world, base.add(0, 0, -5), random);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        BlockState ore = this.oreSupplier.get().getDefaultState();

        BlockPos anchor = origin;
        if (this.isEnd) {
            int ey = Math.max(58, Math.min(92, origin.getY()));
            anchor = new BlockPos(origin.getX(), ey, origin.getZ());
        } else if (this.isNether) {
            int ny = Math.max(32, Math.min(88, origin.getY()));
            anchor = new BlockPos(origin.getX(), ny, origin.getZ());
        } else if (this.style != StructureStyle.UNDERGROUND_VAULT && this.style != StructureStyle.CATACOMB_CRYPT) {
            if (origin.getY() < world.getBottomY() + 8 || world.getBlockState(origin.down()).isAir()) {
                return false;
            }
        }

        switch (this.style) {
            case SANCTUARY_SHRINE:
                buildShrine(world, anchor, random, ore);
                break;
            case WATCHTOWER:
                buildWatchtower(world, anchor, random, ore);
                break;
            case UNDERGROUND_VAULT:
                buildVault(world, anchor, random, ore);
                break;
            case BOSS_ALTAR_ARENA:
                buildBossArena(world, anchor, random, ore);
                break;
            case ORE_METEOR_CRATER:
                buildMeteorCrater(world, anchor, random, ore);
                break;
            case ANCIENT_OBELISK:
                buildObelisk(world, anchor, random, ore);
                break;
            case FLOATING_CITADEL:
                buildFloatingCitadel(world, anchor, random, ore);
                break;
            case CATACOMB_CRYPT:
                buildCatacomb(world, anchor, random, ore);
                break;
        }
        return true;
    }
}
