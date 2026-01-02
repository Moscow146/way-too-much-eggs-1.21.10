package com.moscow146.entities;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class BeeEggEntity extends BaseEggEntity {
    private static final int RADIUS  = 24;
    private static final int ANGER_TIME = 600;

    public BeeEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public BeeEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public BeeEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);

        if (!(this.getEntityWorld() instanceof  ServerWorld world)) return;
        if (!(entityHitResult.getEntity() instanceof LivingEntity target)) return;

        Box box = Box.of(this.getEntityPos(), RADIUS * 2, RADIUS * 2, RADIUS * 2);
        List<BeeEntity> bees = world.getEntitiesByClass(BeeEntity.class, box, BeeEntity::isAlive);

        for (BeeEntity bee : bees) {
            bee.setAngryAt(target.getUuid());
            bee.setAngerTime(ANGER_TIME);
            bee.setTarget(target);
        }
    }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        // nothing
    }

    @Override
    protected Item getDefaultItem() {
        return Items.HONEYCOMB;
    }
}
