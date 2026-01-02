package com.moscow146.entities;

import net.minecraft.block.BlockState;
import net.minecraft.block.Fertilizable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BoneMealEggEntity extends BaseEggEntity {
    public BoneMealEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public BoneMealEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public BoneMealEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        BlockPos pos = new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ());

        for (int dy = 0; dy >= -1; dy--) {
            BlockPos targetPos = pos.add(0, dy, 0);
            if (tryFertilize(world, targetPos)) {
                spawnBoneMealParticles(world, targetPos);
                return;
            }
        }
    }

    private boolean tryFertilize (ServerWorld world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);

        if (state.getBlock() instanceof Fertilizable fertilizable) {
            if (fertilizable.isFertilizable(world, pos, state)) {
                fertilizable.grow(world, world.random,pos, state);
                return true;
            }
        }
        return false;
    }

    private void spawnBoneMealParticles(ServerWorld world, BlockPos pos) {
        world.spawnParticles(
                ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                15,
                0.5, 0.5, 0.5,
                0.0
        );
    }

    @Override
    protected Item getDefaultItem() {
        return Items.BONE_MEAL; // bone meal particles
    }
}
