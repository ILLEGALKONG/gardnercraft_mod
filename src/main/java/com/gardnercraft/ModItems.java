package com.gardnercraft;

import com.gardnercraft.item.GardnercraftItem;
import com.gardnercraft.item.GardnercraftMusicDiscItem;
import com.gardnercraft.item.GardnercraftTrimTemplateItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Function;

public class ModItems {

    public static final GardnercraftItem THE_GARDNERCRAFT = register(
            "the_gardnercraft",
            key -> new GardnercraftItem(new Item.Properties().stacksTo(1).setId(key))
    );

    public static final GardnercraftTrimTemplateItem GARDNERCRAFT_ARMOR_TRIM_SMITHING_TEMPLATE = register(
            "gardnercraft_armor_trim_smithing_template",
            key -> new GardnercraftTrimTemplateItem(new Item.Properties()
                    .stacksTo(64)
                    .setId(key)
                    .rarity(Rarity.EPIC)
            )
    );

    public static final GardnercraftMusicDiscItem MUSIC_DISC_GARDNERCRAFT = register(
            "music_disc_gardnercraft",
            key -> new GardnercraftMusicDiscItem(new Item.Properties()
                    .stacksTo(1)
                    .setId(key)
                    .rarity(Rarity.UNCOMMON)
                    .jukeboxPlayable(ModSounds.GARDNERCRAFT_JUKEBOX_SONG)
            )
    );

    private static <T extends Item> T register(String name, Function<ResourceKey<Item>, T> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GardnercraftMod.MOD_ID, name));
        T item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(key));
        if (item instanceof PolymerItem polymerItem) {
            PolymerItem.registerOverlay(item, polymerItem);
        }
        return item;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(THE_GARDNERCRAFT);
            entries.accept(GARDNERCRAFT_ARMOR_TRIM_SMITHING_TEMPLATE);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> entries.accept(MUSIC_DISC_GARDNERCRAFT));
    }
}
