package terra.world.blocks;

import arc.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import arc.util.io.*;
import mindustry.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.units.*;
import mindustry.world.consumers.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

public class AdvancedRepairTurret extends RepairTurret{
    public boolean targetBlocks = false;
    public boolean targetUnits = true;
    protected static final Rect rect = new Rect();
    public @Nullable ItemStack[] boostItems;
    public float phaseUseTime = 350f;
    public float phaseBoost = 0.5f;
    public Color phaseColor = Pal.techBlue;
    public Color phaseTopColor = Color.white;
    protected @Nullable ConsumeItems itemConsumer;
    public int timerBoost = timers++;

    public AdvancedRepairTurret(String name){
        super(name);
    }

    @Override
    public void init(){
        if(boostItems != null && boostItems.length > 0){
            hasItems = true;
            itemConsumer = new ConsumeItems(boostItems);
            itemConsumer.boost();
            itemConsumer.update(false);
            consume(itemConsumer);
        }
        super.init();
    }

    @Override
    public void setStats(){
        super.setStats();
        if(boostItems != null && boostItems.length > 0){
            stats.remove(Stat.booster);
            if(acceptCoolant){
                //stats.remove(Stat.booster);
                stats.add(Stat.booster, StatValues.speedBoosters(Core.bundle.get("bar.strength"), coolantUse, coolantMultiplier, true, this::consumesLiquid));
            }
            stats.add(Stat.booster, StatValues.itemBoosters("+{0} " + Stat.repairSpeed.localized() + StatUnit.perSecond.localized(), phaseUseTime, phaseBoost * 60f, 0f, boostItems));
        }
    }

    public class AdvancedRepairPointBuild extends RepairPointBuild{
        public Healthc target2;
        public float phaseHeat;
        public float effectTimer;

        @Override
        public void updateTile(){
            boolean boostAvailable = itemConsumer != null && itemConsumer.efficiency(this) > 0f;
            phaseHeat = Mathf.lerpDelta(phaseHeat, Mathf.num(boostAvailable), 0.1f);

            if(boostAvailable && timer(timerBoost, phaseUseTime / timeScale) && efficiency > 0f){
                itemConsumer.trigger(this);
            }

            float hitSize = target2 instanceof Sized s ? s.hitSize() : 0f;
            if(target2 != null && (
                target2.dead() ||
                target2.dst(this) - hitSize / 2f > repairRadius ||
                target2.health() >= target2.maxHealth()
            )){
                target2 = null;
            }

            if(target2 == null){
                offset.setZero();
            }

            boolean healed = false;
            float speedBoost = phaseBoost * phaseHeat;
            float multiplier = 1f;
            if(acceptCoolant){
                multiplier = 1f + liquids.current().heatCapacity * coolantMultiplier * optionalEfficiency;
            }

            if(target2 != null && efficiency > 0f){
                float angle = Angles.angle(x, y, target2.x() + offset.x, target2.y() + offset.y);
                if(Angles.angleDist(angle, rotation) < 30f){
                    healed = true;
                    target2.heal((repairSpeed + speedBoost) * strength * edelta() * multiplier);
                }
                rotation = Mathf.slerpDelta(rotation, angle, 0.5f * efficiency * timeScale);
            }

            //create heal effect periodically
            if(healed && target2 instanceof Building b && b.damaged() && (effectTimer += Time.delta) >= 20){
                Fx.healBlockFull.at(b.x, b.y, 0f, laserColor.cpy().lerp(phaseColor, phaseHeat), b.block);
                effectTimer = 0f;
            }

            strength = Mathf.lerpDelta(strength, healed ? 1f : 0f, 0.08f * Time.delta);

            if(timer(timerTarget, 20)){
                AdvancedRepairTurret.rect.setSize(repairRadius * 2).setCenter(x, y);
                target2 = null;
                if(targetUnits){
                    target2 = Units.closest(team, x, y, repairRadius, Unit::damaged);
                }
                if(target2 == null && targetBlocks){
                    target2 = Units.findAllyTile(team, x, y, repairRadius, Building::damaged);
                }
            }
        }

        @Override
        public void draw(){
            Draw.rect(baseRegion, x, y);

            Draw.z(Layer.turret);
            Drawf.shadow(region, x - (size / 2f), y - (size / 2f), rotation - 90);
            Draw.rect(region, x, y, rotation - 90);

            Color beamLaserColor = Tmp.c1.set(laserColor).lerp(phaseColor, phaseHeat);
            Color beamTopColor = Tmp.c2.set(laserTopColor).lerp(phaseTopColor, phaseHeat);

            Sized sizedTarget = target2 instanceof Sized s ? s : null;

            drawBeam(x, y, rotation, length, id, sizedTarget, team, strength,
                pulseStroke, pulseRadius, beamWidth, lastEnd, offset,
                beamLaserColor, beamTopColor,
                laser, laserEnd, laserTop, laserTopEnd);
        }

        @Override
        public boolean shouldAmbientSound(){
            return target2 != null && efficiency > 0f;
        }

        @Override
        public boolean shouldConsume(){
            return target2 != null && enabled;
        }

        @Override
        public void write(Writes write){
            super.write(write);
            write.f(phaseHeat);
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            if(revision >= 2){
                phaseHeat = read.f();
            }
        }

        @Override
        public byte version(){
            return 2;
        }
    }
}
