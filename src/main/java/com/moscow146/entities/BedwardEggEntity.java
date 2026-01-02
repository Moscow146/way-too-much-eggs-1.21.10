package com.moscow146.entities;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class BedwardEggEntity extends BaseEggEntity {

    private int bridgeY = Integer.MIN_VALUE;
    private int timeLived = 0;

    private static final int MAX_TIME = 40;
    private static final int PLACE_DELAY = 5;
    private static final BlockState BRIDGE_BLOCK = Blocks.SANDSTONE.getDefaultState(); // for future eggs (maybe)

    private final List<BridgeMarker> markers = new ArrayList<>();

    public BedwardEggEntity(EntityType<? extends ThrownItemEntity> type, World world) { super(type, world); }

    public BedwardEggEntity(World world, LivingEntity owner, ItemStack stack) {
        super(world, owner, stack);

        if (owner != null) {
            this.bridgeY = owner.getBlockPos().getY() - 1; // to make bridge on the floor level
        }
    }

    public BedwardEggEntity(World world, double x, double y, double z, ItemStack stack) { super(world, x, y, z, stack); }

    @Override
    public void tick() {
        super.tick();

        World world = this.getEntityWorld();
        if (!(world instanceof ServerWorld serverWorld)) {
            return;
        }

        timeLived ++;

        if (timeLived >= MAX_TIME) {
            this.discard();
            return;
        }

        if (bridgeY == Integer.MIN_VALUE) {
            bridgeY = this.getBlockY() - 1;
        }

        BlockPos currentPos = this.getBlockPos();
        markers.add(new BridgeMarker(currentPos, 0));

        processMarkers(serverWorld);
    }

    private void processMarkers(ServerWorld world) {
        Iterator<BridgeMarker> iterator = markers.iterator();

        while (iterator.hasNext()) {
            BridgeMarker marker = iterator.next();
            marker.timeLived++;

            if (marker.timeLived >= PLACE_DELAY) {
                placeBridgeCross(world, marker.pos.down());
                iterator.remove();
            }
        }
    }

    private void placeBridgeCross(ServerWorld world, BlockPos center) {
        for (int x = -1; x <= 1; x ++) {
            tryPlaceBlock(world, center.add(x, 0 ,0));
        }

        for (int z = -1; z <= 1; z ++) {
            tryPlaceBlock(world, center.add(0, 0 ,z));
        }
    }

    private void tryPlaceBlock(ServerWorld world, BlockPos pos) {
        if (world.getBlockState(pos).isAir()) {
            world.setBlockState(pos, BRIDGE_BLOCK);
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        // ignore bridge blocks
        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockHit = (BlockHitResult) hitResult;
            BlockState hitState = this.getEntityWorld().getBlockState(blockHit.getBlockPos());

            if (hitState.isOf(Blocks.SANDSTONE)) {
                return;
            }
        }

        super.onCollision(hitResult);
    }

    @Override
    protected void onServerCollision(ServerWorld world, HitResult hitResult) {
       for (BridgeMarker marker : markers) {
           placeBridgeCross(world, marker.pos.down());
       }
       markers.clear();
    }

    private static class BridgeMarker {
        final BlockPos pos;
        int timeLived;

        BridgeMarker(BlockPos pos, int timeLived) {
            this.pos = pos;
            this.timeLived = timeLived;
        }
    }
}
