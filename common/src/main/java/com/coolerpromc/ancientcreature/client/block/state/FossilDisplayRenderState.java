package com.coolerpromc.ancientcreature.client.block.state;

import com.coolerpromc.ancientcreature.block.entity.custom.FossilDisplayBlockEntity;
import com.coolerpromc.ancientcreature.client.entity.model.block.FossilSkeletonModel;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;
import java.util.Set;

public class FossilDisplayRenderState extends BlockEntityRenderState {
    public @Nullable FossilSkeletonModel model;
    public @Nullable Identifier texture;
    public int tint = -1;
    public float scale = 1.0F;
    public Direction facing = Direction.NORTH;
    public Set<FossilDisplayBlockEntity.Section> sections = EnumSet.noneOf(FossilDisplayBlockEntity.Section.class);
}
