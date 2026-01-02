package com.moscow146.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class BaseEggItem extends Item implements ProjectileItem {
    private final ProjectileFactory projectileFactory;

    @FunctionalInterface
    public interface ProjectileFactory {
        ProjectileEntity create(World world, double x, double y, double z, ItemStack stack);
    }

    public BaseEggItem(Item.Settings settings, ProjectileFactory factory) {
        super(settings);
        this.projectileFactory = factory;
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        world.playSound(null,
                user.getX(), user.getY(), user.getZ(),
                SoundEvents.ENTITY_EGG_THROW,
                SoundCategory.PLAYERS,
                0.5F,
                0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F)
        );

        if (world instanceof ServerWorld serverWorld) {
            ProjectileEntity projectile = projectileFactory.create(
                    world,
                    user.getX(),
                    user.getEyeY(),
                    user.getZ(),
                    itemStack
            );

            projectile.setOwner(user);
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.5F, 1.0F);

            serverWorld.spawnEntity(projectile);
        }

        user.incrementStat(Stats.USED.getOrCreateStat(this));
        itemStack.decrementUnlessCreative(1, user);
        return  ActionResult.SUCCESS;
    }

    @Override
    public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
        return projectileFactory.create(world, pos.getX(), pos.getY(), pos.getZ(), stack);
    }
}