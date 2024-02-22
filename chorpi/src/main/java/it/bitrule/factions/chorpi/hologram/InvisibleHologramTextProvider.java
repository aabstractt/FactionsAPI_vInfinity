package it.bitrule.factions.chorpi.hologram;

import it.bitrule.cronclux.Cronclux;
import it.bitrule.cronclux.entities.impl.line.provider.TextProvider;
import it.bitrule.cronclux.player.LocalPlayer;
import it.bitrule.factions.chorpi.ChorpiFactionHook;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class InvisibleHologramTextProvider implements TextProvider {

    private final @NonNull ChorpiFactionHook factionHook;

    /**
     * Modify the text by the provider
     *
     * @param localPlayer who see the text
     * @param entityId    the entity id
     * @return text modified
     */
    @Override
    public @NonNull String provide(@NonNull LocalPlayer localPlayer, long entityId) {
        String sourceXuid = this.factionHook
                .getHologramXuidCache()
                .findById(entityId)
                .orElse(null);
        if (sourceXuid == null) return "N/A";

        LocalPlayer sourceLocalPlayer = Cronclux.getInstance()
                .getLocalPlayerObjectCache()
                .findById(sourceXuid)
                .orElse(null);
        if (sourceLocalPlayer == null) return "N/A";

        return this.factionHook.getNameShowingFor(sourceXuid, localPlayer.getXuid(), sourceLocalPlayer.getName());
    }

    /**
     * Get the original name
     *
     * @return original name
     */
    @Override
    public @NonNull String getOriginalName() {
        return null;
    }

    /**
     * Get the main text
     *
     * @return main text
     */
    @Override
    public @NonNull String getMainText() {
        return null;
    }
}