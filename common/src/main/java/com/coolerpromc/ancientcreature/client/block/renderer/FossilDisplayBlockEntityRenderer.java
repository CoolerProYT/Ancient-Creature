package com.coolerpromc.ancientcreature.client.block.renderer;

import com.coolerpromc.ancientcreature.block.custom.FossilDisplayBlock;
import com.coolerpromc.ancientcreature.block.entity.custom.FossilDisplayBlockEntity;
import com.coolerpromc.ancientcreature.client.block.state.FossilDisplayRenderState;
import com.coolerpromc.ancientcreature.client.entity.model.block.FossilSkeletonModel;
import com.coolerpromc.ancientcreature.client.model.bedrock.BedrockGeometry;
import com.coolerpromc.ancientcreature.client.model.bedrock.BedrockGeometryManager;
import com.coolerpromc.ancientcreature.client.species.ClientSpeciesManager;
import com.coolerpromc.ancientcreature.client.species.SpeciesAppearance;
import com.coolerpromc.ancientcreature.entity.Species;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.WeakHashMap;

public class FossilDisplayBlockEntityRenderer implements BlockEntityRenderer<FossilDisplayBlockEntity, FossilDisplayRenderState> {
    private static final String SKELETON = "skeleton";
    private static final String DEFAULT = "default";
    private static final int BONE_TINT = 0xFFE2D3B0;
    private static final Map<BedrockGeometry, FossilSkeletonModel> MODELS = new WeakHashMap<>();

    public FossilDisplayBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public FossilDisplayRenderState createRenderState() {
        return new FossilDisplayRenderState();
    }

    @Override
    public void extractRenderState(FossilDisplayBlockEntity display, FossilDisplayRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(display, state, partialTicks, cameraPosition, breakProgress);
        state.model = null;
        state.facing = display.getBlockState().getValue(FossilDisplayBlock.FACING);
        state.sections.clear();
        for (FossilDisplayBlockEntity.Section section : FossilDisplayBlockEntity.Section.values()) {
            if (display.has(section)) {
                state.sections.add(section);
            }
        }
        Species species = display.getSpecies();
        SpeciesAppearance appearance = species == null ? null : ClientSpeciesManager.INSTANCE.appearance(species.id());
        if (appearance == null) {
            return;
        }
        String look = appearance.entity().geometry().containsKey(SKELETON) && appearance.entity().textures().containsKey(SKELETON) ? SKELETON : DEFAULT;
        String reference = appearance.entity().geometry().get(look);
        BedrockGeometry geometry = reference == null ? null : BedrockGeometryManager.INSTANCE.getGeometry(reference);
        state.texture = appearance.entity().textures().get(look);
        if (geometry == null || state.texture == null) {
            return;
        }
        state.tint = look.equals(SKELETON) ? -1 : BONE_TINT;
        state.scale = display.scale() * appearance.settings().renderScale();
        state.model = MODELS.computeIfAbsent(geometry, FossilSkeletonModel::bake);
    }

    @Override
    public void submit(FossilDisplayRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.model == null || state.texture == null) {
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5, FossilDisplayBlock.TOP, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - state.facing.toYRot()));
        poseStack.scale(-state.scale, -state.scale, state.scale);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        collector.submitModel(state.model, state, poseStack, RenderTypes.entityCutout(state.texture), state.lightCoords, OverlayTexture.NO_OVERLAY, state.tint, null, 0, null);
        poseStack.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }

    @Override
    public int getViewDistance() {
        return 128;
    }

    public AABB getRenderBoundingBox(FossilDisplayBlockEntity display) {
        return new AABB(display.getBlockPos()).inflate(12.0 * display.scale() + 1.0);
    }
}
