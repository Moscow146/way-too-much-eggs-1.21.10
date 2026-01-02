package com.moscow146.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class DamageEggEntity extends BaseEggEntity {
    public DamageEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public DamageEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public DamageEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected float getEntityDamage() {
        return 0.5F;
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity target = entityHitResult.getEntity();
        if (target instanceof LivingEntity living) {
            living.takeKnockback(0.5, this.getX() - target.getX(), this.getZ() - target.getZ());
        }
    }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        // Nothing
    }
}
