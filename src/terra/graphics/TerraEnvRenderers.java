package terra.graphics;

import arc.*;
import arc.assets.loaders.TextureLoader.*;
import arc.graphics.*;
import arc.graphics.Texture.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.util.*;
import arc.files.*;
import arc.func.*;
import mindustry.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.mod.*;
import mindustry.world.meta.*;
import terra.TerraMod;
import terra.world.meta.*;

import static mindustry.Vars.*;

public class TerraEnvRenderers{
    private static final Color tmpColor = new Color();
    private static Texture dendriticNoise;
    public static void init(){
        Color heatColor1 = Color.valueOf("643c8c");
        Color heatColor2 = Color.valueOf("7c2626");
        Rand rand = new Rand();
        float windSpeed = 0.03f, windAngle = 45f;
        float windx = Mathf.cosDeg(windAngle) * windSpeed, windy = Mathf.sinDeg(windAngle) * windSpeed;
        dendriticNoise = Core.atlas.find("terra-dendritic").texture;

        if (dendriticNoise != null) {
            dendriticNoise.setFilter(TextureFilter.linear);
            dendriticNoise.setWrap(TextureWrap.repeat);
        }

        renderer.addEnvRenderer(TerraEnv.radiation, () -> {
            if(dendriticNoise == null) return;
            tmpColor.set(heatColor1).lerp(heatColor2, Mathf.absin(Time.time, 60f * 9f, 1f));
            Draw.z(Layer.light + 1);
            Weather.drawNoiseLayers(dendriticNoise, tmpColor, 860f, 0.24f, 0.48f, 1f, -0.8f, 0.2f, 4, -1.3f, 0.7f, 0.8f, 0.9f);
            Draw.reset();
        });
    }

    private static Texture loadTex(String name, Cons<Texture> modifier) {
        Texture tex = new Texture(TerraMod.MOD.root.child("sprites/noise").child(name + (name.endsWith(".png") ? "" : ".png")));
        modifier.get(tex);

        return tex;
    }
}
