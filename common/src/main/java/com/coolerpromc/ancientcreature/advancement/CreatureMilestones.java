package com.coolerpromc.ancientcreature.advancement;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.entity.Species;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

import java.util.List;

public final class CreatureMilestones {
    public static final String CRITERION = "done";

    public static final String RIDE = "ride_creature";
    public static final String RIDE_FLYING = "ride_flying_creature";
    public static final String RIDE_AQUATIC = "ride_aquatic_creature";
    public static final String ARMOR = "armor_creature";
    public static final String BREED = "breed_creatures";
    public static final String HYBRID = "release_hybrid";
    public static final String CONTENT = "content_creature";
    public static final String CAPTURE = "transport_creature";
    public static final String SKELETON = "complete_skeleton";
    public static final String REVIVE_ALL = "revive_every_species";

    public static final List<String> SHIPPED_SPECIES = List.of(
        "allosaurus", "ankylosaurus", "archelon", "argentinosaurus", "arthropleura", "brachiosaurus", "carnotaurus", "cave_bear",
        "compsognathus", "deinonychus", "dilophosaurus", "diplodocus", "dire_wolf", "dodo", "dunkleosteus", "gallimimus",
        "ichthyosaurus", "megaloceros", "megalodon", "meganeura", "megatherium", "mosasaurus", "pachycephalosaurus",
        "parasaurolophus", "plesiosaurus", "pteranodon", "quetzalcoatlus", "smilodon", "spinosaurus", "spinotaurus",
        "stegoceratops", "stegosaurus", "therizinosaurus", "triceratops", "tyrannoraptor", "tyrannosaurus_rex", "velociraptor",
        "woolly_mammoth", "woolly_rhinoceros"
    );

    private CreatureMilestones() {
    }

    public static void award(@Nullable LivingEntity who, String milestone) {
        award(who, milestone, CRITERION);
    }

    public static void onReleased(@Nullable LivingEntity who, Species species) {
        if (species.id().getNamespace().equals(Constants.MODID)) {
            award(who, REVIVE_ALL, species.id().getPath());
        }
        if (species.isHybrid()) {
            award(who, HYBRID);
        }
    }

    private static void award(@Nullable LivingEntity who, String milestone, String criterion) {
        if (!(who instanceof ServerPlayer player)) {
            return;
        }
        AdvancementHolder advancement = player.level().getServer().getAdvancements().get(Constants.id("progression/" + milestone));
        if (advancement != null) {
            player.getAdvancements().award(advancement, criterion);
        }
    }
}
