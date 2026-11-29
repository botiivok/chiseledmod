package net.chiseled.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import it.unimi.dsi.fastutil.HashCommon;
import net.chiseled.block.StoneShelfBlock;
import net.chiseled.block.entity.StoneShelfBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.ShelfRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

public class StoneShelfRenderer implements BlockEntityRenderer<StoneShelfBlockEntity, ShelfRenderState> {
    private static final float ITEM_SIZE = 0.25f;
    private static final float ALIGN_ITEMS_TO_BOTTOM = -0.25f;
    private final ItemModelResolver itemModelResolver;

    public StoneShelfRenderer(final BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
    }

    public @NullMarked ShelfRenderState createRenderState() {
        return new ShelfRenderState();
    }

    public @NullMarked void extractRenderState(final StoneShelfBlockEntity blockEntity, final ShelfRenderState state, final float partialTicks, final Vec3 cameraPosition, final ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.alignToBottom = blockEntity.getAlignItemsToBottom();
        state.facing = blockEntity.getBlockState().getValue(StoneShelfBlock.FACING);
        NonNullList<ItemStack> items = blockEntity.getItems();
        int seed = HashCommon.long2int(blockEntity.getBlockPos().asLong());

        for(int slot = 0; slot < items.size(); ++slot) {
            ItemStack itemStack = items.get(slot);
            if (!itemStack.isEmpty()) {
                ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
                this.itemModelResolver.updateForTopItem(itemStackRenderState, itemStack, ItemDisplayContext.ON_SHELF, blockEntity.level(), blockEntity, seed + slot);
                state.items[slot] = itemStackRenderState;
            }
        }

    }

    public @NullMarked void submit(final ShelfRenderState state, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final CameraRenderState camera) {
        float yRot = state.facing.getAxis().isHorizontal() ? -state.facing.toYRot() : 180;

        for(int slot = 0; slot < state.items.length; ++slot) {
            ItemStackRenderState itemStackRenderState = state.items[slot];
            if (itemStackRenderState != null) {
                submitItem(state, itemStackRenderState, poseStack, submitNodeCollector, slot, yRot);
            }
        }

    }

    private static void submitItem(final ShelfRenderState state, final ItemStackRenderState itemStackRenderState, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int slot, final float yRot) {
        float itemSlotOffsetX = (float)(slot - 1) * 0.3125f;
        poseStack.pushPose();
        poseStack.translate(2*ITEM_SIZE, 2*ITEM_SIZE, 2*ITEM_SIZE);
        poseStack.rotateDegrees(Axis.YP, yRot);
        poseStack.translate(itemSlotOffsetX, state.alignToBottom ? ALIGN_ITEMS_TO_BOTTOM : 0, ALIGN_ITEMS_TO_BOTTOM);
        poseStack.scale(ITEM_SIZE, ITEM_SIZE, ITEM_SIZE);
        AABB box = itemStackRenderState.getModelBoundingBox();
        double offsetY = -box.minY;
        if (!state.alignToBottom) {
            offsetY += -(box.maxY - box.minY) / 2;
        }

        poseStack.translate(0, offsetY, 0);
        itemStackRenderState.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }
}
