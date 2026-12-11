package terra;

import arc.*;
import arc.struct.*;
import arc.util.*;
import arc.util.serialization.Jval;
import arc.Events;
import arc.graphics.*;
import arc.math.*;
import mindustry.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.ctype.*;
import mindustry.graphics.*;
import mindustry.gen.*;
import mindustry.game.*;
import mindustry.game.EventType.*;
import mindustry.world.*;
import mindustry.world.meta.*;
import mindustry.mod.*;
import mindustry.mod.Mods;
import mindustry.net.*;
import mindustry.ui.dialogs.*;
import mindustry.ui.Links;
import mindustry.ui.dialogs.*;
import mindustry.ui.dialogs.JoinDialog.*;
import mindustry.ui.fragments.*;
import mindustry.content.*;
import terra.content.*;
import terra.world.*;
import terra.world.meta.*;
import terra.world.blocks.*;
import terra.world.blocks.multiblock.*;
import terra.type.units.*;
import terra.maps.planets.*;
import terra.ui.*;
import terra.mod.*;
import terra.util.*;
import terra.special.*;
import terra.graphics.*;
import terra.graphics.menu.*;
import terra.graphics.shaders.*;

import static mindustry.Vars.*;

public class TerraMod extends Mod{
    public static Links.LinkEntry[] links;
    public static AntiCheat antiCheat;
    public static Mods.LoadedMod MOD;
    public TerraMod(){
        TerraTeams.load();
        
        Events.on(ClientLoadEvent.class, e -> {
            if (!Vars.headless) {
                MultiPacker packer = new MultiPacker();
                try {
                    for (Block block : Vars.content.blocks()) {
                        if (block.minfo.mod != null || block.teamRegion == null || !block.teamRegion.found()) continue;
                        block.createIcons(packer);
                    }
                    packer.flush(Texture.TextureFilter.nearest, Core.atlas);
                } catch (Exception ex) {
                    Log.err("Failed to generate vanilla team icons", ex);
                } finally {
                    packer.dispose();
                }
            }
            
            try{
                Reflect.set(MenuFragment.class, Vars.ui.menufrag, "renderer", new TerraMenuRenderer());
            }catch(Exception ex){
                Log.err("Failed to replace renderer", ex);
            }

            for (UnitType unit : Vars.content.units()) {
                if (unit == TerraUnitTypes.myDoom) continue;
                if (unit instanceof ErekirUnitType || (unit.envDisabled & Env.scorching) != 0) {
                    unit.envDisabled |= Env.underwater;
                    unit.envDisabled |= TerraEnv.radiation;
                }
                unit.immunities.remove(TerraStatusEffects.instantDeath);

                if(Core.settings.getBool("vanilaoverhaul", true)){
                    String fullSprite = "terra-new-" + unit.name + "-full";
                    if (Core.atlas.has(fullSprite)) {
                        unit.uiIcon = unit.fullIcon = unit.shadowRegion = Core.atlas.find(fullSprite);
                    }
                    String newDesc = Core.bundle.getOrNull("unit." + unit.name + ".new-description");
                    if (newDesc != null && !newDesc.isEmpty()) {
                        unit.description = newDesc;
                    }
                }

                int uSize = Math.max(1, (int) (unit.hitSize / 8f));
                if(unit.hitSize / 8f <= 3.5f && unit.flying && unit.killable && unit.createWreck && !unit.hidden //don't make them too big
                   && unit != TerraUnitTypes.eternity && unit != TerraUnitTypes.omuraDrone && unit != TerraUnitTypes.endSpawn 
                   || unit == UnitTypes.elude || unit == TerraUnitTypes.wick){
                    FallenUnit fau = new FallenUnit("terra-fallen-" + unit.name);
                    fau.unitName = unit.name;
                    if(unit instanceof ErekirUnitType){
                        fau.unitTeam = Team.malis;
                    }else if(unit instanceof CopisUnitType){
                        fau.unitTeam = TerraTeams.evarsors;
                    }
                    // fau.instantDeconstruct = false;
                    // fau.size = uSize; 
                    // if(uSize > 1){
                    // fau.alwaysReplace = false;
                    // }
                    // if(uSize > 2){
                    //     fau.unitMoveBreakable = false;
                    // }
                    // if (unit.getTotalRequirements() != null && unit.getTotalRequirements().length > 0) {
                    //     Seq<ItemStack> reqs = new Seq<>();
                    //     for (ItemStack stack : unit.getTotalRequirements()) {
                    //         int amount = stack.amount / 2;
                    //         if (amount > 0) {
                    //             reqs.add(new ItemStack(stack.item, amount));
                    //         }
                    //     }
                    //     if (reqs.any()) {
                    //         fau.requirements = reqs.toArray(ItemStack.class);
                    //     }
                    // }
                    fau.init();
                    if (!Vars.headless) {
                        fau.load();
                    }
                    fau.localizedName = (Core.bundle.get("block.terra-fallen-unit-placeholder") + ": " + unit.localizedName);
                }
            }
            
            // setup UI
            UIHandler.init();
            
            Planets.verilus.generator = new VerilusAsteroidGenerator();
            Liquids.gallium.uiIcon = Core.atlas.find("liquid-gallium");
            Liquids.gallium.fullIcon = Core.atlas.find("liquid-gallium");
            Time.runTask(60, () -> {
                AdvancedDataBase.initStats();
            });
        });

        antiCheat = new AntiCheat();

        Events.on(FileTreeInitEvent.class, e -> Core.app.post(TerraCacheLayer::load));

        Events.on(DisposeEvent.class, e -> {
            TerraCacheLayer.dispose();
        });
    }
    
    @Override
    public void init(){
        antiCheat.setup();
        TerraShaders.load();
        TerraEnvRenderers.init();
        TerraIcons.init();
        TerraSettings.init();
        UnitsRarity.init();
    }
    
    @Override
    public void loadContent(){
        Utils.init();

        MOD = mods.getMod(getClass());
        
        EntityRegister.load();
        InnerBlock.load();
        TerraLore.load();
        TerraSounds.load();
        //TerraFx.load();
        TerraStatusEffects.load();
        TerraItems.load();
        TerraLiquids.load();
        TerraEnvironmentBlocks.load();
        TerraUnitTypes.load();
        TerraBlocks.load();
        TerraLoadouts.load();
        TerraSectorPresets.load();
        TerraPlanets.load();
        TerraVanillaOverride.load();
        if(Core.settings.getBool("vanilaoverhaul", true)){
            TerraVanillaUnitsOverride.load();
        }
        TerraVanilaTree.load();
        TerraVerilusTree.load();
    }
}
