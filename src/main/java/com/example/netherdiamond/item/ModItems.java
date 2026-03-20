package com.example.netherdiamond.item;

import com.example.netherdiamond.DiamondNetheriteMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DiamondNetheriteMod.MOD_ID);

    /**
     * Gemme Netherdiamant — fusionner les propriétés du diamant et de la netherite.
     * Fireproof (comme la netherite) et brillant (comme le diamant).
     */
    public static final RegistryObject<Item> NETHERDIAMOND = ITEMS.register("netherdiamond",
            () -> new Item(new Item.Properties().fireResistant()));
}
