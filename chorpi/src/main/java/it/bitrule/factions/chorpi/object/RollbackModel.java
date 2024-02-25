package it.bitrule.factions.chorpi.object;

import cn.nukkit.Player;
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

    private final @NonNull String xuid;

    private final @NonNull String deathDate;
    private final @NonNull Position deathPosition;
    private final @NonNull List<RollbackItem> inventoryContents;

    private final @Nullable String killerName;

    private final boolean temporarily;
    private boolean applied = false;

    /**
     * Apply the rollback on the player
     * @param source The player to apply the rollback on
     */
    public void applyOn(@NonNull Player source) {
        source.getInventory().clearAll();
        source.getCursorInventory().clearAll();
        source.getOffhandInventory().clearAll();

        for (RollbackItem rollbackItem : this.inventoryContents) {
            try {
                source.getInventory().setItem(rollbackItem.getSlot(), rollbackItem.read());
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }
        }
    }
}