package com.example.netherdiamond;

import com.example.netherdiamond.block.ModBlocks;
import com.example.netherdiamond.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(DiamondNetheriteMod.MOD_ID)
public class DiamondNetheriteMod {
    public static final String MOD_ID = "netherdiamond";
    private static final Logger LOGGER = LogUtils.getLogger();

    public DiamondNetheriteMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        LOGGER.info("Netherdiamond Mod chargé !");
    }
}
