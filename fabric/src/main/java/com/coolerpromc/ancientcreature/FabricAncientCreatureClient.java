package com.coolerpromc.ancientcreature;

import com.coolerpromc.ancientcreature.client.SpeciesJournalKeyHandler;
import com.coolerpromc.ancientcreature.network.HandledCustomPacketPayload;
import com.coolerpromc.ancientcreature.platform.ServicesClient;
import com.coolerpromc.ancientcreature.platform.util.FabricPayloadContext;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.server.packs.PackType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jspecify.annotations.NonNull;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class FabricAncientCreatureClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AncientCreatureClient.initAll();
        ServicesClient.REGISTRY.applyEntityRendererRegistrations(FabricAncientCreatureClient::registerEntityRenderer);
        ServicesClient.REGISTRY.applyEntityModelLayerRegistrations((layer, definition) -> ModelLayerRegistry.registerModelLayer(layer, definition::get));
        ServicesClient.REGISTRY.applyBlockEntityRendererRegistrations(FabricAncientCreatureClient::registerBlockEntityRenderer);
        ServicesClient.REGISTRY.applyMenuScreenRegistrations(FabricAncientCreatureClient::registerMenuScreen);
        ServicesClient.REGISTRY.applyGuiLayerRegistrations((id, layer) -> HudElementRegistry.addLast(id, layer::render));
        ServicesClient.REGISTRY.applyItemTintSourceRegistrations((id, codec) -> Registry.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE, id, codec));
        ServicesClient.REGISTRY.applyItemConditionRegistrations((id, codec) -> Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, id, codec));
        ServicesClient.REGISTRY.applyItemSelectRegistrations((id, type) -> Registry.register(BuiltInClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, id, type));
        ServicesClient.REGISTRY.applySpecialModelRendererRegistrations((id, codec) -> Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, id, codec));
        ServicesClient.REGISTRY.applyClientPayloadReceiverRegistrations(FabricAncientCreatureClient::registerPayloadReceiver);
        ServicesClient.REGISTRY.applyClientReloadListenerRegistrations(ResourceLoader.get(PackType.CLIENT_RESOURCES)::registerReloadListener);
        KeyMappingHelper.registerKeyMapping(SpeciesJournalKeyHandler.OPEN_JOURNAL);
        KeyMappingHelper.registerKeyMapping(SpeciesJournalKeyHandler.MOUNT_ABILITY);
        ClientTickEvents.END_CLIENT_TICK.register(SpeciesJournalKeyHandler::clientTick);
    }

    private static <T extends Entity> void registerEntityRenderer(EntityType<T> type, EntityRendererProvider<T> provider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), provider);
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void registerMenuScreen(MenuType<? extends M> type, MenuScreens.ScreenConstructor<M, @NonNull U> constructor) {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type), constructor);
    }

    private static <T extends HandledCustomPacketPayload> void registerPayloadReceiver(CustomPacketPayload.Type<T> type) {
        ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> payload.handle(new FabricPayloadContext(context)));
    }
}
