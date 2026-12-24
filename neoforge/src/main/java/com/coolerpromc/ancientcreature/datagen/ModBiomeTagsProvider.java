package com.coolerpromc.ancientcreature.datagen;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.tag.ModBiomeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;

import java.util.concurrent.CompletableFuture;

public class ModBiomeTagsProvider extends BiomeTagsProvider {
    public ModBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModBiomeTags.HAS_PLAINS_DIG_SITE)
            .add(Biomes.PLAINS)
            .add(Biomes.SUNFLOWER_PLAINS)
            .add(Biomes.FOREST)
            .add(Biomes.FLOWER_FOREST)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
            .add(Biomes.DARK_FOREST)
            .add(Biomes.TAIGA)
            .add(Biomes.OLD_GROWTH_PINE_TAIGA)
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA);

        tag(ModBiomeTags.HAS_ARID_DIG_SITE)
            .add(Biomes.DESERT);

        tag(ModBiomeTags.HAS_SAVANNA_DIG_SITE)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.WINDSWEPT_SAVANNA);

        tag(ModBiomeTags.HAS_BADLANDS_DIG_SITE)
            .add(Biomes.BADLANDS)
            .add(Biomes.WOODED_BADLANDS)
            .add(Biomes.ERODED_BADLANDS);

        tag(ModBiomeTags.HAS_JUNGLE_DIG_SITE)
            .add(Biomes.JUNGLE)
            .add(Biomes.SPARSE_JUNGLE)
            .add(Biomes.BAMBOO_JUNGLE);

        tag(ModBiomeTags.HAS_COLD_DIG_SITE)
            .add(Biomes.SNOWY_PLAINS)
            .add(Biomes.ICE_SPIKES)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.GROVE)
            .add(Biomes.SNOWY_BEACH);

        tag(ModBiomeTags.HAS_SWAMP_DIG_SITE)
            .add(Biomes.SWAMP)
            .add(Biomes.MANGROVE_SWAMP);

        tag(ModBiomeTags.HAS_HIGHLAND_DIG_SITE)
            .add(Biomes.MEADOW)
            .add(Biomes.CHERRY_GROVE)
            .add(Biomes.WINDSWEPT_HILLS)
            .add(Biomes.WINDSWEPT_FOREST)
            .add(Biomes.WINDSWEPT_GRAVELLY_HILLS)
            .add(Biomes.STONY_SHORE);

        tag(ModBiomeTags.HAS_COASTAL_DIG_SITE)
            .add(Biomes.BEACH);

        tag(ModBiomeTags.HAS_AMBER_ORE)
            .addTag(BiomeTags.IS_JUNGLE)
            .add(Biomes.DARK_FOREST)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.LUSH_CAVES);

        tag(ModBiomeTags.HAS_FROZEN_FOSSIL)
            .add(Biomes.ICE_SPIKES)
            .add(Biomes.FROZEN_OCEAN)
            .add(Biomes.DEEP_FROZEN_OCEAN)
            .add(Biomes.FROZEN_PEAKS)
            .add(Biomes.JAGGED_PEAKS)
            .add(Biomes.SNOWY_SLOPES);

        tag(ModBiomeTags.HAS_FOSSIL_SEAM)
            .addTag(BiomeTags.IS_BADLANDS)
            .add(Biomes.STONY_SHORE)
            .add(Biomes.STONY_PEAKS)
            .add(Biomes.WINDSWEPT_HILLS)
            .add(Biomes.WINDSWEPT_GRAVELLY_HILLS)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.WINDSWEPT_SAVANNA);

        tag(ModBiomeTags.HAS_FOSSIL_BED)
            .add(Biomes.DESERT)
            .addTag(BiomeTags.IS_BADLANDS)
            .add(Biomes.SWAMP)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.PLAINS)
            .add(Biomes.SNOWY_PLAINS);

        tag(ModBiomeTags.SPAWNS_ANKYLOSAURUS)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.WOODED_BADLANDS);

        tag(ModBiomeTags.SPAWNS_ARGENTINOSAURUS)
            .add(Biomes.PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU);

        tag(ModBiomeTags.SPAWNS_ARTHROPLEURA)
            .add(Biomes.SWAMP)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.JUNGLE);

        tag(ModBiomeTags.SPAWNS_BRACHIOSAURUS)
            .add(Biomes.SPARSE_JUNGLE)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU);

        tag(ModBiomeTags.SPAWNS_CARNOTAURUS)
            .add(Biomes.BADLANDS)
            .add(Biomes.ERODED_BADLANDS)
            .add(Biomes.WOODED_BADLANDS)
            .add(Biomes.SAVANNA);

        tag(ModBiomeTags.SPAWNS_DEINONYCHUS)
            .add(Biomes.BADLANDS)
            .add(Biomes.WOODED_BADLANDS)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.SPARSE_JUNGLE);

        tag(ModBiomeTags.SPAWNS_DILOPHOSAURUS)
            .add(Biomes.DESERT)
            .add(Biomes.BADLANDS)
            .add(Biomes.ERODED_BADLANDS)
            .add(Biomes.SAVANNA);

        tag(ModBiomeTags.SPAWNS_DIRE_WOLF)
            .add(Biomes.TAIGA)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.OLD_GROWTH_PINE_TAIGA)
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA)
            .add(Biomes.SNOWY_PLAINS)
            .add(Biomes.GROVE);

        tag(ModBiomeTags.SPAWNS_DUNKLEOSTEUS)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.OCEAN)
            .add(Biomes.DEEP_OCEAN);

        tag(ModBiomeTags.SPAWNS_MEGALODON)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN);

        tag(ModBiomeTags.SPAWNS_MOSASAURUS)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.DEEP_OCEAN);

        tag(ModBiomeTags.SPAWNS_PARASAUROLOPHUS)
            .add(Biomes.PLAINS)
            .add(Biomes.SUNFLOWER_PLAINS)
            .add(Biomes.MEADOW)
            .add(Biomes.SWAMP);

        tag(ModBiomeTags.SPAWNS_PLESIOSAURUS)
            .add(Biomes.OCEAN)
            .add(Biomes.DEEP_OCEAN)
            .add(Biomes.COLD_OCEAN)
            .add(Biomes.DEEP_COLD_OCEAN);

        tag(ModBiomeTags.SPAWNS_PTERANODON)
            .add(Biomes.BEACH)
            .add(Biomes.STONY_SHORE)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN);

        tag(ModBiomeTags.SPAWNS_QUETZALCOATLUS)
            .add(Biomes.PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.BADLANDS)
            .add(Biomes.WOODED_BADLANDS);

        tag(ModBiomeTags.SPAWNS_SMILODON)
            .add(Biomes.PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.FOREST)
            .add(Biomes.TAIGA);

        tag(ModBiomeTags.SPAWNS_SPINOSAURUS)
            .add(Biomes.RIVER)
            .add(Biomes.SWAMP)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.JUNGLE);

        tag(ModBiomeTags.SPAWNS_STEGOSAURUS)
            .add(Biomes.PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.SPARSE_JUNGLE);

        tag(ModBiomeTags.SPAWNS_TRICERATOPS)
            .add(Biomes.PLAINS)
            .add(Biomes.SUNFLOWER_PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.MEADOW);

        tag(ModBiomeTags.SPAWNS_TYRANNOSAURUS_REX)
            .add(Biomes.PLAINS)
            .add(Biomes.FOREST)
            .add(Biomes.DARK_FOREST)
            .add(Biomes.SWAMP);

        tag(ModBiomeTags.SPAWNS_VELOCIRAPTOR)
            .add(Biomes.DESERT)
            .add(Biomes.BADLANDS)
            .add(Biomes.ERODED_BADLANDS);

        tag(ModBiomeTags.SPAWNS_WOOLLY_MAMMOTH)
            .add(Biomes.SNOWY_PLAINS)
            .add(Biomes.ICE_SPIKES)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.GROVE);

        tag(ModBiomeTags.SPAWNS_ALLOSAURUS)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
            .add(Biomes.WINDSWEPT_HILLS)
            .add(Biomes.WINDSWEPT_FOREST)
            .add(Biomes.MEADOW);

        tag(ModBiomeTags.SPAWNS_PACHYCEPHALOSAURUS)
            .add(Biomes.MEADOW)
            .add(Biomes.CHERRY_GROVE)
            .add(Biomes.FLOWER_FOREST)
            .add(Biomes.WINDSWEPT_GRAVELLY_HILLS);

        tag(ModBiomeTags.SPAWNS_GALLIMIMUS)
            .add(Biomes.DESERT)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.SUNFLOWER_PLAINS);

        tag(ModBiomeTags.SPAWNS_THERIZINOSAURUS)
            .add(Biomes.FOREST)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.DARK_FOREST)
            .add(Biomes.BAMBOO_JUNGLE);

        tag(ModBiomeTags.SPAWNS_COMPSOGNATHUS)
            .add(Biomes.JUNGLE)
            .add(Biomes.BAMBOO_JUNGLE)
            .add(Biomes.SPARSE_JUNGLE)
            .add(Biomes.BEACH);

        tag(ModBiomeTags.SPAWNS_DIPLODOCUS)
            .add(Biomes.PLAINS)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.SUNFLOWER_PLAINS)
            .add(Biomes.MEADOW);

        tag(ModBiomeTags.SPAWNS_ICHTHYOSAURUS)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.OCEAN);

        tag(ModBiomeTags.SPAWNS_ARCHELON)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.DEEP_OCEAN)
            .add(Biomes.BEACH);

        tag(ModBiomeTags.SPAWNS_MEGANEURA)
            .add(Biomes.SWAMP)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.LUSH_CAVES)
            .add(Biomes.BAMBOO_JUNGLE);

        tag(ModBiomeTags.SPAWNS_DODO)
            .add(Biomes.BEACH)
            .add(Biomes.SPARSE_JUNGLE)
            .add(Biomes.JUNGLE)
            .add(Biomes.FLOWER_FOREST);

        tag(ModBiomeTags.SPAWNS_MEGALOCEROS)
            .add(Biomes.TAIGA)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.OLD_GROWTH_PINE_TAIGA)
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA)
            .add(Biomes.MEADOW)
            .add(Biomes.GROVE);

        tag(ModBiomeTags.SPAWNS_MEGATHERIUM)
            .add(Biomes.PLAINS)
            .add(Biomes.FOREST)
            .add(Biomes.SAVANNA)
            .add(Biomes.SAVANNA_PLATEAU)
            .add(Biomes.SPARSE_JUNGLE);

        tag(ModBiomeTags.SPAWNS_CAVE_BEAR)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.TAIGA)
            .add(Biomes.GROVE)
            .add(Biomes.SNOWY_SLOPES)
            .add(Biomes.WINDSWEPT_FOREST)
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA);

        tag(ModBiomeTags.SPAWNS_WOOLLY_RHINOCEROS)
            .add(Biomes.SNOWY_PLAINS)
            .add(Biomes.ICE_SPIKES)
            .add(Biomes.GROVE)
            .add(Biomes.WINDSWEPT_GRAVELLY_HILLS);
    }
}
