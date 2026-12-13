package com.gardnercraft.item;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class GardnercraftItem extends Item implements PolymerItem {

    public GardnercraftItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.literal("The Gardnercraft").withStyle(ChatFormatting.LIGHT_PURPLE);
    }

    @Override
    public Item getPolymerItem(ItemStack stack, PacketContext context) {
        return Items.NETHER_STAR;
    }
}
