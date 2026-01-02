package com.moscow146.entities;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class MultiEggEntity extends BaseEggEntity {
    private static final EntityDimensions EMPTY_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F);

    public MultiEggEntity(EntityType<? extends ThrownItemEntity> type, World world) {super(type, world);}
    public MultiEggEntity(World world, LivingEntity owner, ItemStack stack) {super(world, owner, stack);}
    public MultiEggEntity(World world, double x, double y, double z, ItemStack stack) {super(world, x, y, z, stack);}

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
        if (this.random.nextInt(2) == 0) {
            int count = this.random.nextInt(8) == 0 ? 16 : 4;

            for (int j = 0; j < count; ++j) {
                ChickenEntity chicken = EntityType.CHICKEN.create(world,
                        SpawnReason.TRIGGERED);
                if (chicken != null) {
                    chicken.setBreedingAge(-24000);
                    chicken.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), this.getYaw(), 0.0F);

                    if (!chicken.recalculateDimensions(EMPTY_DIMENSIONS)) break;
                    world.spawnEntity(chicken);
                }
            }
        }
    }
}
