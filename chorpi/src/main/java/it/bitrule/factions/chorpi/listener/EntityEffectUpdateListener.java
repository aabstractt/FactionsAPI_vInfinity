package it.bitrule.factions.chorpi.listener;

import cn.nukkit.Player;
import cn.nukkit.entity.Entity;
import cn.nukkit.entity.effect.Effect;
import cn.nukkit.entity.effect.EffectType;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.entity.EntityEffectUpdateEvent;
import it.bitrule.enigma.registry.ServerRegistry;
import it.bitrule.cronclux.entities.impl.Hologram;
import it.bitrule.cronclux.entities.impl.line.HologramTextLine;
import it.bitrule.cronclux.registry.HologramRegistry;
import it.bitrule.factions.chorpi.ChorpiFactionHook;
import it.bitrule.factions.chorpi.hologram.InvisibleHologramTextProvider;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class EntityEffectUpdateListener implements Listener {

    private final @NonNull ChorpiFactionHook factionHook;

    @EventHandler
    public void onEntityEffectUpdateEvent(@NonNull EntityEffectUpdateEvent ev) {
        Effect effect = ev.getNewEffect();
        if (effect.getType() != EffectType.INVISIBILITY) return;

        Entity entity = ev.getEntity();
        if (!(entity instanceof Player)) return;

        if (!this.factionHook.isProfileLoaded(((Player) entity).getLoginChainData().getXUID())) return;
        if (this.factionHook.getHologramObjectCache().contains(((Player) entity).getLoginChainData().getXUID())) return;

        Hologram hologram = Hologram.create(entity.getLocation().add(0, 3.3, 0));
        hologram.insertLine(HologramTextLine.staticLine(
                new InvisibleHologramTextProvider(this.factionHook),
                0,
                Hologram.LINE_SPACING
        ));
        hologram.setRenderDistance(20);
        hologram.setRenderCondition(localPlayer -> {
            if (localPlayer.getXuid().equalsIgnoreCase(((Player) entity).getLoginChainData().getXUID())) return false;

            Player nukkitPlayer = ServerRegistry.getInstance()
                    .getPlayerObjectCache()
                    .findById(localPlayer.getXuid())
                    .orElse(null);
            if (nukkitPlayer == null || !nukkitPlayer.isOnline()) return false;

            if (nukkitPlayer.isCreative()) return true;

            if (!((Player) entity).isOnline()) {
                HologramRegistry.getInstance().removeActiveHologram(hologram.getSavableId());
                return false;
            }

            return this.factionHook.isFactionMember(
                    localPlayer.getXuid(),
                    ((Player) entity).getLoginChainData().getXUID()
            );
        });

        hologram.mount((Player) entity);

        this.factionHook.getHologramXuidCache().add(hologram.getEntityId(), ((Player) entity).getLoginChainData().getXUID());
        this.factionHook.getHologramObjectCache().add(((Player) entity).getLoginChainData().getXUID(), hologram);

        HologramRegistry.getInstance().addActiveHologram(hologram);
    }
}