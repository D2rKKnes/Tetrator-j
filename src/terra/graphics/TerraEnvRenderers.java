package terra.graphics;

import arc.*;
import arc.assets.loaders.TextureLoader.*;
import arc.graphics.*;
import arc.graphics.Texture.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.util.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.meta.*;
import terra.world.meta.*;

import static mindustry.Vars.*;

public class TerraEnvRenderers{
    private static final Color tmpColor = new Color();
    public static void init(){
        Color heatColor1 = Color.valueOf("643c8c");
        Color heatColor2 = Color.valueOf("7c2626");
        Rand rand = new Rand();
        float windSpeed = 0.03f, windAngle = 45f;
        float windx = Mathf.cosDeg(windAngle) * windSpeed, windy = Mathf.sinDeg(windAngle) * windSpeed;

        Core.assets.load("sprites/noise/dendritic.png", Texture.class, new TextureParameter(){{
            magFilter = TextureFilter.linear;
            minFilter = TextureFilter.mipMapLinearLinear;
            wrapU = wrapV = TextureWrap.repeat;
            genMipMaps = true;
        }});

        renderer.addEnvRenderer(TerraEnv.radiation, () -> {
            Texture tex = Core.assets.getOrNull("sprites/noise/dendritic.png", Texture.class);
            if(tex == null) return;
            tmpColor.set(heatColor1).lerp(heatColor2, Mathf.absin(Time.time, 60f * 9f, 1f));
            Draw.z(Layer.light + 1);
            Weather.drawNoiseLayers(tex, tmpColor, 860f, 0.24f, 0.48f, 1f, -0.8f, 0.2f, 4, -1.3f, 0.7f, 0.8f, 0.9f);
            Draw.reset();
        });
    }
}
