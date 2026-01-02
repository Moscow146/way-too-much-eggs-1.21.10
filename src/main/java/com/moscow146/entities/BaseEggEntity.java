package com.moscow146.entities;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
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

public abstract class BaseEggEntity extends ThrownItemEntity {

    public BaseEggEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
        super(entityType, world);
    }

    public BaseEggEntity(World world, LivingEntity owner, ItemStack stack) {
        super(EntityType.EGG, owner, world, stack);
    }

    public BaseEggEntity(World world, double x, double y, double z, ItemStack stack) {
        super(EntityType.EGG, x, y, z, world, stack);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 3) {
            for (int i = 0; i < 8; i ++) {
                this.getEntityWorld().addParticleClient(
                        new ItemStackParticleEffect(ParticleTypes.ITEM, this.getStack()),
                        this.getX(), this.getY(), this.getZ(),
                        (this.random.nextFloat() - 0.5F) * 0.08,
                        (this.random.nextFloat() - 0.5F) * 0.08,
                        (this.random.nextFloat() - 0.5F) * 0.08
                );
            }
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);

        World world = this.getEntityWorld();
        if (world instanceof ServerWorld serverWorld) {
            entityHitResult.getEntity().damage(
                    serverWorld,
                    this.getDamageSources().thrown(this, this.getOwner()),
                    getEntityDamage()
            );
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        World world = this.getEntityWorld();
        if (world instanceof ServerWorld serverWorld) {
            onServerCollision(serverWorld, hitResult);
            world.sendEntityStatus(this, (byte) 3);
            this.discard();
        }
    }

    protected float getEntityDamage() {
        return 0.0F;
    }

    protected abstract void onServerCollision(ServerWorld world, HitResult hitResult);

    @Override
    protected Item getDefaultItem() {
        return Items.EGG;
    }
}
