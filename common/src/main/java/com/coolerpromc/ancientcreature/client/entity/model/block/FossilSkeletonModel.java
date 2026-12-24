package com.coolerpromc.ancientcreature.client.entity.model.block;

import com.coolerpromc.ancientcreature.block.entity.custom.FossilDisplayBlockEntity.Section;
import com.coolerpromc.ancientcreature.client.block.state.FossilDisplayRenderState;
import com.coolerpromc.ancientcreature.client.model.bedrock.BakedBedrockModel;
import com.coolerpromc.ancientcreature.client.model.bedrock.BedrockGeometry;
import com.coolerpromc.ancientcreature.client.model.bedrock.BedrockModelBaker;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class FossilSkeletonModel extends Model<FossilDisplayRenderState> {
    private static final Pattern SKULL = Pattern.compile("^(head|skull|jaw)");
    private static final Pattern LIMB = Pattern.compile("^(leg|lower|foot|arm|shin|thigh|calf|fore|hind|wing|hand|fin_|flipper|paddle|pectoral|pelvic)");
    private static final Pattern TORSO = Pattern.compile("^(body|chest|torso|pelvis)$");
    private static final String RIBS_SUFFIX = "_ribs";

    private final Map<ModelPart, Section> sections = new IdentityHashMap<>();

    private FossilSkeletonModel(BakedBedrockModel baked) {
        super(baked.root(), RenderTypes::entityCutout);
        boolean hasRibs = baked.bones().keySet().stream().anyMatch(name -> name.endsWith(RIBS_SUFFIX));
        List<String> bones = new ArrayList<>(baked.bones().keySet());
        bones.sort(Comparator.comparingInt(name -> baked.chain(name).size()));
        for (String bone : bones) {
            ModelPart part = baked.bone(bone);
            if (part != null) {
                Section section = sectionOf(baked, bone, hasRibs);
                part.getAllParts().forEach(p -> this.sections.put(p, section));
            }
        }
    }

    public static FossilSkeletonModel bake(BedrockGeometry geometry) {
        return new FossilSkeletonModel(BedrockModelBaker.bake(geometry));
    }

    private static Section sectionOf(BakedBedrockModel baked, String bone, boolean hasRibs) {
        if (bone.endsWith(RIBS_SUFFIX) || (!hasRibs && TORSO.matcher(bone).find())) {
            return Section.RIB;
        }
        for (@Nullable String name = bone; name != null; name = baked.parentOf(name)) {
            if (SKULL.matcher(name).find()) {
                return Section.SKULL;
            }
            if (LIMB.matcher(name).find()) {
                return Section.LIMB;
            }
        }
        return Section.VERTEBRA;
    }

    @Override
    public void setupAnim(FossilDisplayRenderState state) {
        super.setupAnim(state);
        this.sections.forEach((part, section) -> part.skipDraw = !state.sections.contains(section));
    }
}
