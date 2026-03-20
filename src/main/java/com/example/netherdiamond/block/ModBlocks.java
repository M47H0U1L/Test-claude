package com.example.netherdiamond.block;

import com.example.netherdiamond.DiamondNetheriteMod;
import com.example.netherdiamond.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DiamondNetheriteMod.MOD_ID);

    /**
     * Minerai de Netherdiamant — se trouve dans le Nether.
     * Résistance très élevée (comme la netherite), nécessite un outil en diamant ou supérieur.
     */
    public static final RegistryObject<Block> NETHERDIAMOND_ORE = registerBlock("netherdiamond_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NETHER)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 1200.0f)
                    .sound(SoundType.NETHER_ORE)
                    .lightLevel(state -> 3)));  // Légère lumière bleue/violette

    // -------------------------------------------------------------------------
    // Helper: enregistre le bloc ET son BlockItem en même temps
    // -------------------------------------------------------------------------
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}
