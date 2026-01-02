package com.moscow146.entities;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class ShulkerEggEntity extends BaseEggEntity  {
    public ShulkerEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public ShulkerEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public ShulkerEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        AreaEffectCloudEntity cloud = new AreaEffectCloudEntity(world, this.getX(), this.getY(), this.getZ());

        cloud.setOwner(this.getOwner() instanceof LivingEntity living ? living : null);
        cloud.setRadius(3.0F);
        cloud.setRadiusOnUse(-0.5F);
        cloud.setWaitTime(10);
        cloud.setDuration(600);
        cloud.setRadiusGrowth(-cloud.getRadius() / (float) cloud.getDuration());
        cloud.addEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 100, 1));

        world.spawnEntity(cloud);
    }
}
