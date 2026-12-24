package com.coolerpromc.ancientcreature;

import com.coolerpromc.ancientcreature.tag.ModBiomeTags;
import com.coolerpromc.ancientcreature.recipe.ModRecipes;
import com.coolerpromc.ancientcreature.block.ModBlocks;
import com.coolerpromc.ancientcreature.block.entity.ModBlockEntities;
import com.coolerpromc.ancientcreature.block.entity.custom.*;
import com.coolerpromc.ancientcreature.config.ModCommonConfig;
import com.coolerpromc.ancientcreature.creativetab.ModCreativeTabs;
import com.coolerpromc.ancientcreature.data.component.ModDataComponents;
import com.coolerpromc.ancientcreature.entity.ModEntities;
import com.coolerpromc.ancientcreature.entity.custom.AncientCreatureEntity;
import com.coolerpromc.ancientcreature.item.FossilPart;
import com.coolerpromc.ancientcreature.item.ModItems;
import com.coolerpromc.ancientcreature.loot.ModLootFunctions;
import com.coolerpromc.ancientcreature.menu.ModMenus;
import com.coolerpromc.ancientcreature.command.AncientCreatureCommand;
import com.coolerpromc.ancientcreature.network.ClientboundIdentifiedSpeciesSyncPacket;
import com.coolerpromc.ancientcreature.network.ClientboundSpeciesSyncPacket;
import com.coolerpromc.ancientcreature.network.HandledCustomPacketPayload;
import com.coolerpromc.ancientcreature.platform.Services;
import com.coolerpromc.ancientcreature.registry.ModRegistries;
import com.coolerpromc.ancientcreature.species.SpeciesManager;
import com.coolerpromc.ancientcreature.species.SpeciesReloadListener;
import com.coolerpromc.ancientcreature.species.SpeciesSyncHandler;
import net.minecraft.server.MinecraftServer;
import com.coolerpromc.ancientcreature.sound.ModSounds;
import com.coolerpromc.ancientcreature.worldgen.feature.ModFeatures;
import com.coolerpromc.ancientcreature.worldgen.feature.ModPlacedFeatures;
import com.coolerpromc.ancientcreature.worldgen.structure.ModStructureTypes;
import com.mojang.serialization.Codec;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jspecify.annotations.Nullable;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class AncientCreature {
    public static void init() {
        ModCommonConfig.init();
        ModItems.init();
        ModBlocks.init();
        ModBlockEntities.init();
        ModDataComponents.init();
        ModCreativeTabs.init();
        ModEntities.init();
        ModMenus.init();
        ModStructureTypes.init();
        ModLootFunctions.init();
        ModSounds.init();
        ModFeatures.init();
        ModRecipes.init();
    }

    public static void initCapability(){
        registerCapability(ModBlockEntities.FOSSIL_CLEANING_TABLE, FossilCleaningTableBlockEntity::getAutomationContainer, FossilCleaningTableBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.FOSSIL_IDENTIFICATION_CHAMBER, FossilIdentificationChamberBlockEntity::getAutomationContainer, FossilIdentificationChamberBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.DNA_EXTRACTOR, DNAExtractorBlockEntity::getAutomationContainer, DNAExtractorBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.GENOME_SEQUENCER, GenomeSequencerBlockEntity::getAutomationContainer, GenomeSequencerBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.EMBRYOGENESIS_CHAMBER, EmbryogenesisChamberBlockEntity::getAutomationContainer, EmbryogenesisChamberBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.INCUBATOR, IncubatorBlockEntity::getAutomationContainer, IncubatorBlockEntity::getAllContainers);
        registerCapability(ModBlockEntities.FEEDING_TROUGH, (trough, side) -> trough, trough -> new Container[]{trough});
        registerCapability(ModBlockEntities.PLACEHOLDER, PlaceholderBlockEntity::getAutomationContainer, PlaceholderBlockEntity::getAllContainers);
    }

    public static void initEntityAttribute(){
        AttributeSupplier attributes = AncientCreatureEntity.createAttributes().build();
        ModEntities.allCreatureTypes().forEach(type -> registerEntityAttribute(type.get(), attributes));
    }

    public static void initBiomeModifier(){
        registerBiomeModifier(BiomeTags.IS_OVERWORLD, GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FOREST_ROCKS);
        registerBiomeModifier(BiomeTags.IS_OVERWORLD, GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.FOSSIL_ORE);
        registerBiomeModifier(BiomeTags.IS_OVERWORLD, GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.DEEPSLATE_FOSSIL_ORE);
        registerBiomeModifier(ModBiomeTags.HAS_AMBER_ORE, GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.AMBER_ORE);
        registerBiomeModifier(ModBiomeTags.HAS_FROZEN_FOSSIL, GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.FROZEN_FOSSIL);
        registerBiomeModifier(ModBiomeTags.HAS_FOSSIL_SEAM, GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.FOSSIL_SEAM);
        registerBiomeModifier(ModBiomeTags.HAS_FOSSIL_BED, GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.FOSSIL_BED);
    }

    public static void initBrewingRecipe(){

    }

    public static void initDatapackRegistry(){
        registerDatapackRegistry(ModRegistries.FOSSIL_PART, FossilPart.DIRECT_CODEC, FossilPart.DIRECT_CODEC);
    }

    public static void initPayloadType(){
        registerClientboundPayload(ClientboundIdentifiedSpeciesSyncPacket.TYPE, ClientboundIdentifiedSpeciesSyncPacket.STREAM_CODEC);
        registerClientboundPayload(ClientboundSpeciesSyncPacket.TYPE, ClientboundSpeciesSyncPacket.STREAM_CODEC);
        Services.REGISTRY.registerServerboundPayload(com.coolerpromc.ancientcreature.network.ServerboundMountAbilityPacket.TYPE, com.coolerpromc.ancientcreature.network.ServerboundMountAbilityPacket.STREAM_CODEC);
    }

    private static boolean reloadListenersCollected;
    private static boolean commandsCollected;

    public static void initReloadListener(){
        if (reloadListenersCollected) {
            return;
        }
        reloadListenersCollected = true;
        Services.REGISTRY.registerServerReloadListener(SpeciesReloadListener.ID, new SpeciesReloadListener(SpeciesManager.SERVER, SpeciesSyncHandler::onSpeciesReloaded));
    }

    public static void initCommand(){
        if (commandsCollected) {
            return;
        }
        commandsCollected = true;
        Services.REGISTRY.registerCommand(AncientCreatureCommand::register);
    }

    public static void onServerStarted(MinecraftServer server){
        SpeciesSyncHandler.onServerStarted(server);
    }

    public static void onServerStopped(){
        SpeciesSyncHandler.onServerStopped();
    }

    private static <T extends BlockEntity> void registerCapability(Supplier<BlockEntityType<T>> type, BiFunction<T, @Nullable Direction, Container> provider, Function<T, Container[]> containers){
        Services.CAPABILITIES.registerBlockEntityItemStorage(type, provider, containers);
    }

    private static void registerEntityAttribute(EntityType<? extends LivingEntity> entityType, AttributeSupplier supplier){
        Services.REGISTRY.registerEntityAttribute(entityType, supplier);
    }

    private static void registerBiomeModifier(TagKey<Biome> biomeTagKey, GenerationStep.Decoration step, ResourceKey<PlacedFeature> placedFeatureKey){
        Services.REGISTRY.registerFeatureBiomeModifier(biomeTagKey, step, placedFeatureKey);
    }

    private static void registerBrewingRecipe(Item from, Item ingredient, Item to){
        Services.REGISTRY.registerBrewingRecipe(from, ingredient, to);
    }

    private static <T> void registerDatapackRegistry(ResourceKey<Registry<T>> resourceKey, Codec<T> serverCodec, Codec<T> clientCodec){
        Services.REGISTRY.registerDatapackRegistry(resourceKey, serverCodec, clientCodec);
    }

    private static <T extends HandledCustomPacketPayload> void registerClientboundPayload(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec){
        Services.REGISTRY.registerClientboundPayload(type, streamCodec);
    }
}
