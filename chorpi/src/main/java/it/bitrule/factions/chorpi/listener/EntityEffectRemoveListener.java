package it.bitrule.factions.chorpi.listener;

import cn.nukkit.Player;
import cn.nukkit.entity.Entity;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.entity.EntityEffectRemoveEvent;
import cn.nukkit.potion.Effect;
import it.bitrule.cronclux.entities.impl.Hologram;
import it.bitrule.cronclux.registry.HologramRegistry;
import it.bitrule.factions.chorpi.ChorpiFactionHook;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class EntityEffectRemoveListener implements Listener {

    private final @NonNull ChorpiFactionHook factionHook;

    @EventHandler
    public void onEntityEffectRemoveEvent(@NonNull EntityEffectRemoveEvent ev) {
        Effect effect = ev.getRemoveEffect();
        if (effect.getId() != Effect.INVISIBILITY) return;

        Entity entity = ev.getEntity();
        if (!(entity instanceof Player)) return;

        Hologram hologram = this.factionHook.getHologramObjectCache().remove(((Player) entity).getLoginChainData().getXUID());
        if (hologram == null) return;

        HologramRegistry.getInstance().removeActiveHologram(hologram.getSavableId());

        this.factionHook.getHologramXuidCache().remove(hologram.getEntityId());
    }
}