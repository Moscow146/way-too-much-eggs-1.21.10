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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;
import java.util.Objects;

public class EnderEggEntity extends BaseEggEntity {
    private static final int RADIUS = 16;

    public EnderEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }
    public EnderEggEntity(World world, LivingEntity owner, ItemStack stack) { super(world, owner, stack); }
    public EnderEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        if (this.random.nextInt(8) == 0) {
            int count = this.random.nextInt(32) == 0 ? 4 : 1;

            for(int j = 0; j < count; ++j) {
                Box box = Box.of( new Vec3d(this.getBlockX(), this.getBlockY(), this.getBlockZ()), RADIUS * 2, RADIUS * 2, RADIUS * 2);

                List<ChickenEntity> entities = world.getEntitiesByClass(ChickenEntity.class, box, LivingEntity::isAlive);

                for (ChickenEntity target : entities) {
                    target.teleport(this.getX(), this.getY(), this.getZ(), true);
                }
            }
        }
    }
}
