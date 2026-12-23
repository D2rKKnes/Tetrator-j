package terra.util;

import arc.*;
import arc.graphics.*;
import arc.graphics.Texture.*;
import arc.graphics.g2d.*;
import arc.graphics.g2d.PixmapPacker.*;
import arc.graphics.g2d.TextureAtlas.*;
import arc.math.*;
import arc.math.geom.*;
import arc.scene.style.*;
import arc.struct.*;
import mindustry.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.ui.*;
import terra.world.*;

public class TerraIcons{
    public static TextureRegionDrawable
    eyeBleeding, eyeMelting, sunIcon, moonIcon, pulsarIcon, nanPlanetIcon;
    private static final int iconSize = 32;

    public static void initEvents(){
        Events.on(AtlasPackEvent.class, e -> {
            if(Vars.headless) return;
            packTeamIcon(e.packer, Team.blue.name, "terra-team-blue");
            packTeamIcon(e.packer, Team.green.name, "terra-team-green");
            packTeamIcon(e.packer, TerraTeam.evarsors.name, "terra-team-evarsors");
            packTeamIcon(e.packer, TerraTeam.occult.name, "terra-team-occult");
        });
        Events.on(ClientLoadEvent.class, e -> {
            if(Vars.headless) return;
            registerTeamEmoji(Team.blue);
            registerTeamEmoji(Team.green);
            registerTeamEmoji(TerraTeams.evarsors);
            registerTeamEmoji(TerraTeams.occult);
        });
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

    private static void packTeamIcon(MultiPacker packer, String teamName, String rawSpriteName){
        if(!packer.has(rawSpriteName)) return;

        PixmapRegion raw = packer.get(rawSpriteName);
        Pixmap src = raw.crop();

        int maxInnerSize = iconSize - 3 * 2;
        float scale = Math.min((float)maxInnerSize / src.width, (float)maxInnerSize / src.height);
        int targetW = Math.max(1, Mathf.round(src.width * scale));
        int targetH = Math.max(1, Mathf.round(src.height * scale));
        int offsetX = (iconSize - targetW) / 2;
        int offsetY = (iconSize - targetH) / 2;

        Pixmap scaled = new Pixmap(iconSize, iconSize);
        scaled.draw(src, 0, 0, src.width, src.height, offsetX, offsetY, targetW, targetH, true);

        Pixmap outlined = scaled.outline(Color.darkGray, 3);
        packer.add(PageType.ui, "terra-team-ui-" + teamName, outlined);

        src.dispose();
        scaled.dispose();
        outlined.dispose();
    }

    private static void registerTeamEmoji(Team team){
        if(team == null) return;

        String regionName = "terra-team-ui-" + team.name;
        TextureRegion region = Core.atlas.find(regionName);
        if(!region.found()) return;
        if(region.texture != Core.atlas.find("logo").texture) return;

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
