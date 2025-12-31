package com.moscow146.registries;

import com.moscow146.WayTooMuchEggs;
import com.moscow146.item.*;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.passive.ChickenVariants;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.item.EggItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {
    public static final Item MULTI_EGG = register("multi_egg", MultiEgg::new, new Item.Settings().maxCount(16));
    public static final Item EXPLOSIVE_EGG = register("explosive_egg", ExplosiveEgg::new, new Item.Settings().maxCount(16));
    public static final Item RANDOM_EGG = register("random_egg", RandomEgg::new, new Item.Settings().maxCount(16));
    public static final Item MOB_EGG = register("mob_egg", MobEgg::new, new Item.Settings().maxCount(16));
    public static final Item DIAMOND_EGG = register("diamond_egg", DiamondEgg::new, new Item.Settings().maxCount(16));
    public static final Item ENDER_EGG = register("ender_egg", EnderEgg::new, new Item.Settings().maxCount(16));
    public static final Item DAMAGE_EGG = register("damage_egg", DamageEgg::new, new Item.Settings().maxCount(16));
    public static final Item REALISTIC_EGG = register("realistic_egg", EggItem::new, new Item.Settings().maxCount(16));

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        // Create the item key.
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(WayTooMuchEggs.MOD_ID, name));

        // Create the item instance.
        Item item = itemFactory.apply(settings.registryKey(itemKey));

        // Register the item.
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.MULTI_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.EXPLOSIVE_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.RANDOM_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.MOB_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.DIAMOND_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.ENDER_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.DAMAGE_EGG));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(ModItems.REALISTIC_EGG));
    }
}