package com.moscow146.entities;

import com.moscow146.registries.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BulletEggEntity extends ThrownItemEntity {
    public BulletEggEntity(EntityType<? extends ThrownItemEntity> type, World world) {
        super(type, world);
    }

    public BulletEggEntity(World world, LivingEntity owner, ItemStack stack) {
        super(ModEntities.BULLET_EGG, owner, world, stack);
    }

    public BulletEggEntity(World world, double x, double y, double z, ItemStack stack) {
        super(ModEntities.BULLET_EGG, x, y, z, world, stack);
    }

    @Override
    protected double getGravity() {
        return 0.0;
    }

    // same as damage egg btw
    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity target = entityHitResult.getEntity();

        World world = this.getEntityWorld();
        if (world instanceof ServerWorld serverWorld) {
            target.damage(
                    serverWorld,
                    this.getDamageSources().thrown(this, this.getOwner()),
                    0.5F
            );
        }

        if (target instanceof LivingEntity living) {
            living.takeKnockback(0.5, this.getX() - target.getX(), this.getZ() - target.getZ());
        }
    }

    @Override
    protected void onCollision(HitResult result) {
       super.onCollision(result);
       if (this.getEntityWorld() instanceof ServerWorld) {
           this.getEntityWorld().sendEntityStatus(this, (byte) 3);
           this.discard();
       }
    }

    @Override
    protected Item getDefaultItem() {
        return Items.EGG;
    }
}
