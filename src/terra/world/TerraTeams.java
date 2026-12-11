package terra.world;

import arc.graphics.Color;
import arc.struct.Seq;
import arc.util.*;
import mindustry.game.Team;

public class TerraTeams {
    public static final Seq<Team> customTeams = new Seq<>();
    public static Team evarsors, occult;

    public static void load() {
        customTeams.clear();
        
        evarsors = newTeamAll(219, "evarsors", Color.valueOf("9095ff"), Color.valueOf("b3ceff"), Color.valueOf("9095ff"), Color.valueOf("514ebf"));
        occult = newTeamAll(104, "occult", Color.valueOf("e13131"), Color.valueOf("ff8082"), Color.valueOf("ff474a"), Color.valueOf("d91416"));

        registerBaseTeams();
    }
    private static Team newTeam(int id, String name, Color color) {Team team = Team.get(id);
        team.name = name;
        team.setPalette(color, color.cpy().mul(0.75f), color.cpy().mul(0.5f));
        team.color.set(color);
        customTeams.add(team);                                                           
        return team;
    }
    private static Team newTeamAll(int id, String name, Color color, Color color1, Color color2, Color color3) {Team team = Team.get(id);
        team.name = name;
        team.setPalette(color1, color2, color3);
        team.color.set(color); 
        customTeams.add(team);                                                                                                        
        return team;
    }
    private static void registerBaseTeams() {
        Team[] current = Team.baseTeams;
        for (Team team : customTeams) {
            if (!Structs.contains(current, team)) {
                current = Structs.add(current, team);
            }
        }
        Reflect.set(Team.class, null, "baseTeams", current);
    }
}
