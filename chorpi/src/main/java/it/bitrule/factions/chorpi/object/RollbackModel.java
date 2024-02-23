package it.bitrule.factions.chorpi.object;

import cn.nukkit.item.Item;
import cn.nukkit.level.Position;
import it.bitrule.miwiklark.common.repository.model.IModel;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import javax.annotation.Nullable;
import java.util.List;

@RequiredArgsConstructor @Data
public final class RollbackModel implements IModel {

    private final @NonNull String identifier;

    private final @NonNull String deathDate;
    private final @NonNull Position deathPosition;
    private final @NonNull List<Item> inventoryContents;

    private final @Nullable String killerName;

    private boolean applied = false;
}