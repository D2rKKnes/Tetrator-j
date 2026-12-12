package terra.graphics.g3d;

import arc.graphics.*;
import arc.graphics.gl.*;
import arc.math.*;
import arc.math.geom.*;
import arc.util.*;
import arc.util.noise.*;
import arc.struct.*;
import mindustry.graphics.*;
import mindustry.graphics.g3d.*;
import mindustry.type.Planet;
import java.nio.*;

import java.util.Random;

public class AsteroidBeltMesh extends PlanetMesh{
    public float ringRadius = 4.5f;
    public float ringWidth = 2f;
    public float ringThickness = 0.3f;
    public float tilt = 0f;

    public int count = 1500;

    public int divisions = 2;
    public int octaves = 2;
    public float persistence = 0.6f;
    public float noiseScale = 0.38f;
    public float noiseMag = 20f;

    public int tintOctaves = 3;
    public float tintPersist = 0.6f;
    public float tintScale = 0.41f;
    public float tintThresh = 0.58f;

    public float minSize = 0.022f;
    public float maxSize = 0.061f;

    public int seed = 1;
    public float orbitSpeed = 0.02f;

    public Color color = Color.valueOf("3a3a3a");
    public Color tint = Color.valueOf("7a6a5a");

    private boolean ready;
    private GenericMesh belt;
    private final Mat3D mat = new Mat3D();

    public AsteroidBeltMesh(Planet planet){
        this.planet = planet;
    }

    private static class BeltLightPlanet extends Planet{
        final Vec3 dir = new Vec3(0f, 0f, 1f);
    
        BeltLightPlanet(String name, float radius){
            super(name, null, radius);
            hasAtmosphere = false; 
            bloom = false;
        }
    
        @Override
        public Vec3 getLightNormal(){
            return dir;
        }
    }
    
    private static class LitAsteroidMesh implements GenericMesh{
        final GenericMesh inner;
        final BeltLightPlanet light;
        final Planet host;
        final Vec3 localPos = new Vec3();
        final Vec3 tmp = new Vec3();
        final float[] posBuf = new float[3];

        LitAsteroidMesh(GenericMesh inner, BeltLightPlanet light, Planet host, Vec3 localPos){
            this.inner = inner;
            this.light = light;
            this.host = host;
            this.localPos.set(localPos);
        }

        @Override
        public void render(PlanetParams params, Mat3D projection, Mat3D transform){
            posBuf[0] = localPos.x;
            posBuf[1] = localPos.y;
            posBuf[2] = localPos.z;
            Mat3D.mulVec(transform.val, posBuf);
            tmp.set(posBuf[0], posBuf[1], posBuf[2]);

            light.dir.set(-tmp.x, -tmp.y, -tmp.z).nor();
            Planet oldPlanet = params.planet;
            params.planet = light;

            inner.render(params, projection, transform);

            params.planet = oldPlanet;
        }

        @Override
        public void dispose(){
            inner.dispose();
        }
    }

    private void init(){
        Rand rand = new Rand(seed);
        Color tinted = tint.cpy().a(1f - tint.a);

        Seq<GenericMesh> rocks = new Seq<>(count);
        BeltLightPlanet light = new BeltLightPlanet(planet.name + "-asteroid-light", planet.radius);

        for(int i = 0; i < count; i++){
            float ang  = rand.nextFloat() * Mathf.PI2;
            float dist = ringRadius + (rand.nextFloat() + rand.nextFloat() - 1f) * ringWidth * 0.5f;
            float y = ((rand.nextFloat() + rand.nextFloat()) - 1f) * ringThickness * 0.5f;
            float size = minSize + rand.nextFloat() * (maxSize - minSize);

            float cx = Mathf.cos(ang) * dist * planet.radius;
            float cy = y * planet.radius;
            float cz = Mathf.sin(ang) * dist * planet.radius;

            Vec3 localPos = new Vec3(cx, cy, cz);
            GenericMesh rock = new NoiseMesh(
                    light,
                    seed + i * 2,
                    divisions,
                    size,
                    octaves,
                    persistence,
                    noiseScale,
                    noiseMag,
                    color, tinted,
                    tintOctaves, tintPersist, tintScale, tintThresh
            );

            Mat3D place = new Mat3D().translate(cx, cy, cz).rotate(Vec3.Y, (Mathf.atan2(cz, cx) + 0) * Mathf.radDeg);

            rocks.add(new LitAsteroidMesh(new MatMesh(rock, place), light, planet, localPos));
        }

        belt = new MultiMesh(rocks.toArray(GenericMesh.class));
        ready = true;
    }

    @Override
    public void render(PlanetParams params, Mat3D projection, Mat3D transform){
        if(!ready) init();

        mat.setToTranslation(planet.position)
           .rotate(Vec3.X, tilt)
           .rotate(Vec3.Y, Time.globalTime / 60f * orbitSpeed * Mathf.PI2);
    
        belt.render(params, projection, mat);
    }

    @Override
    public void dispose(){
        if(!ready) return;
        if(belt != null){
            belt.dispose();
            belt = null;
        }
        ready = false;
    }
}
