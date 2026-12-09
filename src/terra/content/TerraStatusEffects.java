package terra.content;

import arc.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.Geometry;
import arc.struct.*;
import arc.util.*;
import arc.Events;
import mindustry.game.EventType.*;
import mindustry.game.*;
import mindustry.Vars;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.units.*;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.draw.*;
import mindustry.world.meta.*;
import mindustry.entities.effect.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.abilities.*;
import mindustry.entities.units.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import terra.type.*;
import terra.util.*;

import static arc.graphics.g2d.Draw.rect;
import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;
import static arc.math.Angles.*;
import static mindustry.Vars.*;

public class TerraStatusEffects{
    public static StatusEffect 

    energyOverload, zapped, singularEvaporation, impactStun, radited, extinction, crystalization, graviforce, graviforce2,
    warped, warpPower, warpHell, shockwaveImpact, hyperdrive, delta32, deltaImmunized, purification, anviled, quantumBeam,
    regeneration, superRegeneration, shieldRegen, shieldDamage, speedup, instantDeath, leadCorroded, ending, sunBurn,
    acidCorroded, virusA, virusB, virusC, suppressed, confusion, superboss, 
    
    common, uncommon, rare, epic, legendary, mythical;
    
    public static void load(){
        energyOverload = new StatusEffect("energy-overload"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(0.075f)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Color.valueOf("bf92f9");
            speedMultiplier = 0.65f;
            reloadMultiplier = 0.7f;
            transitionDamage = 14f;
            damage = 0.6f;
            effect = Fx.circleColorSpark;
            init(() -> {
                affinity(StatusEffects.shocked, (unit, result, time) -> {
                    unit.damage(17f);
                });
                affinity(StatusEffects.wet, (unit, result, time) -> {
                    unit.damagePierce(transitionDamage);

                    if(unit.team == state.rules.waveTeam){
                        Events.fire(Trigger.shock);
                    }
                });
            });
        }};

        zapped = new AdvancedStatusEffect("zapped"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(effectChance)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Color.valueOf("8aa3f4");
            speedMultiplier = 1.15f;
            reloadMultiplier = 0.75f;
            buildSpeedMultiplier = 0.6f;
            transitionDamage = 19f;
            damage = 2f / 60f;
            movementDamage = 18f / 60f;
            effect = Fx.none;
            effectChance = 0.1f;
            effectChanceMoveIncrease = 0.3f;
            applyEffect = Fx.circleColorSpark;
            init(() -> {
                affinity(StatusEffects.wet, (unit, result, time) -> {
                    unit.damagePierce(transitionDamage);
                });
                opposite(hyperdrive);
            });
        }};

        impactStun = new AdvancedStatusEffect("impact-stun"){{
            color = Color.valueOf("d46a36");
            speedMultiplier = 0.3f;
            buildSpeedMultiplier = 0f;
            disarm = true;
        }};

        radited = new StatusEffect("radited"){{
            color = Color.valueOf("bcff73");
            healthMultiplier = 0.9f;
            damageMultiplier = 0.7f;
            reloadMultiplier = 0.8f;
            intervalDamage = 36.4f;
            intervalDamageTime = 15f;
            transitionDamage = 20f;
            effectChance = 0.1f;
            effect = Fx.corrosionVapor;
            init(() -> {
                affinity(StatusEffects.corroded, (unit, result, time) -> {
                    unit.damagePierce(transitionDamage);
                });
            });
        }};

        leadCorroded = new StatusEffect("lead-corroded"){{
            color = Items.lead.color.cpy();
            speedMultiplier = 0.87f;
            intervalDamage = 14f;
            intervalDamageTime = 17.5f;
            transitionDamage = 18f;
            effectChance = 0.15f;
            effect = Fx.corrosionVapor;
            init(() -> {
                affinity(StatusEffects.corroded, (unit, result, time) -> {
                    unit.damage(transitionDamage);
                });
            });
        }};

        acidCorroded = new AdvancedStatusEffect("acid-corroded"){{
            color = Color.valueOf("c1f179");
            speedMultiplier = 0.8f;
            reloadMultiplier = 0.75f;
            damage = 30f / 60f;
            movementDamage = 20f / 60f;
            effectChance = 0.1f;
            effect = Fx.corrosionVapor;
        }};

        virusA = new AdvancedStatusEffect("virus-a"){{
            color = Color.valueOf("9fce5a");
            healthMultiplier = 0.95f;
            damageMultiplier = 0.9f;
            movementDamage = 5f / 60f;
            effectChance = 0.05f;
            effect = Fx.hitBulletColor;
            inflictStatus = this;
            inflictRange = 4f * 8f;
            inflictDuration = 300f;
            inflictInterval = 90f;
            inflictIntervalEffect = new WaveEffect(){{
                sizeTo = inflictRange;
                colorFrom = colorTo = color;
                strokeFrom = inflictRange / 8f / 2f;
                lifetime = inflictInterval / 2f;
                interp = Interp.fastSlow;
            }};
        }};
        virusB = new AdvancedStatusEffect("virus-b"){{
            color = Color.valueOf("9fce5a");
            healthMultiplier = 0.85f;
            damageMultiplier = 0.8f;
            speedMultiplier = 0.9f;
            damage = 5f / 60f;
            movementDamage = 10f / 60f;
            effectChance = 0.075f;
            effect = Fx.hitSquaresColor;
            inflictStatus = this;
            inflictRange = 6f * 8f;
            inflictDuration = 450f;
            inflictInterval = 105f;
            inflictIntervalEffect = new WaveEffect(){{
                sizeTo = inflictRange;
                colorFrom = colorTo = color;
                strokeFrom = inflictRange / 8f / 2f;
                lifetime = inflictInterval / 2f;
                interp = Interp.fastSlow;
            }};
        }};
        virusC = new AdvancedStatusEffect("virus-c"){{
            color = Color.valueOf("9fce5a");
            healthMultiplier = 0.7f;
            damageMultiplier = 0.55f;
            speedMultiplier = 0.75f;
            reloadMultiplier = 0.85f;
            damage = 10f / 60f;
            movementDamage = 20f / 60f;
            effectChance = 0.1f;
            effect = new MultiEffect(Fx.hitSquaresColor, Fx.hitBulletColor);
            inflictStatus = this;
            inflictRange = 8f * 8f;
            inflictDuration = 600f;
            inflictInterval = 120f;
            inflictIntervalEffect = new WaveEffect(){{
                sizeTo = inflictRange;
                colorFrom = colorTo = color;
                strokeFrom = inflictRange / 8f / 2f;
                lifetime = inflictInterval / 2f;
                interp = Interp.fastSlow;
            }};
        }};

        singularEvaporation = new StatusEffect("singular-evaporation"){{
            color = Color.valueOf("3d1f7a");
            speedMultiplier = 0.5f;
            reloadMultiplier = 0.15f;
            buildSpeedMultiplier = 0.5f;
            damage = 17.8f;
            effectChance = 0.075f;
            effect = new Effect(20f, 20f, e -> {
                Draw.color(Color.white, color, e.fin() + 0.35f);
                Lines.stroke(1.5f * e.fout(Interp.pow3Out));
                Lines.square(e.x, e.y, Mathf.randomSeed(e.id, 2f, 8f) * e.fin(Interp.pow2Out) + 6f, 45);
            });
        }};

        crystalization = new StatusEffect("crystalization"){{
            color = Color.valueOf("ff7163");
            healthMultiplier = 1.15f;
            speedMultiplier = 0.6f;
            reloadMultiplier = 0.5f;
            intervalDamage = 88f;
            intervalDamageTime = 90f;
        }};

        extinction = new StatusEffect("extinction"){{
            color = Color.valueOf("e13131");
            speedMultiplier = 0.4f;
            healthMultiplier = 0.2f;
            reloadMultiplier = 0.6f;
            damageMultiplier = 0.5f;
            damage = 3.7f;
            effect = new Effect(30f, e -> {
                color(Color.valueOf("e13131"));

                randLenVectors(e.id, 2, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.square(e.x + x, e.y + y, e.fslope() * 1.1f, 45f);
                });
            });
            effectChance = 0.1f;
        }};

        ending = new AdvancedStatusEffect("ending"){{
            color = Color.valueOf("ff0000");
            speedMultiplier = 0f;
            buildSpeedMultiplier = 0f;
            healthMultiplier = 0.25f;
            reloadMultiplier = 0.1f;
            damageMultiplier = 0.01f;
            buildSpeedMultiplier = 0.2f;
            percentDamage = 6.66f;
        }};

        warped = new StatusEffect("warped"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(effectChance)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Pal.accent;
            speedMultiplier = 0.5f;
            healthMultiplier = 5f;
            buildSpeedMultiplier = 0.2f;
            effect = Fx.none;
            effectChance = 0.02f;
        }};

        warpPower = new StatusEffect("warp-power"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(0.02f)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Pal.accent;
            healthMultiplier = 2f;
            damageMultiplier = 1.3f;
            effect = new Effect(60f, 20f, e -> {
                Draw.color(Color.white, color, e.fin() + 0.35f);
                Lines.stroke(1.5f * e.fout(Interp.pow3Out));
                Lines.square(e.x, e.y, Mathf.randomSeed(e.id, 2f, 8f) * e.fin(Interp.pow2Out) + 6f, 0);
            });
            effectChance = 0.03f;
        }};

        warpHell = new AdvancedStatusEffect("warp-hell"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(0.04f)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Color.valueOf("e13131");
            healthMultiplier = 0.33f;
            damageMultiplier = 0.67f;
            speedMultiplier = -1f;
            reloadMultiplier = 0.15f;
            buildSpeedMultiplier = 0.5f;
            dragMultiplier = 0.05f;
            damage = 13.4f;
            removeDamage = 666f;
            effectChance = 0.075f;
            effect = new Effect(30f, 20f, e -> {
                Draw.color(Color.white, color, e.fin() + 0.35f);
                Lines.stroke(1.5f * e.fout(Interp.pow3Out));
                Lines.square(e.x, e.y, Mathf.randomSeed(e.id, 2f, 8f) * e.fin(Interp.pow2Out) + 6f, 0);
            });
        }};

        shockwaveImpact = new AdvancedStatusEffect("shockwave-impact"){{
            color = Color.valueOf("cbcbcb");
            speedMultiplier = 0f;
            buildSpeedMultiplier = 0f;
            dragMultiplier = 0.2f;
            disarm = true;
        }};

        confusion = new AdvancedStatusEffect("confusion"){{
            color = statusIconColor = Color.valueOf("a2a2a2");
            statusIcon = true;
            speedMultiplier = -1f;
            buildSpeedMultiplier = 0.5f;
        }};
        suppressed = new AdvancedStatusEffect("suppressed"){{
            color = statusIconColor = Color.valueOf("bf92f9");
            statusIcon = true;
            statusIconName = "terra-supressed-effect";
            speedMultiplier = 0.6f;
            reloadMultiplier = 0.8f;
            buildSpeedMultiplier = 0.25f;
            effectChance = 0.035f;
            effect = new WaveEffect(){{
                strokeFrom = 2.4f;
                strokeTo = 0f;
                sizeFrom = 11f;
                sizeTo = 0f;
                colorFrom = color.cpy().a(0f);
                colorTo = color;
                lifetime = 60f;
            }};
        }};

        graviforce = new AdvancedStatusEffect("graviforce"){{
            color = Color.valueOf("ebb8d7");
            speedMultiplier = 0.6f;
            dragMultiplier = 2f;
            percentDamage = 0.4f;
            effectChance = 0.075f;
            effect = new Effect(35f, e -> {
                Draw.color(color, Color.white, e.fin() - 0.5f);
                randLenVectors(e.id, 2, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.square(e.x + x, e.y + y, e.fslope() * 1.1f, 45f);
                });
            });
        }};
        graviforce2 = new AdvancedStatusEffect("graviforce-lethal"){{
            color = Color.valueOf("ebb8d7");
            speedMultiplier = 0.2f;
            dragMultiplier = 10f;
            percentDamage = 8f;
            effectChance = 0.2f;
            permanent = true;
            effect = new Effect(35f, e -> {
                Draw.color(color, Color.white, e.fin() - 0.5f);
                randLenVectors(e.id, 2, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.square(e.x + x, e.y + y, e.fslope() * 1.1f, 45f);
                });
            });
        }};

        hyperdrive = new AdvancedStatusEffect("hyperdrive"){
            @Override
            public void update(Unit unit, StatusEntry entry){
                super.update(unit, entry);
                if(Mathf.chanceDelta(0.02f)){
                    Utils.lightningCircle(unit.x, unit.y, Math.max(unit.hitSize / 2f + 4f, 8f), Math.max(4, (int) unit.hitSize / 9 + 2), color);
                }
            }
            {
            color = Pal.lancerLaser;
            healthMultiplier = 0.75f;
            damageMultiplier = 1.7f;
            speedMultiplier = 1.3f;
            reloadMultiplier = 1.2f;
            buildSpeedMultiplier = 0.5f;
            damage = -0.03f;
            permanent = true;
            effectChance = 0.05f;
            effect = new Effect(20f, 20f, e -> {
                Draw.color(Color.white, color, e.fin() + 0.35f);
                Lines.stroke(1.5f * e.fout(Interp.pow3Out));
                Lines.square(e.x, e.y, Mathf.randomSeed(e.id, 2f, 8f) * e.fin(Interp.pow2Out) + 6f, 45);
            });
            init(() -> opposite(zapped));
        }};
        speedup = new AdvancedStatusEffect("speedup"){{
            color = Pal.stat;
            healthMultiplier = 0.33f;
            speedMultiplier = 0.33f;
            reloadMultiplier = 3f;
            buildSpeedMultiplier = 3f;
        }};
        anviled = new AdvancedStatusEffect("extreme-weight"){{
            color = Color.valueOf("6e6f81");
            speedMultiplier = 0.01f;
            reloadMultiplier = 0.33f;
            dragMultiplier = 100f;
        }};

        sunBurn = new StatusEffect("sun-burn"){{
            color = Color.valueOf("ffa566");
            speedMultiplier = 0.7f;
            healthMultiplier = 0.8f;
            reloadMultiplier = 0.75f;
            damage = 0.7f;
            effect = new MultiEffect(Fx.melting, Fx.burning);

            init(() -> {
                opposite(StatusEffects.wet, StatusEffects.freezing);
                affinity(StatusEffects.tarred, (unit, result, time) -> {
                    unit.damagePierce(10f);
                    Fx.burning.at(unit.x + Mathf.range(unit.bounds() / 2f), unit.y + Mathf.range(unit.bounds() / 2f));
                    result.set(sunBurn, Math.min(time + result.time, 200f));
                });
            });
        }};

        regeneration = new AdvancedStatusEffect("regeneration"){{
            color = Pal.heal;
            speedMultiplier = 1.1f;
            percentDamage = -3f;
            effectChance = 0.075f;
            effect = new Effect(35f, e -> {
                Draw.color(color, Color.white, e.fin() - 0.5f);
                randLenVectors(e.id, 2, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.square(e.x + x, e.y + y, e.fslope() * 1.1f, 45f);
                });
            });
        }};
        superRegeneration = new AdvancedStatusEffect("super-regeneration"){{
            color = Pal.heal;
            speedMultiplier = 0.8f;
            buildSpeedMultiplier = 0.75f;
            percentDamage = -9f;
            effectChance = 0.05f;
            effect = new Effect(20f, 20f, e -> {
                Draw.color(Color.white, color, e.fin() + 0.35f);
                Lines.stroke(1.5f * e.fout(Interp.pow3Out));
                Lines.square(e.x, e.y, Mathf.randomSeed(e.id, 2f, 8f) * e.fin(Interp.pow2Out) + 6f, 45);
            });
        }};

        shieldRegen = new AdvancedStatusEffect("shield-restoration"){{
            color = Pal.accent;
            shieldDamage = -0.75f;
            shieldHealCap = 1000f;
            effectChance = 0.02f;
            effect = new WaveEffect(){{
                strokeFrom = 3f;
                strokeTo = 0f;
                sizeFrom = 0f;
                sizeTo = 8f;
                colorFrom = color;
                colorTo = color.cpy().a(0.5f);
                lifetime = 90f;
            }};
        }};
        shieldDamage = new AdvancedStatusEffect("shield-destruction"){{
            color = Pal.negativeStat;
            shieldDamage = 0.75f;
            effectChance = 0.02f;
            effect = new WaveEffect(){{
                strokeFrom = 3f;
                strokeTo = 0f;
                sizeFrom = 8f;
                sizeTo = 0f;
                colorFrom = color.cpy().a(0f);
                colorTo = color;
                lifetime = 90f;
            }};
            init(() -> opposite(shieldRegen, StatusEffects.shielded));
        }};

        superboss = new AdvancedStatusEffect("superboss"){{
            color = Team.crux.color;
            damageMultiplier = 1.8f;
            healthMultiplier = 3f;
            buildSpeedMultiplier = 2f;
            permanent = true;
            boss = true;
        }};

        delta32 = new AdvancedStatusEffect("delta32"){{
            color = Pal.negativeStat;
            healthMultiplier = 0.05f;
            damageMultiplier = 0.1f;
            speedMultiplier = 0.3f;
            reloadMultiplier = 0.3f;
            buildSpeedMultiplier = 0.5f;
            //intervalDamage = 386.4f;
            //intervalDamageTime = 95f;
            percentDamage = 1.5f;
            inflictStatus = this;
            inflictRange = 10f * 8f;
            inflictDuration = 3600f;
            inflictInterval = 30f;
            inflictIntervalEffect = new WaveEffect(){{
                sizeTo = inflictRange;
                colorFrom = colorTo = color;
                strokeFrom = inflictRange / 8f / 2f;
                lifetime = inflictInterval / 2f;
                interp = Interp.fastSlow;
            }};
            permanent = true;
            init(() -> opposite(deltaImmunized));
        }};
        deltaImmunized = new AdvancedStatusEffect("delta-immunized"){{
            color = Pal.heal;
            permanent = true;
            init(() -> opposite(delta32));
        }};

        purification = new AdvancedStatusEffect("purification"){{
            color = Color.valueOf("f8d22d");
            speedMultiplier = 0.6f;
            reloadMultiplier = 0.5f;
            damage = 0.7f;
            removeDamage = 200f;
            effectChance = 0.14f;
            parentizeEffect = true;
            effect = new Effect(50f, 20f, e -> {
                color(e.color, Color.white, e.fin());
                stroke(e.fout() * 1.3f + 0.7f);
        
                randLenVectors(e.id, 1, 32f * e.fin(), 90, 7.5f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 6f + 0.5f);
                });
            });
            removeEffect = new WaveEffect(){{
                sizeTo = 100f;
                colorFrom = Color.white;
                colorTo = color;
                strokeFrom = 8f;
                lifetime = 90f;
            }};
        }};

        quantumBeam = new AdvancedStatusEffect("quantum-beam"){{
            color = Color.valueOf("7fffe2");
            speedMultiplier = 0.7f;
            dragMultiplier = 0.3f;
            percentDamage = 50f;
            effectChance = 0.01f;
            parentizeEffect = true;
            effect = applyEffect = new Effect(140f, 200f, e -> {
                color(e.color, Color.white, e.fin());
                stroke(e.fout() * 3f);
        
                randLenVectors(e.id, 1, 2f * e.fin(), 90, 0.5f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 170f + 30f);
                });
            });
        }};

        instantDeath = new AdvancedStatusEffect("instant-death"){{
            color = Color.white;
            instakill = true;
            permanent = true;
        }};

        common = new RarityStatusEffect("quality-common"){{
            color = tintColor = statusIconColor = Color.valueOf("abb1bf");
            permanent = true;
            init(() -> opposite(uncommon, rare, epic, legendary, mythical));
        }};
        uncommon = new RarityStatusEffect("quality-uncommon"){{
            color = tintColor = statusIconColor = Color.valueOf("3eec57");
            damageMultiplier = 1.2f;
            healthMultiplier = 1.15f;
            reloadMultiplier = 1.1f;
            permanent = true;
            statusIcon = true;
            statusIconName = "terra-uncommon-effect";
            init(() -> opposite(common, rare, epic, legendary, mythical));
        }};
        rare = new RarityStatusEffect("quality-rare"){{
            color = tintColor = statusIconColor = Color.valueOf("2495ff");
            damageMultiplier = 1.5f;
            healthMultiplier = 1.3f;
            reloadMultiplier = 1.25f;
            speedMultiplier = 1.2f;
            permanent = true;
            statusIcon = true;
            statusIconName = "terra-rare-effect";
            init(() -> opposite(common, uncommon, epic, legendary, mythical));
        }};
        epic = new RarityStatusEffect("quality-epic"){{
            color = tintColor = statusIconColor = Color.valueOf("c400ff");
            damageMultiplier = 1.8f;
            healthMultiplier = 1.6f;
            reloadMultiplier = 1.5f;
            speedMultiplier = 1.4f;
            buildSpeedMultiplier = 1.25f;
            permanent = true;
            statusIcon = true;
            statusIconName = "terra-epic-effect";
            init(() -> opposite(common, uncommon, rare, legendary, mythical));
        }};
        legendary = new RarityStatusEffect("quality-legendary"){{
            color = tintColor = statusIconColor = Color.valueOf("ff9500");
            damageMultiplier = 2.6f;
            healthMultiplier = 2.2f;
            reloadMultiplier = 2f;
            dragMultiplier = 2f;
            speedMultiplier = 1.75f;
            buildSpeedMultiplier = 1.5f;
            permanent = true;
            drawAura = true;
            sides = 6;
            statusIcon = true;
            statusIconName = "terra-legendary-effect";
            init(() -> opposite(common, uncommon, rare, epic, mythical));
        }};
        mythical = new RarityStatusEffect("quality-mythical"){{
            color = tintColor = statusIconColor = Color.valueOf("00ffdd");
            damageMultiplier = 5f;
            healthMultiplier = 4f;
            reloadMultiplier = 3.5f;
            dragMultiplier = 3f;
            speedMultiplier = 2f;
            buildSpeedMultiplier = 2f;
            //boss = true; //don't scare players
            permanent = true;
            drawAura = true;
            sides = 8;
            statusIcon = true;
            statusIconName = "terra-mythical-effect";
            init(() -> opposite(common, uncommon, rare, epic, legendary));
        }};
    }
}
