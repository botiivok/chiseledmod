package net.chiseled.block.entity;

import com.mojang.logging.LogUtils;
import net.chiseled.block.StoneShelfBlock;
import net.chiseled.block.entitytypes.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ListBackedContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class StoneShelfBlockEntity extends BlockEntity implements ListBackedContainer, ItemOwner {
    public static final int MAX_ITEMS = 3;
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String ALIGN_ITEMS_TO_BOTTOM_TAG = "align_items_to_bottom";
    private final NonNullList<ItemStack> items;
    private boolean alignItemsToBottom;

    public StoneShelfBlockEntity(final BlockPos worldPosition, final BlockState blockState) {
        super(ModBlockEntityTypes.STONE_SHELF, worldPosition, blockState);
        items = NonNullList.withSize(MAX_ITEMS, ItemStack.EMPTY);
    }

    protected @NullMarked void loadAdditional(final ValueInput input) {
        super.loadAdditional(input);
        items.clear();
        ContainerHelper.loadAllItems(input, items);
        alignItemsToBottom = input.getBooleanOr(ALIGN_ITEMS_TO_BOTTOM_TAG, false);
    }

    protected @NullMarked void saveAdditional(final ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, items, true);
        output.putBoolean(ALIGN_ITEMS_TO_BOTTOM_TAG, alignItemsToBottom);
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public @NullMarked CompoundTag getUpdateTag(final HolderLookup.Provider registries) {
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(problemPath(), LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, registries);
            ContainerHelper.saveAllItems(output, items, true);
            output.putBoolean(ALIGN_ITEMS_TO_BOTTOM_TAG, alignItemsToBottom);
            return output.buildResult();
        }
    }

    public @NullMarked NonNullList<ItemStack> getItems() {
        return items;
    }

    public @NullMarked boolean stillValid(final Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    public ItemStack swapItemNoUpdate(final int slot, final ItemStack heldItemStack) {
        ItemStack retrievedItem = removeItemNoUpdate(slot);
        setItemNoUpdate(slot, heldItemStack);
        return retrievedItem;
    }

    public void setChanged(final Holder.@Nullable Reference<GameEvent> event) {
        super.setChanged();
        if (level == null) { return; }
        if (event != null) {
            level.gameEvent(event, worldPosition, Context.of(getBlockState()));
        }

        assert getLevel() != null;
        getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), MAX_ITEMS);
    }

    public void setChanged() {
        setChanged(GameEvent.BLOCK_ACTIVATE);
    }

    protected @NullMarked void applyImplicitComponents(final DataComponentGetter components) {
        super.applyImplicitComponents(components);
        components.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(items);
    }

    protected @NullMarked void collectImplicitComponents(final DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(items));
    }

    public @Nullable Level level() {
        return level;
    }

    public @NullMarked Vec3 position() {
        return Vec3.atCenterOf(getBlockPos());
    }

    public float getVisualRotationYInDegrees() {
        return (getBlockState().getValue(StoneShelfBlock.FACING)).getOpposite().toYRot();
    }

    public boolean getAlignItemsToBottom() {
        return alignItemsToBottom;
    }
}
