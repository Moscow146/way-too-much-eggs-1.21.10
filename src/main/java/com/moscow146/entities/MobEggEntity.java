package com.moscow146.entities;

import net.minecraft.block.Block;
import net.minecraft.entity.*;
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

import java.util.Random;

public class MobEggEntity extends BaseEggEntity {
    public MobEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public MobEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public MobEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        if (this.random.nextInt(8) == 0) {
            int count = this.random.nextInt(32) == 0 ? 4 : 1 ;

            for(int j = 0; j < count; ++j) {
                EntityType<?> randomEntity = Registries.ENTITY_TYPE.get(new Random().nextInt(Registries.ENTITY_TYPE.size()));

                Entity entity = randomEntity.create(world, SpawnReason.SPAWN_ITEM_USE);

                if (entity != null) {
                    entity.setPosition(this.getX(), this.getY(), this.getZ());
                    world.spawnEntity(entity);
                }
            }
        }
    }
}
