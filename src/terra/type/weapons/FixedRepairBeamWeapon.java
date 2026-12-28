package terra.type.weapons;

import arc.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.scene.ui.layout.*;
import arc.util.*;
import mindustry.*;
import mindustry.content.*;
import mindustry.core.*;
import mindustry.entities.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.type.weapons.*;
import mindustry.world.blocks.units.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

//Class for fixing weapon heat
public class FixedRepairBeamWeapon extends RepairBeamWeapon{
    @Override
    public void update(Unit unit, WeaponMount mount){
        super.update(unit, mount);
        HealBeamMount heal = (HealBeamMount)mount;
        mount.heat = heal.strength;
    }
}
