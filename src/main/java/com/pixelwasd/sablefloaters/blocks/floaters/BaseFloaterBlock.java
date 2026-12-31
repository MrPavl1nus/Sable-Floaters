package com.pixelwasd.sablefloaters.blocks.floaters;

import java.util.function.Supplier;

import com.pixelwasd.sablefloaters.blocks.entities.BaseFloaterBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BaseFloaterBlock extends Block implements EntityBlock {
    private final float BUOYANCY;
    private final float MAX_LOAD;
    private final Supplier<Double> forceMultiplier;

    public BaseFloaterBlock(Properties properties, float buoyancy, float maxLoad, Supplier<Double> forceMultiplier) {
        super(properties);
        BUOYANCY = buoyancy;
        MAX_LOAD = maxLoad;
        this.forceMultiplier = forceMultiplier;
    }

    public float getBuoyancy() {
        return BUOYANCY;
    }

    public double getForceMultiplier() {
        return forceMultiplier.get();
    }

    public float getMaxLoad() {
        return MAX_LOAD / 2;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BaseFloaterBlockEntity(pos, state);
    }
}
