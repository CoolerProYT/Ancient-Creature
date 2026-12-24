# Ancient Creature

Ancient Creature is a Minecraft mod about paleontology, fossil processing, genetic reconstruction, and bringing extinct animals back to life. Explore dig sites, recover fossils, rebuild ancient DNA, incubate embryos, and release living prehistoric creatures into the world.

> [!WARNING]
> **Ancient Creature is in early beta.** Features are incomplete and bugs are expected. Creature behavior, balance, recipes, models, animations, world generation, registry names, save data, and other systems may change between releases. Back up important worlds before updating the mod, and do not assume beta worlds will remain fully compatible with future versions.

## Current Features

- Fossil ore, rock piles, suspicious blocks, and biome-specific archaeological dig sites.
- Multiple chisels and fossil fragment types.
- A multi-stage laboratory workflow using dedicated machines:
  1. Clean recovered fossil fragments.
  2. Identify their species.
  3. Extract ancient DNA.
  4. Sequence and complete the genome.
  5. Create an embryo and fertilized ancient egg.
  6. Incubate the egg to receive a baby creature capsule.
- Fossil completeness, fossil damage, DNA integrity, and species identification systems.
- Animated machinery with custom interfaces and processing sounds.
- Baby creature capsules that remember the player who released the creature.
- Feeding Troughs that creatures eat from by themselves, reusable Transport Capsules, and Fossil Display Stands that assemble a skeleton of every species.
- Capsule-released creatures will not target or retaliate against their owner.

## Creatures

The bundled roster now contains 39 creatures: 36 reconstructed animals and three lab-made hybrids, the
Stegoceratops, the Tyrannoraptor and the Spinotaurus. In addition to the detailed creatures below,
the data-driven expansion includes Stegosaurus, Parasaurolophus, Spinosaurus, Carnotaurus, Velociraptor,
Dilophosaurus, Argentinosaurus, Quetzalcoatlus, Mosasaurus, Plesiosaurus, Dunkleosteus, Smilodon, Woolly
Mammoth, Woolly Rhinoceros, Dire Wolf, Arthropleura, Allosaurus, Pachycephalosaurus, Gallimimus, Therizinosaurus, Compsognathus, Diplodocus, Ichthyosaurus, Archelon, Meganeura, Dodo, Megaloceros, Megatherium and Cave Bear. Each has its own Bedrock Entity geometry, two
weighted 256×256 skin variants, seven animation clips, an action-aware controller, balanced physical and
growth data, biome/incubation settings, diet, behavior profile or overrides, and pitched sound palette.

The expansion assets are checked by the same geometry, animation, controller, hitbox, behavior, and
resource-codec tests as the original creatures.

### Triceratops

A defensive herbivore that normally wanders and grazes. It becomes aggressive toward nearby hostile mobs and players carrying weapons, then bellows and charges. While charging, it can break blocks included in the `#ancientcreature:creature_destroyable` block tag when mob griefing is enabled.

### Tyrannosaurus Rex

A territorial apex predator with idle, walking, roaring, and biting animations. Adults hunt animals and survival players when hungry, and hostile mobs at any time. A T-Rex roars when beginning an engagement, then sprints after its target and can smash tagged obstacles in its path. Babies do not hunt.

### Megalodon

A giant aquatic predator with smooth three-dimensional swimming, an articulated tail, and a bite animation. Hungry adults hunt aquatic creatures and survival players in the water, while babies remain non-aggressive. Its model uses a more elongated reconstruction rather than simply scaling up a modern great white shark.

### Pteranodon

A coastal flyer with a 4.6-block wingspan, a three-segment wing that folds when it perches, and a crested, toothless skull. It nests on beaches and spends most of its time airborne, alternating a powered flap with a gliding hold, then circling and diving on prey. Hungry adults hunt animals from the air; babies do not. It is tempted by cod and salmon and breeds like the land species. Being the first flying creature, it is also the first species assembled entirely from the data-driven pipeline, with no Java of its own.

### Ankylosaurus

A slow, heavily armored herd herbivore with a broad low body, layered osteoderms, and an articulated tail club. It wanders and grazes peacefully, groups with its own species, and alerts nearby herd members when attacked. Adults stand their ground and answer threats with a sweeping club strike instead of charging. Its 256×256 texture, standard box-UV Bedrock geometry, six animations, and generated sound set are all included in the editable Blockbench project.

### Deinonychus

A fast feathered pack predator with a stiff banded tail, wing-like forearm feathers, and raised sickle claws. Adults form loose groups and hunt animals or players only while hungry. A short pack call announces an engagement before the group sprints after prey; babies remain non-aggressive. Its direct-export Blockbench project contains a 256×256 texture and seven animations, including separate walk, sprint, bite, and call clips.

### Brachiosaurus

A towering social sauropod with high shoulders, a segmented upright neck, pillar-like legs, and a long
tapering tail. It moves in loose herds and uses the new canopy-browsing behavior to seek reachable leaf
blocks, feed beneath them without destroying the tree, and animate its neck and jaw while eating. When
attacked it stands its ground and delivers a broad defensive tail sweep. The direct-export Blockbench
project includes a 512×512 texture, seven animations, and six original sounds.

## Hunger

Every creature has a hunger meter. Predators only hunt when it runs low, so a fed creature ignores animals
and players instead of attacking everything that comes near. Killing prey, being hand-fed its diet item, or
finishing a graze all refill it.

Hunger gates hunting only. Creatures still fight back when attacked and still drive off hostile mobs
whether or not they are fed. Starvation is off by default; a datapack can enable it per species.

With Jade installed, looking at a creature shows its hunger and whether it is hungry enough to hunt.

## Creature Ownership

Creatures released from baby creature capsules store the releasing player's UUID as their owner. Ownership persists after saving and reloading the world. Owned creatures cannot select, attack, or retaliate against their owner; this safety system does not otherwise tame them or replace their normal behavior.

Creatures created with commands or through other non-capsule methods are unowned.

## Compatibility

| Requirement | Version |
| --- | --- |
| Minecraft | 26.3 |
| Java | 25 |
| Mod loaders | Fabric and NeoForge |

The mod is developed as a multi-loader project with shared gameplay code in `common` and loader-specific entry points in `fabric` and `neoforge`.

## Installation

1. Install a compatible Fabric or NeoForge loader for Minecraft 26.3.
2. Download the Ancient Creature build made for that loader.
3. Place the mod JAR in the Minecraft `mods` directory.
4. Back up existing worlds before installing or updating early-beta builds.

Fabric and NeoForge builds are separate and cannot be used with the other loader.

## Adding Your Own Creatures

Creatures are data-driven. A species is defined by a datapack file and four resource-pack files — no Java, no mod build:

```
data/<ns>/ancientcreature/species/<name>.json                              gameplay
assets/<ns>/ancientcreature/species/<name>.json                            appearance
assets/<ns>/ancientcreature/geo/<name>.geo.json                            model
assets/<ns>/ancientcreature/animations/<name>.animation.json               animations
assets/<ns>/ancientcreature/animation_controllers/<name>.controller.json   when to play what
```

Blockbench **Bedrock Entity** and **Bedrock Animation** exports load directly. Datapack changes apply with `/reload`, resource-pack changes with F3+T.

Full documentation is in the wiki, whose source lives in [`docs/`](docs/) — start at [`docs/species/quick-start.md`](docs/species/quick-start.md). Other mods can add behaviour components and animation queries through the API; see [`docs/species/api.md`](docs/species/api.md). The wiki also covers the gameplay loop, from fossils to hatching, under [`docs/guide/`](docs/guide/).

## Development

Clone the repository and import the root Gradle project using Java 25. Most shared development belongs in the `common` project.

Compile both loader targets:

```shell
./gradlew :fabric:compileJava :neoforge:compileJava
```

Build distributable JARs:

```shell
./gradlew :fabric:build :neoforge:build
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Reporting Beta Issues

When reporting a problem, include the Ancient Creature version, Minecraft version, loader and loader version, relevant logs or crash reports, and steps that reproduce the issue. Clearly state whether the world was created on the current version or upgraded from an earlier beta.

## License

Ancient Creature is licensed under [CC0 1.0 Universal](LICENSE).
