package it.bitrule.factions.api.event;

import cn.nukkit.event.Event;
import cn.nukkit.event.HandlerList;
import it.bitrule.factions.api.timer.SavableTimer;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;

@EqualsAndHashCode(callSuper = true)
@RequiredArgsConstructor @Data
public final class LoadProfileTimerEvent extends Event {

    @Getter private static final HandlerList handlers = new HandlerList();

    private final int timerId;
    private final long remaining;

    private @Nullable Class<? extends SavableTimer> timerClass;
}