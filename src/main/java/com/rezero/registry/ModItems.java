package com.rezero.registry;

import com.rezero.ReZeroMod;
import com.rezero.item.MagicWandItem;
import com.rezero.item.SpellTomeItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item MANA_CRYSTAL = register("mana_crystal", new Item(new Item.Settings().maxCount(64)));
    public static final Item MAGIC_WAND = register("magic_wand", new MagicWandItem(new Item.Settings().maxCount(1)));
    public static final Item FIRE_TOME = register("fire_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.FIRE));
    public static final Item ICE_TOME = register("ice_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.ICE));
    public static final Item WIND_TOME = register("wind_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.WIND));
    public static final Item HEAL_TOME = register("heal_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.HEAL));
    public static final Item LIGHTNING_TOME = register("lightning_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.LIGHTNING));
    public static final Item SHADOW_TOME = register("shadow_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.SHADOW));
    public static final Item BARRIER_TOME = register("barrier_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.BARRIER));
    public static final Item WATER_TOME = register("water_tome", new SpellTomeItem(new Item.Settings(), SpellTomeItem.Spell.WATER));
    public static final Item MANA_SHARD = register("mana_shard", new Item(new Item.Settings()));
    public static final Item SPIRIT_CORE = register("spirit_core", new Item(new Item.Settings()));
    public static final Item WITCH_FACTOR = register("witch_factor", new Item(new Item.Settings().maxCount(1)));
    public static final Item DRAGON_BLOOD = register("dragon_blood", new Item(new Item.Settings().maxCount(16)));
    public static final Item SILVER_COIN = register("silver_coin", new Item(new Item.Settings()));

    private ModItems() {}
    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(ReZeroMod.MOD_ID, name), item);
    }
    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(MANA_CRYSTAL); entries.add(MAGIC_WAND);
            entries.add(FIRE_TOME); entries.add(ICE_TOME); entries.add(WIND_TOME); entries.add(HEAL_TOME);
            entries.add(LIGHTNING_TOME); entries.add(SHADOW_TOME); entries.add(BARRIER_TOME); entries.add(WATER_TOME);
            entries.add(MANA_SHARD); entries.add(SPIRIT_CORE); entries.add(WITCH_FACTOR); entries.add(DRAGON_BLOOD); entries.add(SILVER_COIN);
        });
        ReZeroMod.LOGGER.info("Registered Re:Zero items and spell tomes.");
    }
}
