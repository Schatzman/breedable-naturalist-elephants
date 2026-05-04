# Breedable Naturalist Elephants

Fabric `1.20.1` addon for **Naturalist** that adds melon-block breeding and following for elephants, triple baby age for calves, and extra adult-only drops (without replacing Naturalist loot).

## Requirements

- Minecraft `1.20.1`
- Fabric Loader `>= 0.18.6`
- Fabric API
- Naturalist (tested against `4.0.3` on Fabric)
- GeckoLib (Naturalist dependency)

## Build

```bash
./gradlew build
```

Output: `build/libs/breedable-naturalist-elephants-<version>.jar`

## Reference upstream

Clone Naturalist for source reference (not required for builds when using Modrinth Maven):

```bash
git clone git@github.com:crispytwig/Naturalist.git ../Naturalist
```

Use branch `1.20.1-Arch` when present.

## Behavior

- Elephants treat **whole melon blocks** (`minecraft:melon`) as food / temptation (same general flow as cows + wheat).
- Bred and spawn-group elephant calves start at **-72000** age ticks (3× vanilla calf duration).
- Killing an **adult** Naturalist elephant adds **3–8 bone blocks** and **5–10 leather** on top of Naturalist’s normal elephant drops.

