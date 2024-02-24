package it.bitrule.factions.chorpi.object;

import cn.nukkit.item.Item;
import cn.nukkit.nbt.NBTIO;
import cn.nukkit.nbt.tag.CompoundTag;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import javax.annotation.Nullable;
import java.io.IOException;
import java.util.Base64;

@RequiredArgsConstructor @Data
public final class RollbackItem {

    private final int id;
    private final int meta;
    private final int count;
    private final int slot;

    private final @Nullable String customName;
    private final @Nullable String[] lore;

    private final @Nullable String nbt;

    /**
     * Convert the item to a RollbackItem
     * @param item The item to convert
     * @param inventorySlot The slot of the item in the inventory
     * @return The RollbackItem representation of the item
     */
    public static @NonNull RollbackItem write(@NonNull Item item, int inventorySlot) throws IOException {
        CompoundTag compoundTag = item.getNamedTag();
        return new RollbackItem(
                item.getId(),
                item.getDamage(),
                item.getCount(),
                inventorySlot,
                item.hasCustomName() ? item.getCustomName() : null,
                item.getLore(),
                compoundTag != null ? Base64.getEncoder().encodeToString(NBTIO.write(compoundTag)) : null
        );
    }

    /**
     * Convert the RollbackItem to an Item
     * @return The Item representation of the RollbackItem
     */
    public @NonNull Item read() throws IOException {
        Item item = Item.get(this.id, this.meta, this.count);
        if (this.customName != null) item.setCustomName(this.customName);

        if (this.lore != null) item.setLore(this.lore);

        if (this.nbt != null) item.setNamedTag(NBTIO.read(Base64.getDecoder().decode(this.nbt)));

        return item;
    }
}