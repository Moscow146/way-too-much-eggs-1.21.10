package com.moscow146.entities;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Fertilizable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class TreeEggEntity extends BaseEggEntity {
    private static final List<Block> SAPLINGS = List.of(
            Blocks.OAK_SAPLING,
            Blocks.SPRUCE_SAPLING,
            Blocks.BIRCH_SAPLING,
            Blocks.JUNGLE_SAPLING,
            Blocks.ACACIA_SAPLING,
            Blocks.DARK_OAK_SAPLING,
            Blocks.CHERRY_SAPLING,
            Blocks.CRIMSON_FUNGUS,
            Blocks.WARPED_FUNGUS
    );


    public TreeEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public TreeEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public TreeEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        BlockPos pos = new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ());

        BlockPos plantPos = findPlantablePos(world, pos);
        if (plantPos == null) return;

        Block sapling = SAPLINGS.get(this.random.nextInt(SAPLINGS.size()));
        BlockState saplingState = sapling.getDefaultState();

        if (!saplingState.canPlaceAt(world, plantPos)) return;
        world.setBlockState(plantPos, saplingState);

        int boosts = this.random.nextInt(3);
        for (int i = 0; i < boosts; i++) {
            BlockState state = world.getBlockState(plantPos);

            if (!(state.getBlock() instanceof Fertilizable fertilizable)) break; // already a tree
            if (!fertilizable.isFertilizable(world, plantPos, state)) break;

            fertilizable.grow(world, world.random, plantPos, state);
        }
    }

    private BlockPos findPlantablePos(ServerWorld world, BlockPos start) {
        for (int dy = 1; dy >= -2; dy--) {
            BlockPos pos = start.add(0, dy, 0);
            if (world.getBlockState(pos).isAir() && isValidGround(world, pos.down())) {
                return pos;
            }
        }
        return null;
    }

    private boolean isValidGround(ServerWorld world, BlockPos pos) {
        Block block = world.getBlockState(pos).getBlock();
        return block == Blocks.GRASS_BLOCK || block == Blocks.DIRT ||
                block == Blocks.PODZOL || block == Blocks.COARSE_DIRT ||
                block == Blocks.ROOTED_DIRT || block == Blocks.MOSS_BLOCK ||
                block == Blocks.CRIMSON_NYLIUM || block == Blocks.WARPED_NYLIUM;
    }

}
