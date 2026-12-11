package terra.world;

import arc.graphics.Color;
import mindustry.game.Team;

public class TerraTeams {
    public static Team evarsoros, ocult;

    public static void load() {
        evarsors = newTeamAll(219, "evarsors", Color.valueOf("9095ff"), Color.valueOf("b3ceff"), Color.valueOf("9095ff"), Color.valueOf("514ebf"));
        occult = newTeam(104, "occult", Color.valueOf("e13131"));
    }
    private static Team newTeam(int id, String name, Color color) {Team team = Team.get(id);
        team.name = name;
        team.color.set(color);
        team.palette[0] = color;
        team.palette[1] = color.cpy().mul(0.75f);
        team.palette[2] = color.cpy().mul(0.5f);

        for(int i = 0; i < 3; i++){
            team.palettei[i] = team.palette[i].rgba();
        }
        return team;
    }
    private static Team newTeamAll(int id, String name, Color color, Color color1, Color color2, Color color3) {Team team = Team.get(id);
        team.name = name;
        team.color.set(color);
        team.palette[0] = color1;
        team.palette[1] = color2;
        team.palette[2] = color3;

        for(int i = 0; i < 3; i++){
            team.palettei[i] = team.palette[i].rgba();
        }
        return team;
    }
}
