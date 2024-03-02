package it.bitrule.factions.api.timer;

import cn.nukkit.Server;
import it.bitrule.factions.api.event.LoadProfileTimerEvent;
import it.bitrule.factions.api.timer.model.TimerModel;
import it.bitrule.stray.common.utils.date.DateUtils;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public abstract class SavableTimer extends TimestampTimer {

    public SavableTimer(int id, long timestamp) {
        super(id, timestamp);
    }

    /**
     * Convert the timer to a map
     * @return The map representation of the timer
     */
    public @NonNull TimerModel toModel() {
        return new TimerModel(
                UUID.randomUUID().toString(),
                this.id,
                -1L,
                DateUtils.parseLong(this.timestamp)
        );
    }

    /**
     * Create a new SavableTimer from a model
     * @param model The model to create the timer from
     * @return The new SavableTimer
     */
    public static @Nullable SavableTimer fromModel(@NonNull TimerModel model) {
        LoadProfileTimerEvent ev = new LoadProfileTimerEvent(model.getId(), model.getRemaining());
        Server.getInstance().getPluginManager().callEvent(ev);

        Class<? extends SavableTimer> clazz = ev.getTimerClass();
        if (clazz == null) return null;

        String timestamp = model.getTimestamp();
        long remaining = timestamp != null ? DateUtils.parseDate(timestamp) : System.currentTimeMillis() + model.getRemaining();

        try {
            return clazz.getConstructor(int.class, long.class).newInstance(ev.getTimerId(), remaining);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}