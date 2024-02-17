package it.bitrule.factions.api.timer;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;

@RequiredArgsConstructor @Data
public abstract class Timer {

    protected final int id;

    public abstract long getRemaining();

    public abstract @Nullable String formatRemaining();

    public abstract @Nullable String formatDetailedRemaining();

    public static @Nullable String formatRemainingFromTimer(@Nullable Timer timer) {
        return timer == null ? null : timer.formatRemaining();
    }
}