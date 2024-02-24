package it.bitrule.factions.chorpi.registry;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import it.bitrule.cyrus.shared.utils.DateUtils;
import it.bitrule.factions.chorpi.object.RollbackItem;
import it.bitrule.factions.chorpi.object.RollbackModel;
import it.bitrule.miwiklark.common.Miwiklark;
import it.bitrule.miwiklark.common.repository.Repository;
import it.bitrule.plorex.shared.utils.concurrency.Promise;
import lombok.Getter;
import lombok.NonNull;

import javax.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class RollbackRegistry {

    @Getter private final static @NonNull RollbackRegistry instance = new RollbackRegistry();

    private @Nullable Repository<RollbackModel> repository;

    /**
     * Enable and load the mongodb repository!
     * @param dbName the database
     */
    public void enable(@NonNull String dbName) {
        if (this.repository != null) {
            throw new IllegalStateException("The repository is already enabled!");
        }

        this.repository = Miwiklark.addRepository(
                RollbackModel.class,
                dbName,
                "rollback"
        );
    }

    /**
     * Create a new rollback model
     * @param source the player
     */
    public void create(@NonNull Player source, @Nullable String killerName) {
        List<RollbackItem> rollbackItems = new ArrayList<>();
        for (Map.Entry<Integer, Item> entry : source.getInventory().getContents().entrySet()) {
            try {
                rollbackItems.add(RollbackItem.write(entry.getValue(), entry.getKey()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        this.update(new RollbackModel(
                source.getLoginChainData().getXUID(),
                DateUtils.now(),
                source.getPosition(),
                rollbackItems,
                killerName
        ));
    }

    /**
     * Update the rollback model
     * @param model the model
     */
    public void update(@NonNull RollbackModel model) {
        if (this.repository == null) {
            throw new IllegalStateException("The repository is not enabled!");
        }

        Promise.runAsync(() -> this.repository.save(model));
    }

    /**
     * Load the rollback model
     * @param xuid the xuid
     */
    public @NonNull Promise<RollbackModel> fetch(@NonNull String xuid) {
        if (this.repository == null) {
            throw new IllegalStateException("The repository is not enabled!");
        }

        return Promise.supplyAsync(() -> this.repository.findOne(xuid).orElse(null));
    }
}