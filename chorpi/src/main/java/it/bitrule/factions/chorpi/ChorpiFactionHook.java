package it.bitrule.factions.chorpi;

import cn.nukkit.Player;
import cn.nukkit.level.Position;
import it.bitrule.chorpi.profile.Profile;
import it.bitrule.chorpi.registry.FactionRegistry;
import it.bitrule.chorpi.registry.ServerRegistry;
import it.bitrule.factions.api.FactionHook;
import it.bitrule.factions.api.timer.TimestampTimer;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public final class ChorpiFactionHook implements FactionHook {

    /**
     * Checks if the Chorpi API is available.
     *
     * @return True if the Chorpi API is available, false otherwise.
     */
    public static boolean canHook() {
        try {
            Class.forName("it.bitrule.chorpi.Chorpi");

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Returns the name of the faction at the given position.
     *
     * @param position The position to check for a faction.
     * @return The name of the faction at the given position, or null if there is no faction.
     */
    @Override
    public @Nullable String getFactionNameAt(@NonNull Position position) {
        return FactionRegistry.getInstance()
                .getFactionByPosition(position)
                .map(faction -> faction.getFactionData().getName())
                .orElse(null);
    }

    /**
     * Checks if the faction at the given position is a system faction.
     *
     * @param position The position to check for a system faction.
     * @return True if the faction at the given position is a system faction, false otherwise.
     */
    @Override
    public boolean isSystemFaction(@NonNull Position position) {
        return FactionRegistry.getInstance()
                .getFactionByPosition(position)
                .filter(faction -> faction.isSystem() && !ServerRegistry.isWilderness(faction))
                .isPresent();
    }

    /**
     * Checks if the source player is a member of a faction
     * If is member of a faction, check if the target player is a member of the same faction
     *
     * @param sourceXuid The XUID of the player to check.
     * @param targetXuid The XUID of the target player to check.
     * @return True if the given player is a member of the given faction, false otherwise.
     */
    @Override
    public boolean isFactionMember(@NonNull String sourceXuid, @NonNull String targetXuid) {
        return FactionRegistry.getInstance()
                .getFactionByPlayer(sourceXuid)
                .filter(faction -> faction.isMember(targetXuid))
                .isPresent();
    }

    /**
     * Broadcast a message to the faction
     *
     * @param source  The player to check.
     * @param message The message to broadcast.
     */
    @Override
    public void broadcastFactionMessage(@NonNull Player source, @NonNull String message) {
        FactionRegistry.getInstance()
                .getFactionByPlayer(source.getLoginChainData().getXUID())
                .ifPresent(faction -> faction.broadcast(message));
    }

    /**
     * Get the profile timer
     *
     * @param source The player to check.
     * @param id   The id of the timer to check.
     * @return The profile timer, or null if there is no timer.
     */
    @Override
    public @Nullable TimestampTimer getProfileTimer(@NonNull Player source, int id) {
        throw new UnsupportedOperationException("Not implemented yet");
//        return (TimestampTimer) ServerRegistry.getInstance()
//                .getProfileObjectCache()
//                .findById(source.getLoginChainData().getXUID())
//                .map(profile -> profile.getTimer(id))
//                .filter(timer -> timer instanceof TimestampTimer)
//                .orElse(null);
    }

    /**
     * Add the profile timer
     *
     * @param source         The player to check.
     * @param timestampTimer The timer to add.
     */
    @Override
    public void addProfileTimer(@NonNull Player source, @NonNull TimestampTimer timestampTimer) {
        throw new UnsupportedOperationException("Not implemented yet");
//        ServerRegistry.getInstance()
//                .getProfileObjectCache()
//                .findById(source.getLoginChainData().getXUID())
//                .ifPresent(profile -> profile.addTimer(timestampTimer));
    }

    /**
     * Remove the profile timer
     *
     * @param source The player to check.
     * @param id   The id of the timer to check.
     */
    @Override
    public void removeProfileTimer(@NonNull Player source, int id) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .ifPresent(profile -> profile.getTimers().remove(id));
    }

    /**
     * Get the profile balance
     *
     * @param source The player to check.
     * @return The profile balance.
     */
    @Override
    public int getProfileBalance(@NonNull Player source) {
        return ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .map(profile -> profile.getProfileData().getBalance())
                .orElse(0);
    }

    /**
     * Set the profile balance
     *
     * @param source  The player to check.
     * @param balance The balance to set.
     */
    @Override
    public void setProfileBalance(@NonNull Player source, int balance) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .ifPresent(profile -> profile.getProfileData().setBalance(balance));
    }

    /**
     * Add the profile balance
     *
     * @param source The player to check.
     * @param amount The amount to add.
     */
    @Override
    public void increaseProfileBalance(@NonNull Player source, int amount) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .map(Profile::getProfileData)
                .ifPresent(profileData -> profileData.setBalance(profileData.getBalance() + amount));
    }

    /**
     * Remove the profile balance
     *
     * @param source The player to check.
     * @param amount The amount to remove.
     */
    @Override
    public void decreaseProfileBalance(@NonNull Player source, int amount) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .map(Profile::getProfileData)
                .ifPresent(profileData -> profileData.setBalance(profileData.getBalance() - amount));
    }
}
