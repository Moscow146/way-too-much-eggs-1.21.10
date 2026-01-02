package com.moscow146.registries;

import com.moscow146.WayTooMuchEggs;
import com.moscow146.entities.*;
import com.moscow146.item.*;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.dispenser.ProjectileDispenserBehavior;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.passive.ChickenVariants;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.item.EggItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ProjectileItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ModItems {
    private static final List<Item> ALL_EGGS = new ArrayList<>();

    private static final Item.Settings EGG_SETTINGS = new Item.Settings().maxCount(16);

    public static final Item MULTI_EGG = registerEgg("multi_egg", MultiEggEntity::new);
    public static final Item EXPLOSIVE_EGG = registerEgg("explosive_egg", ExplosiveEggEntity::new);
    public static final Item RANDOM_EGG = registerEgg("random_egg", RandomEggEntity::new);
    public static final Item MOB_EGG = registerEgg("mob_egg", MobEggEntity::new);
    public static final Item DIAMOND_EGG = registerEgg("diamond_egg", DiamondEggEntity::new);
    public static final Item ENDER_EGG = registerEgg("ender_egg", EnderEggEntity::new);
    public static final Item DAMAGE_EGG = registerEgg("damage_egg", DamageEggEntity::new);
    public static final Item REALISTIC_EGG = register("realistic_egg", EggItem::new, new Item.Settings().maxCount(16));

    // UPDATE 1.0.2

    public static final Item BEDWARS_EGG = registerEgg("bedwars_egg", BedwardEggEntity::new);
    public static final Item SCRAMBLED_EGG = register("scrambled_egg", Item::new,
            new Item.Settings()
                    .food(new FoodComponent.Builder()
                            .nutrition(5)
                            .saturationModifier(0.6F)
                            .build()
                    )
    );
    public static final Item TREE_EGG = registerEgg("tree_egg", TreeEggEntity::new);
    public static final Item BULLET_EGG = registerEgg("bullet_egg", BulletEggEntity::new);
    public static final Item SHULKER_EGG = registerEgg("shulker_egg", ShulkerEggEntity::new);
    public static final Item WATER_EGG = registerEgg("water_egg", WaterEggEntity::new);
    public static final Item BONE_MEAL_EGG = registerEgg("bone_meal_egg", BoneMealEggEntity::new);
    public static final Item BEE_EGG = registerEgg("bee_egg", BeeEggEntity::new);

    private static Item registerEgg(String name, BaseEggItem.ProjectileFactory factory) {
        Item item = register(name,
                settings -> new BaseEggItem(settings, factory),
                new Item.Settings().maxCount(16));
        ALL_EGGS.add(item);
        return item;
    }

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(WayTooMuchEggs.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((entries) -> ALL_EGGS.forEach(entries::add));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK)
                .register((entries) -> entries.add(SCRAMBLED_EGG));

        // adding ability to throw eggs from dispenser

        ALL_EGGS.forEach(egg ->
                DispenserBlock.registerBehavior(egg, new ProjectileDispenserBehavior(egg))
        );
    }
}