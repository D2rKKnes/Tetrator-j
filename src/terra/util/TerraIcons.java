package terra.util;

import arc.*;
import arc.files.*;
import arc.graphics.*;
import arc.graphics.Texture.*;
import arc.graphics.g2d.*;
import arc.graphics.g2d.PixmapPacker.*;
import arc.math.*;
import arc.math.geom.*;
import arc.scene.style.*;
import arc.struct.*;
import mindustry.*;
import mindustry.core.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.ui.*;
import terra.*;
import terra.world.*;

public class TerraIcons{
    public static TextureRegionDrawable
    eyeBleeding, eyeMelting, sunIcon, moonIcon, pulsarIcon, nanPlanetIcon;
    private static final int iconSize = 62;
    private static final int borderWidth = 3;

    public static void loadTeamEmojis(){
        if(Vars.headless || UI.packer == null || TerraMod.MOD == null) return;

        registerTeamEmoji(Team.blue);
        registerTeamEmoji(Team.green);
        registerTeamEmoji(TerraTeams.evarsors);
        registerTeamEmoji(TerraTeams.occult);
    }

    public static void init(){
        eyeBleeding = get("eye-bleeding");
        eyeMelting = get("eye-melting");
        sunIcon = get("sun");
        pulsarIcon = get("pulsar");
        moonIcon = get("satellite");
        nanPlanetIcon = get("unknown-planet");
        //alpha = new TextureRegionDrawable(UnitTypes.alpha.uiIcon);

        if (sunIcon != null) Icon.icons.put("terra-sun", sunIcon);
        if (pulsarIcon != null) Icon.icons.put("terra-pulsar", pulsarIcon);
        if (moonIcon != null) Icon.icons.put("terra-satellite", moonIcon);
        if (nanPlanetIcon != null) Icon.icons.put("terra-unknown-planet", nanPlanetIcon);
    }

    private static void registerTeamEmoji(Team team){
        if(team == null) return;

        String targetFileName = "team-" + team.name + ".png";
        Fi spriteFile = TerraMod.MOD.root.child("sprites").findAll(f -> f.name().equals(targetFileName)).firstOpt();
        if(spriteFile == null || !spriteFile.exists()){
            arc.util.Log.warn("Sprite not found: @", targetFileName);
            return;
        }

        Pixmap src = new Pixmap(spriteFile);

        int maxInnerSize = iconSize - borderWidth * 2;
        float scale = Math.min((float)maxInnerSize / src.width, (float)maxInnerSize / src.height);
        int targetW = Math.max(1, Mathf.round(src.width * scale));
        int targetH = Math.max(1, Mathf.round(src.height * scale));
        int offsetX = (iconSize - targetW) / 2;
        int offsetY = (iconSize - targetH) / 2;

        Pixmap scaled = new Pixmap(iconSize, iconSize);
        scaled.draw(src, 0, 0, src.width, src.height, offsetX, offsetY, targetW, targetH, true);
        scaled.each((x, y) -> {
            int c = scaled.getRaw(x, y);
            if((c & 0xff) > 0){
                arc.util.Tmp.c1.set(c).mul(team.color);
                scaled.setRaw(x, y, arc.util.Tmp.c1.rgba());
            }
        });
        PixmapRegion regiorn = new PixmapRegion(scaled);
        Pixmap outlined = Pixmaps.outline(regiorn, Color.gray, borderWidth);

        String regionName = "terra-team-ui-" + team.name;
        Page page = UI.packer.getPages().first();
        page.setDirty(false);
        Rect rect = UI.packer.pack(regionName, outlined);
        page.setDirty(true);
        page.updateTexture(TextureFilter.linear, TextureFilter.linear, false);

        TextureRegion region = new TextureRegion(
            page.getTexture(),
            (int)rect.x,
            (int)rect.y,
            (int)rect.width,
            (int)rect.height
        );

        src.dispose();
        scaled.dispose();
        outlined.dispose();

        int unicode = findFreeUnicode();
        Fonts.registerIcon(regionName, regionName, unicode, region);

        team.emoji = Fonts.getUnicodeStr(regionName);
        Icon.icons.put(regionName, new TextureRegionDrawable(region));
    }

    private static int findFreeUnicode(){
        IntSet used = new IntSet();
        for(int code = 0xE000; code <= 0xF8FF; code++){
            if(Fonts.unicodeToName(code) != null){
                used.add(code);
            }
        }
        for(int code = 0xE800; code <= 0xF8FF; code++){
            if(!used.contains(code)){
                return code;
            }
        }
        throw new IllegalStateException("No free Unicode codepoints for team icons");
    }

    static TextureRegionDrawable get(String name){
        return new TextureRegionDrawable(Core.atlas.find("terra-" + name));
    }

    public static TextureRegionDrawable get(TextureRegionDrawable icon){
        return new TextureRegionDrawable(icon);
    }
}
