package terra.world.blocks;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import arc.util.io.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.logic.*;
import mindustry.ui.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

public class ShieldBreaker extends Block {
    public float radius = 800f;
    //how long in "charges up" when powered
    public float warmupTime = 60f * 5f;
    //how long shields will be dilasbled
    public float blockTime = 60f * 30f;
    //how long block cools down after success
    public float cooldownTime = 60f * 100f;
    //if true self destructs after disabling shields and don't enable them after
    public boolean selfDestruct = false;
    //if set overrides targeted blocks from BaseShield types to targeted
    public @Nullable Block targetOverride = null;
    public String heatSuffix = "-heat";
    public Color heatColor = Pal.turretHeat;
    public TextureRegion heatRegion;
    public Effect activateEffect = Fx.shockwave;

    public ShieldBreaker(String name){
        super(name);

        hasPower = true;
        update = solid = true;
        rebuildable = false;
        allowedInPayloads = false;
    }

    @Override
    public void load(){
        super.load();
        heat = Core.atlas.find(name + heatRegion);
    }

    @Override
    public void init(){
        super.init();
        updateClipRadius(radius);
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        super.drawPlace(x, y, rotation, valid);
        Drawf.dashCircle(x * tilesize + offset, y * tilesize + offset, radius, player.team().color);
    }

    public boolean isValidTarget(Building build){
        return targetOverride != null ? build.block == targetOverride : build.block instanceof BaseShield;
    }

    public class ShieldBreakerBuild extends Building {
        public float warmup;
        public float blockTimer;
        public float cooldown;
        public boolean active;
        public Seq<Building> disabledBuilds = new Seq<>();

        @Override
        public void updateTile(){
            if(cooldown > 0f){
                cooldown -= delta();
                return;
            }

            if(active){
                blockTimer -= delta();
                for(int i = disabledBuilds.size - 1; i >= 0; i--){
                    Building b = disabledBuilds.get(i);
                    if(b == null || !b.isValid()){
                        disabledBuilds.remove(i);
                    }else{
                        b.control(LAccess.enabled, 0, 0, 0, 0);
                    }
                }

                if(blockTimer <= 0f){
                    restoreBuilds();
                    active = false;
                    cooldown = cooldownTime;
                }
                return;
            }

            if(efficiency > 0f){
                warmup += delta() * efficiency;
                if(warmup >= warmupTime){
                    activate();
                }
            }else{
                warmup = Math.max(0f, warmup - delta());
            }
        }

        public void activate(){
            warmup = 0f;
            disabledBuilds.clear();

            indexer.eachBlock(null, x, y, radius, b -> b.team != team && isValidTarget(b), b -> {
                b.control(LAccess.enabled, 0, 0, 0, 0);
                disabledBuilds.add(b);
            });

            if(activateEffect != null && activateEffect != Fx.none){
                activateEffect.at(x, y, radius, team.color);
            }

            if(selfDestruct){
                disabledBuilds.clear();
                kill();
            }else{
                active = true;
                blockTimer = blockTime;
            }
        }

        public void restoreBuilds(){
            for(Building b : disabledBuilds){
                if(b != null && b.isValid()){
                    b.control(LAccess.enabled, 1, 0, 0, 0);
                }
            }
            disabledBuilds.clear();
        }

        @Override
        public void onRemoved(){
            if(!selfDestruct && active){
                restoreBuilds();
            }
            super.onRemoved();
        }

        @Override
        public void draw(){
            super.draw();

            if(heatRegion.found()){
                float heat = active ? 1f : (cooldown > 0f ? cooldown / cooldownTime : warmup / warmupTime);
                if(heat > 0.001f){
                    Draw.color(heatColor, Mathf.clamp(heat));
                    Draw.blend(Blending.additive);
                    Draw.rect(heatRegion, x, y);
                    Draw.blend();
                    Draw.color();
                }
            }
        }

        @Override
        public void drawSelect(){
            super.drawSelect();
            Drawf.dashCircle(x, y, radius, team.color);
        }

        @Override
        public void write(Writes write){
            super.write(write);
            write.f(warmup);
            write.f(blockTimer);
            write.f(cooldown);
            write.bool(active);
            write.i(disabledBuilds.size);
            for(Building b : disabledBuilds){
                write.i(b != null && b.isValid() ? b.pos() : -1);
            }
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            warmup = read.f();
            blockTimer = read.f();
            cooldown = read.f();
            active = read.bool();
            int count = read.i();
            disabledBuilds.clear();
            for(int i = 0; i < count; i++){
                int pos = read.i();
                if(pos != -1){
                    Building b = world.build(pos);
                    if(b != null){
                        disabledBuilds.add(b);
                    }
                }
            }
        }
    }
}
