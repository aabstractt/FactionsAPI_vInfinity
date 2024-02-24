package it.bitrule.factions.api.timer;

import it.bitrule.factions.api.timer.model.TimerModel;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public abstract class StoppableTimer extends SavableTimer {

    private long stoppedTimestamp = -1L;

    protected StoppableTimer(int id, long timestamp) {
        super(id, timestamp);
    }

    public long getRemaining() {
        if (this.stoppedTimestamp != -1L) {
            return this.timestamp - this.stoppedTimestamp;
        }

        return super.getRemaining();
    }

    /**
     * Convert the timer to a map
     * @return The map representation of the timer
     */
    public @NonNull TimerModel toModel() {
        return new TimerModel(
                UUID.randomUUID().toString(),
                this.id,
                this.getRemaining(),
                null
        );
    }
}