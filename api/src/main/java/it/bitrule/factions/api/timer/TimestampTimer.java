package it.bitrule.factions.api.timer;

import it.bitrule.stray.common.utils.date.DateUtils;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;

@Getter
public abstract class TimestampTimer extends Timer {

    protected final long timestamp;

    public TimestampTimer(int id, long timestamp) {
        super(id);

        this.timestamp = timestamp;
    }

    public long getRemaining() {
        return this.timestamp - System.currentTimeMillis();
    }

    @Override
    public @Nullable String formatRemaining() {
        long remaining = this.getRemaining();
        if (remaining <= 0) return null;

        if (remaining > 60 * 1000) {
            return DateUtils.niceTime(Math.round((float) remaining / 1000));
        }

        return DateUtils.niceTimeMillis(remaining);
    }

    @Override
    public @Nullable String formatDetailedRemaining() {
        long remaining = this.getRemaining();
        return remaining <= 0 ? null : DateUtils.parseMillis(remaining);
    }
}