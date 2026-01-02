package com.moscow146.entities;

import net.minecraft.entity.*;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class DiamondEggEntity extends BaseEggEntity {
    public DiamondEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public DiamondEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public DiamondEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        if (this.random.nextInt(8) == 0) {
            int count = this.random.nextInt(32) == 0 ? 4 : 1;

            for(int j = 0; j < count; ++j) {
                ItemEntity itemEntity = new ItemEntity(
                        world,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        new ItemStack(Items.DIAMOND)
                );

                world.spawnEntity(itemEntity);
            }
        }
    }
}
