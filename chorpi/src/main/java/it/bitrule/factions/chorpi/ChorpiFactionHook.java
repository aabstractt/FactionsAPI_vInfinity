package it.bitrule.factions.chorpi;

import cn.nukkit.Player;
import cn.nukkit.level.Position;
import cn.nukkit.utils.TextFormat;
import it.bitrule.chorpi.TranslationKey;
import it.bitrule.chorpi.faction.Faction;
import it.bitrule.chorpi.profile.Profile;
import it.bitrule.chorpi.registry.FactionRegistry;
import it.bitrule.chorpi.registry.ServerRegistry;
import it.bitrule.chorpi.timer.impl.ArcherMarkTimer;
import it.bitrule.chorpi.timer.impl.StartingTimer;
import it.bitrule.cronclux.entities.impl.Hologram;
import it.bitrule.factions.api.FactionHook;
import it.bitrule.factions.api.timer.SavableTimer;
import it.bitrule.factions.api.timer.Timer;
import it.bitrule.factions.api.timer.TimestampTimer;
import it.bitrule.plorex.shared.utils.concurrency.LocalConcurrentObjectCache;
import it.bitrule.plorex.shared.utils.concurrency.ObjectCache;
import lombok.Data;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import static it.bitrule.chorpi.faction.FactionData.Options;

@Data
public final class ChorpiFactionHook implements FactionHook {

    /**
     * The hologram object cache
     */
    private final @NonNull ObjectCache<String, Hologram> hologramObjectCache = new LocalConcurrentObjectCache<>();
    private final @NonNull ObjectCache<Long, String> hologramXuidCache = new LocalConcurrentObjectCache<>();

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
                .filter(Faction::isSystem)
                .filter(faction -> !faction.getFactionData().getName().equalsIgnoreCase("Wilderness"))
                .isPresent();
    }

    /**
     * Checks if the given position allows the usage of abilities.
     * @param position The position to check.
     * @return True if the given position allows the usage of abilities, false otherwise.
     */
    public boolean hasFactionAbilities(@NonNull Position position) {
        return FactionRegistry.getInstance()
                .getFactionByPosition(position)
                .filter(faction -> !faction.getFactionData().hasOption(Options.NO_ABILITIES))
                .isPresent();
    }

    /**
     * Checks if the given position is a safe zone.
     * @param position The position to check.
     * @return True if the given position is a safe zone, false otherwise.
     */
    public boolean isSafeZone(@NonNull Position position) {
        return FactionRegistry.getInstance()
                .getFactionByPosition(position)
                .filter(faction -> faction.getFactionData().hasOption(Options.SAFE_ZONE))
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
        return (TimestampTimer) ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .map(profile -> profile.getTimer(id))
                .filter(timer -> timer instanceof TimestampTimer)
                .orElse(null);
    }

    /**
     * Add the profile timer
     *
     * @param source         The player to check.
     * @param timestampTimer The timer to add.
     */
    @Override
    public void addProfileTimer(@NonNull Player source, @NonNull TimestampTimer timestampTimer) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .ifPresent(profile -> profile.addTimer(timestampTimer));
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
     * Remove the unsavable profile timer
     *
     * @param source The player to check.
     */
    public void removeUnsavableProfileTimer(@NonNull Player source) {
        ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(source.getLoginChainData().getXUID())
                .ifPresent(profile -> profile.getTimers().values().removeIf(timer -> !(timer instanceof SavableTimer)));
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

    /**
     * Get the name showing for the viewer player
     * @param sourceXuid The XUID of the source player.
     * @param viewerXuid The XUID of the viewer player.
     * @param sourceName The name of the source player.
     * @return The name showing for the viewer player.
     */
    public @NonNull String getNameShowingFor(@NonNull String sourceXuid, @NonNull String viewerXuid, @NonNull String sourceName) {
        Profile sourceProfile = ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(sourceXuid)
                .orElse(null);
        Profile viewerProfile = ServerRegistry.getInstance()
                .getProfileObjectCache()
                .findById(viewerXuid)
                .orElse(null);

        if (viewerProfile == null || !viewerProfile.isLoaded() || sourceProfile == null || !sourceProfile.isLoaded()) return TextFormat.RED + sourceName;
        if (sourceProfile.hasTimer(StartingTimer.ID)) return TextFormat.GOLD + sourceName;

        UUID factionId = sourceProfile.getProfileData().getFactionId();
        if (factionId == null) return TextFormat.RED + sourceName;

        Faction faction = FactionRegistry.getInstance()
                .getFactionById(factionId)
                .orElse(null);
        if (faction == null) return TextFormat.RED + sourceName;

        Faction viewerFaction = viewerProfile.getProfileData().getFactionId() != null ? FactionRegistry.getInstance()
                .getFactionById(viewerProfile.getProfileData().getFactionId())
                .orElse(null) : null;

        TranslationKey translationKey;
        Timer timer = sourceProfile.getTimer(ArcherMarkTimer.ID);
        if (timer instanceof ArcherMarkTimer && ((ArcherMarkTimer) timer).isEnemy(viewerProfile)) {
            translationKey = TranslationKey.FACTION_ARCHER_MARKED_NAME_TAG;
        } else if (viewerFaction != null && viewerFaction.isFactionFocused(factionId)) {
            translationKey = TranslationKey.FACTION_OPPONENT_FOCUSED_NAME_TAG;
        } else if (Objects.equals(factionId, viewerProfile.getProfileData().getFactionId())) {
            translationKey = TranslationKey.FACTION_TEAM_NAME_TAG;
        } else {
            translationKey = TranslationKey.FACTION_OPPONENT_NAME_TAG;
        }

        return translationKey.build(
                sourceName,
                faction.getFactionData().getName(),
                faction.getDeathsUntilRaidableStatus(),
                faction.getDeathsUntilRaidable(false),
                TextFormat.colorize(faction.getRegenStatus().getSymbol())
        );
    }

    /**
     * Tick the holograms!
     */
    public void tickHolograms() {
        Set<String> keys = new HashSet<>(this.hologramObjectCache.keys());

        for (String key : keys) {
            Hologram hologram = this.hologramObjectCache.findById(key).orElse(null);
            if (hologram == null) continue;

            Player nukkitPlayer = ServerRegistry.getInstance()
                    .getPlayerObjectCache()
                    .findById(key)
                    .orElse(null);
            if (nukkitPlayer == null || !nukkitPlayer.isOnline()) continue;

            hologram.move(nukkitPlayer.getLocation().add(0, 3.3, 0));
        }
    }
}
