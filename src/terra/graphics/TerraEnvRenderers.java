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
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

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
        dendriticNoise = loadRawTexture("dendritic", t -> {
            t.setFilter(TextureFilter.linear); 
            t.setWrap(TextureWrap.repeat);
        });

        renderer.addEnvRenderer(TerraEnv.radiation, () -> {
            if(dendriticNoise == null) return;
            tmpColor.set(heatColor1).lerp(heatColor2, Mathf.absin(Time.time, 60f * 5f, 1f));
            Draw.z(Layer.fogOfWar + 1);
            Draw.blend(Blending.additive);
            Weather.drawNoiseLayers(dendriticNoise, tmpColor, 1160f, 0.33f, 0.48f, 1f, -0.8f, 0.2f, 3, -1.3f, 0.7f, 0.8f, 0.9f);
            Draw.blend();
            Draw.reset();
        });
    }

    private static Texture loadRawTexture(String name, arc.func.Cons<Texture> modifier) {
        try {
            String jarPath = Vars.mods.getMod("terra").file.file().getAbsolutePath();
            
            try (ZipFile zip = new ZipFile(jarPath)) {
                ZipEntry entry = zip.getEntry("textures/" + name + ".png");
                
                if (entry != null) {
                    try (InputStream is = zip.getInputStream(entry)) {
                        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
                        int nRead;
                        byte[] data = new byte[16384];
                        while ((nRead = is.read(data, 0, data.length)) != -1) {
                            buffer.write(data, 0, nRead);
                        }
                        byte[] bytes = buffer.toByteArray();
                        Pixmap pixmap = new Pixmap(bytes);
                        Texture tex = new Texture(pixmap);
                        pixmap.dispose();
                        
                        modifier.get(tex);
                        return tex;
                    }
                } else {
                    Log.err("Error loading texture, " + name + " not found.");
                }
            }
        } catch (Exception e) {
            Log.err("Error loading texture " + name + ": " + e.getMessage());
        }
        return null;
    }
}
