package com.moscow146.entities;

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
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

import java.util.Objects;

public class ExplosiveEggEntity extends BaseEggEntity {
    private static final EntityDimensions EMPTY_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F);

    public ExplosiveEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public ExplosiveEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public ExplosiveEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        int count = this.random.nextInt(32) == 0 ? 4 : 1;

        for(int j = 0; j < count; ++j) {
            world.createExplosion(this, this.getX(), this.getY(), this.getZ(), 2.0f, World.ExplosionSourceType.MOB);
        }
    }
}
