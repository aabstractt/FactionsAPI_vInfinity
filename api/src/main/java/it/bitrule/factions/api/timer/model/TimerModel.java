package it.bitrule.factions.api.timer.model;

import it.bitrule.miwiklark.common.repository.model.IModel;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;

@RequiredArgsConstructor @Data
public final class TimerModel implements IModel {

    private final @NonNull String identifier;
    private final int id;
    private final long remaining;
    private final @Nullable String timestamp;
}