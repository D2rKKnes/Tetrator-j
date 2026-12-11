package terra.ui;

import arc.Events;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.scene.*;
import arc.scene.ui.ImageButton;
import arc.scene.ui.layout.Table;
import arc.util.Reflect;
import mindustry.Vars;
import mindustry.ctype.UnlockableContent;
import mindustry.game.*;
import mindustry.gen.Tex;
import mindustry.graphics.*;
import mindustry.mod.Mods;
import mindustry.ui.Styles;
import mindustry.ui.dialogs.PlanetDialog;
import terra.world.*;

import static arc.Core.*;
import static mindustry.Vars.*;

//Original code from FOS
public class UIHandler {
    public static void init() {
        // more team buttons in editor UI
        modifyEditorUI();
    }

    static void modifyEditorUI() {
        ui.editor.shown(() -> {
            // java sucks
            Element teambuttons = ui.editor.getChildren().get(0);
            teambuttons = ((Group)teambuttons).getChildren().get(0);
            teambuttons = ((Group)teambuttons).getChildren().get(0);

            ((Table)teambuttons).row();

            for (Team team : TerraTeams.customTeams) {
                ImageButton button = new ImageButton(Tex.whiteui, Styles.clearNoneTogglei);
                button.margin(4f);
                button.getImageCell().grow();
                button.getStyle().imageUpColor = team.color;
                button.clicked(() -> editor.drawTeam = team);
                button.update(() -> button.setChecked(editor.drawTeam == team));

                ((Table)teambuttons).add(button);
            }
        });
    }

    static boolean unlocked(UnlockableContent content) {
        return (!Vars.state.isCampaign() && !Vars.state.isMenu()) || content.unlocked();
    }
}
