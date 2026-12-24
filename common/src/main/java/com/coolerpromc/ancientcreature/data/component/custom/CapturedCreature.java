package com.coolerpromc.ancientcreature.data.component.custom;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.entity.ModEntities;
import com.coolerpromc.ancientcreature.entity.Species;
import com.coolerpromc.ancientcreature.entity.custom.AncientCreatureEntity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record CapturedCreature(Species species, Optional<Component> name, boolean baby, float health, float maxHealth, CustomData data) {
    public static final Codec<CapturedCreature> CODEC = RecordCodecBuilder.create(i -> i.group(
        Species.CODEC.fieldOf("species").forGetter(CapturedCreature::species),
        ComponentSerialization.CODEC.optionalFieldOf("name").forGetter(CapturedCreature::name),
        Codec.BOOL.optionalFieldOf("baby", false).forGetter(CapturedCreature::baby),
        Codec.FLOAT.optionalFieldOf("health", 0.0F).forGetter(CapturedCreature::health),
        Codec.FLOAT.optionalFieldOf("max_health", 0.0F).forGetter(CapturedCreature::maxHealth),
        CustomData.CODEC.optionalFieldOf("data", CustomData.EMPTY).forGetter(CapturedCreature::data)
    ).apply(i, CapturedCreature::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CapturedCreature> STREAM_CODEC = StreamCodec.composite(
        Species.STREAM_CODEC, CapturedCreature::species,
        ComponentSerialization.STREAM_CODEC.apply(ByteBufCodecs::optional), CapturedCreature::name,
        ByteBufCodecs.BOOL, CapturedCreature::baby,
        ByteBufCodecs.FLOAT, CapturedCreature::health,
        ByteBufCodecs.FLOAT, CapturedCreature::maxHealth,
        CustomData.STREAM_CODEC, CapturedCreature::data,
        CapturedCreature::new
    );

    private static final List<String> LEFT_BEHIND = List.of("UUID", "Pos", "Motion", "Rotation", "Passengers", "leash", "fall_distance", "OnGround", "Fire", "PortalCooldown");

    public static CapturedCreature of(AncientCreatureEntity creature) {
        CompoundTag tag;
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(creature.problemPath(), Constants.LOG)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, creature.registryAccess());
            creature.saveWithoutId(output);
            tag = output.buildResult();
        }
        LEFT_BEHIND.forEach(tag::remove);
        return new CapturedCreature(creature.getSpecies(), Optional.ofNullable(creature.getCustomName()), creature.isBaby(),
            creature.getHealth(), creature.getMaxHealth(), CustomData.of(tag));
    }

    public @Nullable AncientCreatureEntity create(ServerLevel level) {
        AncientCreatureEntity creature = ModEntities.ANCIENT_CREATURE.get().create(level, EntitySpawnReason.BUCKET);
        if (creature != null) {
            try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(creature.problemPath(), Constants.LOG)) {
                creature.load(TagValueInput.create(reporter, level.registryAccess(), this.data.copyTag()));
            }
        }
        return creature;
    }

    public Component displayName() {
        return this.name.orElseGet(this.species::displayName);
    }
}
