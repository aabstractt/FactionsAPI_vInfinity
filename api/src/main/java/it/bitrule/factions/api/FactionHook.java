package it.bitrule.factions.api;


import cn.nukkit.Player;
import cn.nukkit.level.Position;
import it.bitrule.factions.api.timer.TimestampTimer;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

/**
 * This interface represents a hook into a faction system. It provides methods to interact with the
 * faction system at a given position.
 */
public interface FactionHook {

    /**
     * Returns the name of the faction at the given position.
     *
     * @param position The position to check for a faction.
     * @return The name of the faction at the given position, or null if there is no faction.
     */
    @Nullable
    String getFactionNameAt(@NonNull Position position);

    /**
     * Checks if the faction at the given position is a system faction.
     *
     * @param position The position to check for a system faction.
     * @return True if the faction at the given position is a system faction, false otherwise.
     */
    boolean isSystemFaction(@NonNull Position position);

    /**
     * Checks if the given position allows the usage of abilities.
     * @param position The position to check.
     * @return True if the given position allows the usage of abilities, false otherwise.
     */
    boolean hasFactionAbilities(@NonNull Position position);

    /**
     * Checks if the given position is a safe zone.
     * @param position The position to check.
     * @return True if the given position is a safe zone, false otherwise.
     */
    boolean isSafeZone(@NonNull Position position);

    /**
     * Checks if the source player is a member of a faction
     * If is member of a faction, check if the target player is a member of the same faction
     * @param sourceXuid The XUID of the player to check.
     * @param targetXuid The XUID of the target player to check.
     * @return True if the given player is a member of the given faction, false otherwise.
     */
    boolean isFactionMember(@NonNull String sourceXuid, @NonNull String targetXuid);

    /**
     * Check if the profile is loaded
     * @param sourceXuid The XUID of the player to check.
     * @return True if the profile is loaded, false otherwise.
     */
    boolean isProfileLoaded(@NonNull String sourceXuid);

    /**
     * Broadcast a message to the faction
     * @param source The player to check.
     * @param message The message to broadcast.
     */
    void broadcastFactionMessage(@NonNull Player source, @NonNull String message);

    /**
     * Get the profile timer
     * @param source The player to check.
     * @param id The id of the timer to check.
     * @return The profile timer, or null if there is no timer.
     */
    @Nullable
    TimestampTimer getProfileTimer(@NonNull Player source, int id);

    /**
     * Add the profile timer
     * @param source The player to check.
     * @param timestampTimer The timer to add.
     */
    void addProfileTimer(@NonNull Player source, @NonNull TimestampTimer timestampTimer);

    /**
     * Remove the profile timer
     * @param source The player to check.
     * @param id The id of the timer to check.
     */
    void removeProfileTimer(@NonNull Player source, int id);

    /**
     * Remove the unsavable profile timer
     *
     * @param source The player to check.
     */
    void removeUnsavableProfileTimer(@NonNull Player source);

    /**
     * Get the profile balance
     * @param source The player to check.
     * @return The profile balance.
     */
    int getProfileBalance(@NonNull Player source);

    /**
     * Set the profile balance
     * @param source The player to check.
     * @param balance The balance to set.
     */
    void setProfileBalance(@NonNull Player source, int balance);

    /**
     * Add the profile balance
     * @param source The player to check.
     * @param amount The amount to add.
     */
    void increaseProfileBalance(@NonNull Player source, int amount);

    /**
     * Remove the profile balance
     * @param source The player to check.
     * @param amount The amount to remove.
     */
    void decreaseProfileBalance(@NonNull Player source, int amount);

    /**
     * Get the name showing for the viewer
     * @param sourceXuid The XUID of the source player.
     * @param viewerXuid The XUID of the viewer player.
     * @param sourceName The name of the source player.
     * @return The name showing for the viewer player.
     */
    @NonNull String getNameShowingFor(@NonNull String sourceXuid, @NonNull String viewerXuid, @NonNull String sourceName);
}