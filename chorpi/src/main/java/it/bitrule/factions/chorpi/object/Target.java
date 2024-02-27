package it.bitrule.factions.chorpi.object;

import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor @Data
public final class Target {

    private final @NonNull String xuid;
    private final @NonNull String name;
    private final int maxAmount;
    private int amount = 0;

    /**
     * Increase the amount of hits
     * @return True if the amount is equal to the max amount, false otherwise
     */
    public boolean increaseAmount() {
        this.amount++;

        return this.amount >= this.maxAmount;
    }
}