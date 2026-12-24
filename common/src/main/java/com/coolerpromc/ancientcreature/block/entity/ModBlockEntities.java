package com.coolerpromc.ancientcreature.block.entity;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.block.ModBlocks;
import com.coolerpromc.ancientcreature.block.entity.custom.*;
import com.coolerpromc.ancientcreature.platform.Services;
import com.coolerpromc.ancientcreature.platform.util.BlockEntityTypeFactory;
import com.coolerpromc.ancientcreature.platform.util.RegistryHandler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.List;
import java.util.function.Supplier;

public class ModBlockEntities {
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<FossilCleaningTableBlockEntity>> FOSSIL_CLEANING_TABLE = register("fossil_cleaning_table", FossilCleaningTableBlockEntity::new, List.of(ModBlocks.FOSSIL_CLEANING_TABLE.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<FossilIdentificationChamberBlockEntity>> FOSSIL_IDENTIFICATION_CHAMBER = register("fossil_identification_chamber", FossilIdentificationChamberBlockEntity::new, List.of(ModBlocks.FOSSIL_IDENTIFICATION_CHAMBER.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<DNAExtractorBlockEntity>> DNA_EXTRACTOR = register("dna_extractor", DNAExtractorBlockEntity::new, List.of(ModBlocks.DNA_EXTRACTOR.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<GenomeSequencerBlockEntity>> GENOME_SEQUENCER = register("genome_sequencer", GenomeSequencerBlockEntity::new, List.of(ModBlocks.GENOME_SEQUENCER.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<EmbryogenesisChamberBlockEntity>> EMBRYOGENESIS_CHAMBER = register("embryogenesis_chamber", EmbryogenesisChamberBlockEntity::new, List.of(ModBlocks.EMBRYOGENESIS_CHAMBER.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<IncubatorBlockEntity>> INCUBATOR = register("incubator", IncubatorBlockEntity::new, List.of(ModBlocks.INCUBATOR.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<PlaceholderBlockEntity>> PLACEHOLDER = register("placeholder", PlaceholderBlockEntity::new, List.of(ModBlocks.PLACEHOLDER.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<EggBlockEntity>> EGG = register("egg", EggBlockEntity::new, List.of(ModBlocks.EGG.block()));

    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<FeedingTroughBlockEntity>> FEEDING_TROUGH = register("feeding_trough", FeedingTroughBlockEntity::new, List.of(ModBlocks.FEEDING_TROUGH.block()));
    public static final RegistryHandler<BlockEntityType<?>, BlockEntityType<FossilDisplayBlockEntity>> FOSSIL_DISPLAY = register("fossil_display", FossilDisplayBlockEntity::new, List.of(ModBlocks.FOSSIL_DISPLAY.block()));

    public static <T extends BlockEntity> RegistryHandler<BlockEntityType<?>, BlockEntityType<T>> register(String name, BlockEntityTypeFactory<T> factory, List<Supplier<? extends Block>> blocks){
        return Services.REGISTRY.registerBlockEntityType(name, factory, blocks);
    }

    public static void init(){
        Constants.LOG.info("Registering Block Entities.");
    }
}
