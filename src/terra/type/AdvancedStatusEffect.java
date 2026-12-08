package terra.type;

import arc.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import mindustry.*;
import mindustry.content.*;
import mindustry.ctype.*;
import mindustry.type.*;
import mindustry.entities.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.graphics.MultiPacker.*;
import mindustry.world.meta.*;

import static mindustry.Vars.tilesize;

public class AdvancedStatusEffect extends StatusEffect{
    public static final Stat dragStat = new Stat("terra-drag");
    public static final Stat removeDamag = new Stat("removedamage", StatCat.function);
    public static final Stat removeHeal = new Stat("removeheal", StatCat.function);
    public static final Stat shieldDamag = new Stat("shielddamage", StatCat.function);
    public static final Stat shieldHeal = new Stat("shieldheal", StatCat.function);
    public static final Stat shieldCap = new Stat("shieldhealcap", StatCat.function);
    public static final Stat movementDamag = new Stat("movementdamage", StatCat.function);
    public static final Stat movementHeal = new Stat("movementheal", StatCat.function);

    public static final Stat inflictStatusStat = new Stat("inflictstatus", StatCat.function);
    public static final Stat inflictStatusDurationStat = new Stat("inflictstatusduration", StatCat.function);
    public static final Stat inflictIntervalStat = new Stat("inflictinterval", StatCat.function);
    public static final Stat inflictRangeStat = new Stat("inflictrange", StatCat.function);
    
    public static final Stat disarmStat = new Stat("terra-disarm", StatCat.general);
    public static final Stat permanentStat = new Stat("terra-permanent", StatCat.general);
    public static final Stat instantDeath = new Stat("instantdeath", StatCat.general);
    public static final Stat bossStat = new Stat("terra-boss", StatCat.general);
    //Damage in percent from unit max health per second.
    public float percentDamage;
    //Damage dealt when status removed.
    public float removeDamage;
    //Shield damage per tick.
    public float shieldDamage;
    //Damage dealt when moving.
    public float movementDamage;
    //Incresing or decreasing effectChance when moving.
    public float effectChanceMoveIncrease;
    //How much can shield regenerate.
    public float shieldHealCap = 500f;
    //How long shield will not regenerate after shield breaks, in ticks.
    public float shieldHealCooldown = 20f;
    //How much shield regenerate after shield breaks. If -1 calculates automaticly.
    public float shieldAfterbreakHeal = -1f;
    //How much shield regeneration will be reduced after shield breaks. Values greater than 1 will increase regeneration. Only works if shieldAfterbreakHeal < 0.
    public float shieldAfterbreakPenalty = 0.75f;
    //Effect when status removed.
    public Effect removeEffect = Fx.none;
    
    //When true, draws an icon above the affected unit.
    public boolean statusIcon = false;
    //Tint color of icon.
    public Color statusIconColor = Color.white.cpy();
    //I think description unnecessary here.
    public float statusIconLayer = Layer.effect;
    //Second layer used when flying unit have lowAltitude = false.
    public float statusIconLayerHight = Layer.flyingUnit + 5f;
    //Name of the texture region used as the status icon.
    public String statusIconName = "terra-question-effect";
    
    //Status effect that inflicts to nearby units.
    public StatusEffect inflictStatus;
    //Range of status inflict.
    public float inflictRange = 80f;
    //How long inflict status stays.
    public float inflictDuration = 600f;
    //If inflict status inflicting units on the same team.
    public boolean inflictSameTeam = true;
    //In how many ticks inflict will occur.
    public float inflictInterval = 60f;
    //Effect when inflict happening.
    public Effect inflictIntervalEffect = Fx.none;
    //Effect on inflicted unit.
    public Effect inflictEffect = Fx.none;
    //If true inflict effect will folow inflicted unit.
    public boolean parentizeInflictEffect = false;
    //If true inflict effect will use inflict status color instead of parent color.
    public boolean inflictEffectStatusColor = true;
    
    //When true, any unit will die instantly.
    public boolean instakill = false;
    //When true, unit will be considered as a boss and will have boss healthbar.
    public boolean boss = false;
    
    protected ObjectFloatMap<Unit> shieldTimer = new ObjectFloatMap<>();
    protected ObjectFloatMap<Unit> inflictTimer = new ObjectFloatMap<>();

    public AdvancedStatusEffect(String name){
        super(name);
        allDatabaseTabs = true;
    }

    @Override
    public void setStats(){
        super.setStats();
        if(dragMultiplier != 1) stats.addMultModifier(dragStat, dragMultiplier);
        if(percentDamage > 0) stats.add(Stat.damage, percentDamage + "%" + StatUnit.perSecond.localized());
        if(percentDamage < 0) stats.add(Stat.healing, -percentDamage + "%" + StatUnit.perSecond.localized());
        if(removeDamage > 0) stats.add(removeDamag, removeDamage);
        if(removeDamage < 0) stats.add(removeHeal, -removeDamage);
        if(shieldDamage > 0) stats.add(shieldDamag, shieldDamage * 60f, StatUnit.perSecond);
        if(shieldDamage < 0){
            stats.add(shieldHeal, -shieldDamage * 60f, StatUnit.perSecond);
            stats.add(shieldCap, shieldHealCap);
        }
        if(movementDamage > 0) stats.add(movementDamag, movementDamage * 60f, StatUnit.perSecond);
        if(movementDamage < 0) stats.add(movementHeal, -movementDamage * 60f, StatUnit.perSecond);
        if(inflictStatus != null){
            stats.add(inflictStatusStat, (inflictStatus.hasEmoji() ? inflictStatus.emoji() : "") + "[accent]" + inflictStatus.localizedName + "[]");
            stats.add(inflictStatusDurationStat, inflictDuration / 60f, StatUnit.seconds);
            stats.add(inflictIntervalStat, inflictInterval / 60f, StatUnit.perSecond);
            stats.add(inflictRangeStat, inflictRange / tilesize, StatUnit.blocks);
        }
        if(disarm) stats.add(disarmStat, disarm);
        if(permanent) stats.add(permanentStat, permanent);
        if(instakill) stats.add(instantDeath, instakill);
        if(boss) stats.add(bossStat, boss);
    }

    @Override
    public void draw(Unit unit){
        super.draw(unit);
        if(!statusIcon || Vars.headless) return;
        TextureRegion icon = Core.atlas.find(statusIconName);
        if(!icon.found()) return;
        int index = 0;
        for(StatusEffect effect : Vars.content.statusEffects()){
            if(effect == this) break;
            if(effect instanceof AdvancedStatusEffect ase
                && ase.statusIcon
                && unit.hasEffect(ase)
                && Core.atlas.find(ase.statusIconName).found()){
                index++;
            }
        }

        float x = unit.x + unit.hitSize / 2f + index * (icon.width / tilesize) * 1.35f;
        float y = unit.y + unit.hitSize / 2f;
        float layer = (unit.isFlying() && !unit.type.lowAltitude) ? statusIconLayerHight : statusIconLayer;
        float prevZ = Draw.z();
        Draw.z(layer);
        Draw.color(statusIconColor);
        Draw.rect(icon, x, y);
        Draw.color();
        Draw.z(prevZ);
    }

    @Override
    public void update(Unit unit, StatusEntry entry){
        float oldChance = effectChance;
        if(effectChanceMoveIncrease != 0f && unit.vel.len() > 0.1f){
            effectChance += effectChanceMoveIncrease;
        }
        super.update(unit, entry);
        effectChance = oldChance;
        if(percentDamage > 0){
            unit.damageContinuousPierce(unit.maxHealth * ((percentDamage / 100f) / 60));
        }else if(percentDamage < 0){ //heal unit
            unit.heal(unit.maxHealth * (-1f * ((percentDamage / 100f) / 60)) * Time.delta);
        }
        
        if(shieldDamage > 0 && unit.shield > 0){
            unit.shield = Math.max(0, unit.shield - shieldDamage * Time.delta);
        }else if(shieldDamage < 0 && unit.shield < shieldHealCap){
            if(unit.shield > 0){
                shieldTimer.remove(unit, 0f);
                unit.shield = Math.min(shieldHealCap, unit.shield + (-shieldDamage) * Time.delta);
            }else{
                if(!shieldTimer.containsKey(unit)){
                    shieldTimer.put(unit, shieldHealCooldown);
                }

                float t = shieldTimer.get(unit, 0f);
                if(t > 0f){
                    t -= Time.delta;
                    if(t <= 0f){
                        if(shieldAfterbreakHeal < 0f){
                            unit.shield = Math.min(shieldHealCap, unit.shield + (((-shieldDamage) * shieldHealCooldown) * Math.max(0, shieldAfterbreakPenalty)));
                        }else{
                            unit.shield = Math.min(shieldHealCap, unit.shield + shieldAfterbreakHeal);
                        }
                        shieldTimer.remove(unit, 0f);
                    }else{
                        shieldTimer.put(unit, t);
                    }
                }
            }
        }
        
        if(movementDamage > 0 && unit.vel.len() > 0.1f){
            unit.damageContinuousPierce(movementDamage);
        }else if(movementDamage < 0 && unit.vel.len() > 0.1f){ //heal unit
            unit.heal(-1 * movementDamage * Time.delta);
        }

        if(inflictStatus != null){
            float t = inflictTimer.get(unit, inflictInterval);
            if(t <= 0f){
                if(inflictSameTeam){
                    Units.nearby(unit.team, unit.x, unit.y, inflictRange, u -> {
                        if(u != unit && !u.hasEffect(inflictStatus)){
                            u.apply(inflictStatus, inflictDuration);
                            if(inflictEffect != Fx.none && !Vars.headless && !u.inFogTo(Vars.player.team())){
                                inflictEffect.at(u.x, u.y, 0, inflictEffectStatusColor ? inflictStatus.color : color, parentizeInflictEffect ? u : null);
                            }
                        }
                    });
                }else{
                    Units.nearbyEnemies(unit.team, unit.x, unit.y, inflictRange, u -> {
                        if(!u.hasEffect(inflictStatus)){
                            u.apply(inflictStatus, inflictDuration);
                            if(inflictEffect != Fx.none && !Vars.headless && !u.inFogTo(Vars.player.team())){
                                inflictEffect.at(u.x, u.y, 0, inflictEffectStatusColor ? inflictStatus.color : color, parentizeInflictEffect ? u : null);
                            }
                        }
                    });
                }
                if(inflictIntervalEffect != Fx.none && !Vars.headless){
                    inflictIntervalEffect.at(unit.x, unit.y, 0, color, parentizeEffect ? unit : null);
                }
                t = inflictInterval;
            } else {
                t -= Time.delta;
            }
            inflictTimer.put(unit, t);
        }

        if(boss && unit.team == Vars.state.rules.waveTeam){
            if(!Vars.state.teams.bosses.contains(unit)){
                Vars.state.teams.bosses.add(unit);
            }
        }
        
        if(instakill) unit.kill();
    }

    @Override
    public void onRemoved(Unit unit){
        super.onRemoved(unit);
        inflictTimer.remove(unit, 0f);
        shieldTimer.remove(unit, 0f);
        if(removeDamage > 0){
            unit.damagePierce(removeDamage);
        }else if(removeDamage < 0){ //heal unit
            unit.heal(-1f * removeDamage);
        }
        if(!Vars.headless && removeEffect != Fx.none && !unit.inFogTo(Vars.player.team())){
            removeEffect.at(unit.x, unit.y, 0, color, parentizeEffect ? unit : null);
        }
    }
}
