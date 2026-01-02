package com.moscow146.entities;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;


public class WaterEggEntity extends BaseEggEntity {
    public WaterEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public WaterEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public WaterEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        BlockPos pos = new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ());

        if (world.getBlockState(pos).isReplaceable()) {
            world.setBlockState(pos, Blocks.WATER.getDefaultState());
        }
    }
}
