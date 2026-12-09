package terra.special;

import arc.*;
import arc.math.Mathf;
import mindustry.Vars;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.type.StatusEffect;
import terra.content.TerraStatusEffects;

public class UnitsRarity {
    private static final StatusEffect rarity0 = TerraStatusEffects.common;
    private static final StatusEffect rarity1 = TerraStatusEffects.uncommon;
    private static final StatusEffect rarity2 = TerraStatusEffects.rare;
    private static final StatusEffect rarity3 = TerraStatusEffects.epic;
    private static final StatusEffect rarity4 = TerraStatusEffects.legendary;
    private static final StatusEffect rarity5 = TerraStatusEffects.mythical;
    private static final StatusEffect rarity6 = TerraStatusEffects.mythical; //for future
    private static final Float chance6 = 1f / 10000, chance5 = 7f / 10000 + chance6, chance4 = 3f / 1000 + chance5, chance3 = 12f / 1000 + chance4, chance2 = 4f / 100 + chance3, chance1 = 18f / 100 + chance2;

    private static void applyRandomEffect(Unit unit) {
        if (!Core.settings.getBool("unitsquality", false)) return;
        if (unit == null) return;

        float rnd = Mathf.random();
        StatusEffect chosen = null;

        if (rnd < chance6) {
            chosen = rarity6;
        } else if (rnd < chance5) {
            chosen = rarity5;
        } else if (rnd < chance4) {
            chosen = rarity4;
        } else if (rnd < chance3) {
            chosen = rarity3;
        } else if (rnd < chance2) {
            chosen = rarity2;
        } else if (rnd < chance1) {
            chosen = rarity1;
        } else {
            chosen = rarity0;
        }

        if (chosen != null) {
            unit.apply(chosen, Float.POSITIVE_INFINITY);
        }
    }
    
    public static void init() {
        Events.on(EventType.UnitCreateEvent.class, event -> {
            applyRandomEffect(event.unit);
        });

        Events.on(EventType.UnitSpawnEvent.class, event -> {
            applyRandomEffect(event.unit);
        });
    }
}
