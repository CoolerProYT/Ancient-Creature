package com.coolerpromc.ancientcreature.datagen;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.trade.ModVillagerTrades;
import com.coolerpromc.ancientcreature.worldgen.structure.ModProcessorLists;
import com.coolerpromc.ancientcreature.damage.ModDamageTypes;
import com.coolerpromc.ancientcreature.datagen.advancement.ModProgressAdvancement;
import com.coolerpromc.ancientcreature.item.FossilPart;
import com.coolerpromc.ancientcreature.registry.ModRegistries;
import com.coolerpromc.ancientcreature.worldgen.feature.ModConfiguredFeatures;
import com.coolerpromc.ancientcreature.worldgen.feature.ModPlacedFeatures;
import com.coolerpromc.ancientcreature.worldgen.structure.ModStructureSets;
import com.coolerpromc.ancientcreature.worldgen.structure.ModStructureTemplatePools;
import com.coolerpromc.ancientcreature.worldgen.structure.ModStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

@EventBusSubscriber(modid = Constants.MODID)
public final class ModDataPackProvider {

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.PROCESSOR_LIST, ModProcessorLists::bootstrap)
            .add(Registries.FEATURE, ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
            .add(Registries.TEMPLATE_POOL, ModStructureTemplatePools::boostrap)
            .add(Registries.STRUCTURE, ModStructures::boostrap)
            .add(Registries.STRUCTURE_SET, ModStructureSets::boostrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap)
            .add(ModRegistries.FOSSIL_PART, FossilPart::bootstrap)
            .add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap)
            .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap)
            .add(Registries.LOOT_TABLE, new ModLootTableProvider())
            .add(Registries.ADVANCEMENT, new AdvancementProvider(List.of(ModProgressAdvancement::new)))
            .add(RecipeProvider.asBootstrap(ModRecipeProvider::new));
    }

    private ModDataPackProvider() {
    }
}
