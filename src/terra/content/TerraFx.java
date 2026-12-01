package terra.content;

import arc.Core;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.Rand;
import arc.math.geom.Position;
import arc.math.geom.Vec2;
import arc.scene.ui.layout.Scl;
import arc.struct.IntMap;
import arc.util.*;
import arc.func.Floatp;
import mindustry.content.Fx;
import mindustry.entities.Effect;
import mindustry.entities.effect.MultiEffect;
import mindustry.graphics.*;
import mindustry.type.UnitType;
import mindustry.ui.Fonts;
import terra.graphics.*;

import java.util.Arrays;

import static arc.graphics.g2d.Draw.rect;
import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;
import static arc.graphics.g2d.Fill.*;
import static arc.math.Angles.randLenVectors;
import static mindustry.Vars.state;
import static mindustry.Vars.tilesize;

public class TerraFx {
    private static final Rand rand = new Rand();
    private static float percent = 0;
    public static final Effect
    endRegenDisable = new Effect(30f, e -> {
        color(Color.valueOf("f53036"));
        Fill.square(e.x, e.y, 2.5f * Interp.pow2In.apply(e.fslope()), 45f);
    }),
    devastatorEject = new Effect(45f, 300f, e -> {
        rand.setSeed(e.id);
        Draw.color(Color.white, TerraPal.violetFront, e.fin());
        stroke(1.5f * e.fout());
    
        randLenVectors(e.id, 9, 16f * e.fin(), 90, 7.5f, (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 6f + 0.5f);
        });
    }),
    redExplosion = new Effect(26, e -> {
        color(TerraPal.redFront);
        e.scaled(6, i -> {
            stroke(3f * i.fout());
            Lines.circle(e.x, e.y, 3f + i.fin() * 15f);
        });
        color(Pal.darkerGray);
        randLenVectors(e.id, 5, 2f + 23f * e.finpow(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
        });
        color(TerraPal.redBack);
        stroke(e.fout());

        randLenVectors(e.id + 1, 4, 1f + 23f * e.finpow(), (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + e.fout() * 3f);
        });
        Drawf.light(e.x, e.y, 45f, TerraPal.redBack, 0.8f * e.fout());
    }),
    acidExplosion = new Effect(50, e -> {
        color(TerraPal.limeFront);
        e.scaled(6, i -> {
            stroke(3f * i.fout());
            Lines.circle(e.x, e.y, 3f + i.fin() * 15f);
        });
        color(TerraPal.limeBack);
        randLenVectors(e.id, 9, 2f + 23f * e.finpow(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
        });
        Drawf.light(e.x, e.y, 45f, TerraPal.limeFront, 0.8f * e.fout());
    }),
    acidExplosionBig = new Effect(60, e -> {
        color(TerraPal.limeFront);
        e.scaled(6, i -> {
            stroke(3f * i.fout());
            Lines.circle(e.x, e.y, 3f + i.fin() * 45f);
        });
        color(TerraPal.limeBack);
        randLenVectors(e.id, 18, 2f + 23f * e.finpow(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fout() * 9f + 0.5f);
        });
        randLenVectors(e.id + 1, 6, 1f + 23f * e.finpow(), (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + e.fout() * 3f);
        });
        Drawf.light(e.x, e.y, 55f, TerraPal.limeFront, 0.8f * e.fout());
    }),
    acidExplosionAlt = new Effect(50, e -> {
        color(TerraPal.limeFront);
        e.scaled(6, i -> {
            stroke(3f * i.fout());
            Lines.circle(e.x, e.y, 3f + i.fin() * 15f);
        });
        randLenVectors(e.id, 5, 2f + 23f * e.finpow(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
        });
        color(TerraPal.limeBack);
        randLenVectors(e.id + 7, 3, 2f + 23f * e.finpow(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fout() * 5f + 0.5f);
        });
        Drawf.light(e.x, e.y, 45f, TerraPal.limeFront, 0.8f * e.fout());
    }),
    smokeRise = new Effect(150f, 150f, e -> {
        color(Color.gray, Tmp.c2.set(Pal.darkishGray).a(0f), e.fin());
        float size = 7f + e.fin()*8f;
        rect("circle", e.x+e.fin()*26f, e.y+e.fin() * 30f, size, size);
    }),
    arcSmoke = new Effect(100f, 80f, e -> {
        rand.setSeed(e.id);

        Draw.color(Pal.darkerGray, Pal.darkishGray, e.fin(Interp.sineIn));
        Draw.alpha(e.fout() * 0.7f);
        float angle = 135f + (Mathf.sin(e.fin(Interp.pow2Out) * 2f) * rand.range(20f)) + rand.range(10f);
        float len = e.fin(Interp.pow2Out) * 40f * rand.random(0.8f, 1.3f);
        Fill.circle(e.x + Angles.trnsx(angle, len), e.y + Angles.trnsy(angle, len), (1.5f + e.fin(Interp.sineIn) * 5f) * rand.random(0.8f, 1.3f));
    }).layer(111f),
    arcVapor = new Effect(110f, e -> {
        Draw.color(Pal.darkerGray, Pal.darkishGray, e.fin(Interp.sineIn));
        Draw.alpha(e.foutpow());

        randLenVectors(e.id, 3, 2f + e.finpow() * 11f, (x, y) -> {
            Fill.circle(e.x + x, e.y + y, 0.6f + e.fin() * 5f);
        });
    }).layer(111f),

    dooropenHuge = new Effect(10, e -> {
        stroke(e.fout() * 1.6f);
        Lines.square(e.x, e.y, 12 + e.fin() * 2f);
    }),
    doorcloseHuge = new Effect(10, e -> {
        stroke(e.fout() * 1.6f);
        Lines.square(e.x, e.y, 12 + e.fout() * 2f);
    }),

    dooropenGiga = new Effect(10, e -> {
        stroke(e.fout() * 1.6f);
        Lines.square(e.x, e.y, 16 + e.fin() * 2f);
    }),
    doorcloseGiga = new Effect(10, e -> {
        stroke(e.fout() * 1.6f);
        Lines.square(e.x, e.y, 16 + e.fout() * 2f);
    }),

    fuseShoot = new Effect(12f, e -> {
        color(Color.white, e.color, e.fin());
        stroke(e.fout() * 1.2f + 0.5f);

        randLenVectors(e.id, 7, 25f * e.finpow(), e.rotation, 50f, (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fin() * 5f + 2f);
        });
    }),

    smallCharge = new Effect(30, e -> {
        color(e.color);
        randLenVectors(e.id, 10, 30f * e.fout(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fin() * 2f);
            Drawf.light(e.x + x, e.y + y, e.fin() * 10f, e.color, 0.7f);
        });
        Fill.circle(e.x, e.y, e.fin() * 4f);
        Drawf.light(e.x, e.y, e.fin() * 40f, e.color, 0.7f);
    }),

    shootRing = new Effect(30, e -> {
        Draw.z(Layer.effect);
        Draw.color(e.color, e.fout());
        Tmp.v1.trns(e.rotation, e.fin() * 15f);
        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.4f * e.fin() + 0.1f, 7, 14, e.rotation);
        Lines.stroke(2f * e.fout());
    }),
    shootRing2 = new Effect(30, e -> {
        Draw.z(Layer.effect);
        Draw.color(e.color, e.fout());
        Tmp.v1.trns(e.rotation, e.fin() * 20f);
        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
        Tmp.v2.trns(e.rotation, e.fin() * 10f);
        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
        Lines.stroke(2f * e.fout());
    }),

    circleFadeSmall = new Effect(30f, 100f, e -> {
        float circleRad = 5f + e.finpow() * 17f;
        color(e.color, e.foutpow());
        Fill.circle(e.x, e.y, circleRad);
    }).layer(Layer.bullet + 2f),
    circleFade = new Effect(40f, 100f, e -> {
        float circleRad = 10f + e.finpow() * 20f;
        color(e.color, e.foutpow());
        Fill.circle(e.x, e.y, circleRad);
    }).layer(Layer.bullet + 2f),
    circleFadeBig = new Effect(50f, 100f, e -> {
        float circleRad = 15f + e.finpow() * 23f;
        color(e.color, e.foutpow());
        Fill.circle(e.x, e.y, circleRad);
    }).layer(Layer.bullet + 2f),
    
    hitSpark = new Effect(45, e -> {
        color(e.color, Color.white, e.fout() * 0.3f);
        stroke(e.fout() * 1.6f);

        rand.setSeed(e.id);
        randLenVectors(e.id, 8, e.finpow() * 20f, (x, y) -> {
            float ang = Mathf.angle(x, y);
            lineAngle(e.x + x, e.y + y, ang, e.fout() * rand.random(1.95f, 4.25f) + 1f);
        });
    }),
    
    hitSparkLarge = new Effect(40, e -> {
        color(e.color, Color.white, e.fout() * 0.3f);
        stroke(e.fout() * 1.6f);

        rand.setSeed(e.id);
        randLenVectors(e.id, 18, e.finpow() * 27f, (x, y) -> {
            float ang = Mathf.angle(x, y);
            lineAngle(e.x + x, e.y + y, ang, e.fout() * rand.random(4, 8) + 2f);
        });
    }),
    
    circleOut = new Effect(60f, 500f, e -> {
        Lines.stroke(2.5f * e.fout(), e.color);
        Lines.circle(e.x, e.y, e.rotation * e.fin(Interp.pow3Out));
    }),

    chainLightning = new Effect(15f, 300f, e -> {
        if(!(e.data instanceof VisualLightningHolder)) return;
        VisualLightningHolder p = (VisualLightningHolder) e.data;

        int seed = e.id;
        //get the start and ends of the lightning, then the distance between them
        float tx = Tmp.v1.set(p.start()).x, ty = Tmp.v1.y, dst = Mathf.dst(Tmp.v2.set(p.end()).x, Tmp.v2.y, tx, ty);


        Tmp.v3.set(p.end()).sub(p.start()).nor();
        float normx = Tmp.v3.x, normy = Tmp.v3.y;

        rand.setSeed(seed);

        float arcWidth = rand.range(dst * p.arc());

        seed = e.id - (int) e.time;

        float angle = Tmp.v1.angleTo(Tmp.v2);

        Floatp arcX = () -> Mathf.sinDeg(percent * 180) * arcWidth;

        //range of lightning strike's vary depending on turret
        float range = p.segLength();
        int links = Mathf.ceil(dst / p.segLength());
        float spacing = dst / links;

        Lines.stroke(p.width() * e.fout());
        Draw.color(Color.white, e.color, e.finpow());
        Fill.circle(Tmp.v2.x, Tmp.v2.y, p.width() * e.fout()/2);

        //begin the line
        Lines.beginLine();

        Lines.linePoint(Tmp.v1.x, Tmp.v1.y);
        float lastx = Tmp.v1.x, lasty = Tmp.v1.y;

        for(int i = 0; i < links; i++){
            float nx, ny;
            if(i == links - 1){
                //line at end
                nx = Tmp.v2.x;
                ny = Tmp.v2.y;
            }else{
                float len = (i + 1) * spacing;
                rand.setSeed(seed + i);
                Tmp.v3.trns(rand.random(360), range/2);
                percent = ((float) (i + 1))/links;

                nx = tx + normx * len + Tmp.v3.x + Tmp.v4.set(0, arcX.get()).rotate(angle).x;
                ny = ty + normy * len + Tmp.v3.y + Tmp.v4.y;
            }

            Drawf.light(lastx, lasty, nx, ny, Lines.getStroke(), Draw.getColor(), Draw.getColor().a);
            lastx = nx;
            lasty = ny;
            Lines.linePoint(nx, ny);
        }

        Lines.endLine();
    }),

    crossBlastArrow45 = new Effect(65, 140, e -> {
        color(e.color, Color.white, e.fout() * 0.55f);
        Drawf.light(e.x, e.y, e.fout() * 70, e.color, 0.7f);

        e.scaled(10f, i -> {
            stroke(1.35f * i.fout());
            Fill.circle(e.x, e.y, 49 * i.finpow());
        });

        rand.setSeed(e.id);
        float sizeDiv = 138;
        float randL = rand.random(sizeDiv);

        float f = Mathf.curve(e.fin(), 0, 0.05f);

        for (int i = 0; i < 4; i++) {
            Tmp.v1.trns(45 + i * 90, 66);
            arrow(e.x + Tmp.v1.x, e.y + Tmp.v1.y, 27.5f * (e.fout() * 3f + 1) / 4 * e.fout(Interp.pow3In), (sizeDiv + randL) * f * e.fout(Interp.pow3), -randL / 6f * f, i * 90 + 45);
        }
    }),
    
    jumpTrail = new Effect(120f, 5000, e -> {
        if (!(e.data instanceof UnitType)) return;
        UnitType type = e.data();
        color(type.engineColor == null ? e.color : type.engineColor);

        if (type.engineLayer > 0) Draw.z(type.engineLayer);
        else Draw.z((type.lowAltitude ? Layer.flyingUnitLow : Layer.flyingUnit) - 0.001f);

        for (int index = 0; index < type.engines.size; index++) {
            UnitType.UnitEngine engine = type.engines.get(index);

            if (Angles.angleDist(engine.rotation, -90) > 75) return;
            float ang = Mathf.slerp(engine.rotation, -90, 0.75f);

            //noinspection SuspiciousNameCombination
            Tmp.v1.trns(e.rotation, engine.y, -engine.x);

            e.scaled(80, i -> {
                tri(i.x + Tmp.v1.x, i.y + Tmp.v1.y, engine.radius * 1.5f * i.fout(Interp.slowFast), 3000 * engine.radius / (type.engineSize + 4), i.rotation + ang - 90);
                Fill.circle(i.x + Tmp.v1.x, i.y + Tmp.v1.y, engine.radius * 1.5f * i.fout(Interp.slowFast));
            });

            randLenVectors(e.id + index, 22, 400 * engine.radius / (type.engineSize + 4), e.rotation + ang - 90, 0f, (x, y) -> lineAngle(e.x + x + Tmp.v1.x, e.y + y + Tmp.v1.y, Mathf.angle(x, y), e.fout() * 60));
        }

        Draw.color();
        Draw.mixcol(e.color, 1);
        Draw.rect(type.fullIcon, e.x, e.y, type.fullIcon.width * e.fout(Interp.pow2Out) * Draw.scl * 1.2f, type.fullIcon.height * e.fout(Interp.pow2Out) * Draw.scl * 1.2f, e.rotation - 90f);
        Draw.reset();
    }),

    jumpTrailOut = new Effect(120f, 200, e -> {
        if (!(e.data instanceof UnitType)) return;
        UnitType type = e.data();
        color(type.engineColor == null ? e.color : type.engineColor);

        if (type.engineLayer > 0) Draw.z(type.engineLayer);
        else Draw.z((type.lowAltitude ? Layer.flyingUnitLow : Layer.flyingUnit) - 0.001f);

        Tmp.v2.trns(e.rotation, 2300);

        for (int index = 0; index < type.engines.size; index++) {
            UnitType.UnitEngine engine = type.engines.get(index);

            if (Angles.angleDist(engine.rotation, -90) > 75) return;
            float ang = Mathf.slerp(engine.rotation, -90, 0.75f);

            //noinspection SuspiciousNameCombination
            Tmp.v1.trns(e.rotation, engine.y, -engine.x).add(Tmp.v2);

            rand.setSeed(e.id);
            e.scaled(80, i -> {
                tri(i.x + Tmp.v1.x, i.y + Tmp.v1.y, engine.radius * 3f * i.fout(Interp.slowFast), 2300 + rand.range(120), i.rotation + ang - 90);
                Fill.circle(i.x + Tmp.v1.x, i.y + Tmp.v1.y, engine.radius * 3f * i.fout(Interp.slowFast));
            });

            randLenVectors(e.id + index, 42, 2330, e.rotation + ang - 90, 0f, (x, y) -> lineAngle(e.x + x + Tmp.v1.x, e.y + y + Tmp.v1.y, Mathf.angle(x, y), e.fout() * 60));
        }
    });
    
    public interface VisualLightningHolder{
        Vec2 start();

        Vec2 end();

        float width();

        float segLength();

        float arc();
    }
    
    private static void arrow(float x, float y, float width, float length, float backLength, float angle) {
        float wx = Angles.trnsx(angle + 90, width), wy = Angles.trnsy(angle + 90, width);
        float ox = Angles.trnsx(angle, backLength), oy = Angles.trnsy(angle, backLength);
        float cx = Angles.trnsx(angle, length) + x, cy = Angles.trnsy(angle, length) + y;
        Fill.tri(x + ox, y + oy, x - wx, y - wy, cx, cy);
        Fill.tri(x + wx, y + wy, x + ox, y + oy, cx, cy);
    }

    private static void tri(float x, float y, float width, float length, float angle) {
        float wx = Angles.trnsx(angle + 90, width), wy = Angles.trnsy(angle + 90, width);
        Fill.tri(x + wx, y + wy, x - wx, y - wy, Angles.trnsx(angle, length) + x, Angles.trnsy(angle, length) + y);
    }

    public static Effect hitSpark(Color color, float lifetime, int num, float range, float stroke, float length) {
        return new Effect(lifetime, e -> {
            color(color, Color.white, e.fout() * 0.3f);
            stroke(e.fout() * stroke);

            randLenVectors(e.id, num, e.finpow() * range, e.rotation, 360f, (x, y) -> {
                float ang = Mathf.angle(x, y);
                lineAngle(e.x + x, e.y + y, ang, e.fout() * length * 0.85f + length * 0.15f);
            });
        });
    }

    public static Effect smoothColorCircle(Color out, float rad, float lifetime) {
        return new Effect(lifetime, rad * 2, e -> {
            Draw.blend(Blending.additive);
            float radius = e.fin(Interp.pow3Out) * rad;
            Fill.light(e.x, e.y, circleVertices(radius), radius, Color.clear, Tmp.c1.set(out).a(e.fout(Interp.pow5Out)));
            Drawf.light(e.x, e.y, radius * 1.3f, out, 0.7f * e.fout(0.23f));
            Draw.blend();
        }).layer(Layer.effect + 0.15f);
    }

    public static Effect smoothColorCircle(Color out, float rad, float lifetime, float alpha) {
        return new Effect(lifetime, rad * 2, e -> {
            Draw.blend(Blending.additive);
            float radius = e.fin(Interp.pow3Out) * rad;
            Fill.light(e.x, e.y, circleVertices(radius), radius, Color.clear, Tmp.c1.set(out).a(e.fout(Interp.pow5Out) * alpha));
            Drawf.light(e.x, e.y, radius * 1.3f, out, 0.7f * e.fout(0.23f));
            Draw.blend();
        }).layer(Layer.effect + 0.15f);
    }
}
