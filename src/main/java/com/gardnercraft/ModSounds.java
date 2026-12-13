package com.gardnercraft;

import eu.pb4.polymer.core.api.other.PolymerSoundEvent;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.JukeboxSong;

public final class ModSounds {

    public static final Identifier MUSIC_DISC_GARDNERCRAFT_ID = Identifier.fromNamespaceAndPath(
            GardnercraftMod.MOD_ID,
            "music_disc.gardnercraft"
    );
    public static final ResourceKey<JukeboxSong> GARDNERCRAFT_JUKEBOX_SONG = ResourceKey.create(
            Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(GardnercraftMod.MOD_ID, "gardnercraft")
    );
    public static final Holder.Reference<SoundEvent> MUSIC_DISC_GARDNERCRAFT = registerReference(
            MUSIC_DISC_GARDNERCRAFT_ID
    );

    private ModSounds() {
    }

    private static Holder.Reference<SoundEvent> registerReference(Identifier id) {
        Holder.Reference<SoundEvent> reference = Registry.registerForHolder(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
        PolymerSoundEvent.registerOverlay(
                reference.value(),
                SoundEvents.MUSIC_DISC_CAT,
                PolymerResourcePackUtils.getMainUuid()
        );
        return reference;
    }

    public static void initialize() {
    }
}
