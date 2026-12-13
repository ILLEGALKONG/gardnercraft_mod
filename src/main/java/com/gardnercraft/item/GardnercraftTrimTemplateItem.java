package com.gardnercraft.item;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SmithingTemplateItem;

import java.util.List;

public class GardnercraftTrimTemplateItem extends SmithingTemplateItem implements PolymerItem {

    public GardnercraftTrimTemplateItem(Item.Properties properties) {
        super(
            Component.empty(),
            Component.empty(),
            Component.empty(),
            Component.empty(),
            List.of(
                Identifier.withDefaultNamespace("item/empty_armor_slot_helmet"),
                Identifier.withDefaultNamespace("item/empty_armor_slot_chestplate"),
                Identifier.withDefaultNamespace("item/empty_armor_slot_leggings"),
                Identifier.withDefaultNamespace("item/empty_armor_slot_boots")
            ),
            List.of(
                Identifier.withDefaultNamespace("item/quartz"),
                Identifier.withDefaultNamespace("item/iron_ingot"),
                Identifier.withDefaultNamespace("item/gold_ingot"),
                Identifier.withDefaultNamespace("item/diamond"),
                Identifier.withDefaultNamespace("item/netherite_ingot"),
                Identifier.withDefaultNamespace("item/redstone"),
                Identifier.withDefaultNamespace("item/copper_ingot"),
                Identifier.withDefaultNamespace("item/emerald"),
                Identifier.withDefaultNamespace("item/lapis_lazuli"),
                Identifier.withDefaultNamespace("item/amethyst_shard")
            ),
            properties
        );
    }

    @Override
    public Item getPolymerItem(ItemStack stack, PacketContext context) {
        return Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
    }
}
