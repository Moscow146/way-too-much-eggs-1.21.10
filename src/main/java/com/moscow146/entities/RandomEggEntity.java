package com.moscow146.entities;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Objects;
import java.util.Random;

public class RandomEggEntity extends BaseEggEntity {

    public RandomEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public RandomEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public RandomEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        if (this.random.nextInt(8) == 0) {
            for(int j = 0; j < 1; ++j) {
                Block randomBlock = Registries.BLOCK.get(new Random().nextInt(Registries.BLOCK.size()));

                world.setBlockState(
                        new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ()),
                        randomBlock.getDefaultState(),
                        3
                );
            }
        }
    }
}
