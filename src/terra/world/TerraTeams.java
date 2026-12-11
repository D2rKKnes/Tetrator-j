package terra.world;

import arc.graphics.Color;
import mindustry.game.Team;

public class TerraTeams {
    public static Team evarsors, occult;

    public static void load() {
        evarsors = newTeamAll(219, "evarsors", Color.valueOf("9095ff"), Color.valueOf("b3ceff"), Color.valueOf("9095ff"), Color.valueOf("514ebf"));
        occult = newTeam(104, "occult", Color.valueOf("e13131"));
    }
    private static Team newTeam(int id, String name, Color color) {Team team = Team.get(id);
        team.name = name;
        team.setPalette(color, color.cpy().mul(0.75f), color.cpy().mul(0.5f));
        team.color.set(color);
        for(int i = 0; i < 3; i++){
            team.palettei[i] = team.palette[i].rgba();
        }
        return team;
    }
    private static Team newTeamAll(int id, String name, Color color, Color color1, Color color2, Color color3) {Team team = Team.get(id);
        team.name = name;
        team.setPalette(color1, color2, color3);
        team.color.set(color);
        for(int i = 0; i < 3; i++){
            team.palettei[i] = team.palette[i].rgba();
        }                                                                                                        
        return team;
    }
}
