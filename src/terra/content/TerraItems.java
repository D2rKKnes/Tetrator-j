package terra.content;

import terra.type.*;
import arc.graphics.*;
import arc.struct.Seq;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.entities.bullet.*;
import mindustry.graphics.*;
import mindustry.type.unit.*;
import mindustry.type.weapons.*;
import mindustry.world.meta.*;
import blackhole.entities.bullet.*;

import static mindustry.content.Items.*;

public class TerraItems{
    public static Item

            //solar system
            //serpulo - verilus
            carbon, diamondDust, diamondGlass, titaniumPlate, darkSteel, rawThermoxite, thermoxite, uranium, plutonium, fissileCrystals, gammaCell, cesium, tesseract,
            //erekir - gier - notva(?)
            sodium,
            //tantros - nebula - notva(?)
            
            //1RXS system
            //copis
            tantalium, ruthenium, xAlloy, obsidianPowder, obsidianRubber, tenirite, silver, gravitite, gravititeLattice, yAlloy, yAlloyRoll, zAlloy, 
            //copis - ammo (SCRAPPED)
            // tantaliumAmmo1, tantaliumAmmo2, tantaliumAmmo3,
            // gravititeAmmo1, gravititeAmmo2, gravititeAmmo3,
            //occult
            terminusAlloy, terminusFragment, terminusCell, terminusVoid, 
            //other and unused
            fish, cryotite, chippedFish, money, moneyStack, wonderflesh, wondercrystal,
            e5821;

    public static void load(){
        carbon = new AdvancedItem("carbon", Color.valueOf("3c4448")){{
            flammability = 1.25f;
            explosiveness = 0.2f;
            hardness = 2;
        }};
        diamondDust = new AdvancedItem("diamond-dust", Color.valueOf("ffffff")){{
            cost = 0.75f;
            hardness = 4;
            healthScaling = 2f;
        }};
        diamondGlass = new AdvancedItem("diamond-glass", Color.valueOf("e1e9f0")){{
            cost = 1.5f;
            hardness = 4;
            healthScaling = 1.3f;
        }};
        /*cryotite = new Item("cryotite", Color.valueOf("b1f6fa")){{
            flammability = -1f;
            explosiveness = 1f;
            healthScaling = -0.1f;
        }};*/
        titaniumPlate = new AdvancedItem("titanium-plate", Color.valueOf("787ac9")){{
            cost = 1.2f;
            healthScaling = 0.6f;
        }};
        rawThermoxite = new AdvancedItem("raw-thermoxite", Color.valueOf("ff7163")){{
            cost = 0.8f;
            hardness = 4;
            radioactivity = 0.2f;
        }};
        thermoxite = new AdvancedItem("thermoxite", Color.valueOf("e13131")){{
            cost = 1.5f;
            hardness = 5;
            radioactivity = 0.6f;
            charge = 0.3f;
        }};
        uranium = new AdvancedItem("uranium", Color.valueOf("75ab77")){{
            cost = 1.7f;
            hardness = 5;
            radioactivity = 3f;
            explosiveness = 0.3f;
        }};
        plutonium = new AdvancedItem("plutonium", Color.valueOf("83a8ad"), true){{
            cost = 5.8f;
            hardness = 6;
            healthScaling = -0.1f;
            radioactivity = 57.5f;
            explosiveness = 0.5f;
            threat = 0.18f;
        }};
        /*radium = new AdvancedItem("radium"){{
            color = Color.valueOf("bcff73");
            cost = 16f;
            hardness = 6;
            healthScaling = -0.1f;
            radioactivity = 900f;
            explosiveness = 1.2f;
            charge = 1f;
            threat = 0.46f;
            frames = 2;
            transitionFrames = 10;
            //hidden = true;
        }};*/
        fissileCrystals = new AdvancedItem("fissile-crystals", Color.valueOf("50a354")){{
            cost = 10f;
            hardness = 6;
            healthScaling = -0.1f;
            radioactivity = 2f;
            explosiveness = 0.4f;
            charge = 0.2f;
        }};
        gammaCell = new AdvancedItem("gamma-cell", Color.valueOf("bcff73")){{
            cost = 10f;
            hardness = 6;
            radioactivity = 3f;
            magnetic = 0.25f;
            charge = 1f;
            frames = 2;
            transitionFrames = 10;
        }};
        cesium = new AdvancedItem("cesium", Color.valueOf("bebdc3"), true){{
            cost = 20f;
            healthScaling = -0.3f;
            radioactivity = 7850f;
            threat = 1f;
            hidden = true;
        }};
        darkSteel = new AdvancedItem("dark-steel", Color.valueOf("6e7080")){{
            cost = 2f;
            hardness = 5;
            healthScaling = 0.5f;
            magnetic = 0.6f;
        }};
        tesseract = new AdvancedItem("tesseract", Color.valueOf("010101"), true){{
            cost = 60f;
            healthScaling = 5f;
            //charge = 10f;
            magnetic = 2.5f;
            threat = 0.6f;
            
            spawnBulletOnDestroy = true;
            spawnBulletStatsScale = true;
            spawnBulletChance = 0.1f;
            spawnBullet = new BlackHoleBulletType(0f, 16f){{
                lifetime = 140f;
                color = Pal.suppress;
                damageRadius = 9f;
                suctionRadius = 27f;
                growTime = 14f;
                shrinkTime = 14f;
                status = TerraStatusEffects.singularEvaporation;
                loopSoundVolume = 0.8f;
                statusDuration = 120f;
                keepVelocity = false;
                intervalBullets = 1;
                bulletInterval = 1f;
                intervalBullet = new BulletType(){{
                    speed = 0f;
                    damage = 0f;
                    lifetime = 0f;
                    instantDisappear = true;
                    shootEffect = despawnEffect = hitEffect = smokeEffect = Fx.none;
                    splashDamage = 0.001f;
                    splashDamageRadius = 9f;
                    status = TerraStatusEffects.singularEvaporation;
                    statusDuration = 120f;
                }};
            }};
            damageContainer = true;
            damage = 12.3f;
            damageRand = 6.7f;
            damagePercent = false;
            damageEffect = Fx.circleColorSpark;
        }};

        sodium = new AdvancedItem("sodium", Color.valueOf("d1e4ff")){{
            flammability = 1.75f;
            explosiveness = 1.5f;
        }};

        tantalium = new AdvancedItem("tantalium", Color.valueOf("8380a2")){{
            cost = 1.2f;
            hardness = 2;
        }};
        ruthenium = new AdvancedItem("ruthenium", Color.valueOf("dbe3b5")){{
            hardness = 2;
        }};
        xAlloy = new AdvancedItem("x-alloy", Color.valueOf("bdc1b4")){{
            cost = 1.4f;
            hardness = 2;
            healthScaling = 0.2f;
        }};
        obsidianPowder = new AdvancedItem("obsidian-powder", Color.valueOf("292638")){{
            cost = 1.1f;
            hardness = 1;
        }};
        obsidianRubber = new AdvancedItem("obsidian-rubber", Color.valueOf("1b1925")){{
            cost = 1.3f;
        }};
        tenirite = new AdvancedItem("tenirite", Color.valueOf("9681fb")){{
            cost = 2.4f;
            hardness = 6;
            healthScaling = 1.5f;
            charge = 0.1f;
        }};
        silver = new AdvancedItem("silver", Color.valueOf("b1b4cc")){{
            cost = 1.4f;
            hardness = 3;
            healthScaling = 1.1f;
        }};
        gravitite = new AdvancedItem("gravitite", Color.valueOf("bc70a1")){{
            cost = 2f;
            hardness = 4;
            magnetic = 0.75f;
        }};
        gravititeLattice = new AdvancedItem("gravitite-lattice", Color.valueOf("ebb8d7")){{
            cost = 1.8f;
            magnetic = 1f;
        }};
        yAlloy = new AdvancedItem("y-alloy", Color.valueOf("cbd97f")){{
            cost = 1.7f;
            hardness = 4;
            healthScaling = 0.5f;
            magnetic = -0.4f;
        }};
        yAlloyRoll = new AdvancedItem("y-alloy-roll", Color.valueOf("edf3a9")){{
            cost = 1.5f;
            healthScaling = 0.8f;
            magnetic = -0.4f;
        }};
        zAlloy = new AdvancedItem("z-alloy", Color.valueOf("fcc762")){{
            cost = 2.2f;
            hardness = 5;
            magnetic = 0.2f;
            explosiveness = 0.5f;
            healthScaling = 1f;
        }
            @Override
            public void setStats(){
                super.setStats();
                stats.remove(Stat.radioactivity);
                stats.add(Stat.radioactivity, "???%");
            }
        };

        //this is so ahhh bad
        // tantaliumAmmo1 = new AdvancedItem("tantalium-light-ammo", tantalium.color.cpy().mul(0.9f));
        // tantaliumAmmo2 = new AdvancedItem("tantalium-medium-ammo", tantalium.color.cpy().mul(0.8f));
        // tantaliumAmmo3 = new AdvancedItem("tantalium-heavy-ammo", tantalium.color.cpy().mul(0.7f));
        // gravititeAmmo1 = new AdvancedItem("gravitite-light-ammo", silver.color.cpy().mul(0.9f));
        // gravititeAmmo2 = new AdvancedItem("gravitite-medium-ammo", silver.color.cpy().mul(0.8f));
        // gravititeAmmo3 = new AdvancedItem("gravitite-heavy-ammo", silver.color.cpy().mul(0.7f));

        terminusAlloy = new AdvancedItem("terminus-alloy"){{
            color = Color.valueOf("ff474a");
            cost = 5f;
            hardness = 6;
            healthScaling = 30f;
            frames = 12;
            hideDetails = false;
        }};
        terminusFragment = new AdvancedItem("terminus-fragment"){{
            color = Color.valueOf("ffd1d1");
            cost = 3f;
            hardness = 5;
            charge = 10f;
            hideDetails = false;
        }};
        terminusCell = new AdvancedItem("terminus-cell"){{
            color = Color.valueOf("ff474a").lerp(darkSteel.color.cpy(), 0.5f);
            cost = 8f;
            hardness = 5;
            healthScaling = 5f;
            charge = 30f;
            explosiveness = 5f;
            frames = 9;
            frameTime = 3f;
            hideDetails = false;
        }};
        terminusVoid = new AdvancedItem("terminus-void"){{
            color = Color.valueOf("d91416").lerp(Color.black.cpy(), 0.8f);
            cost = 15f;
            healthScaling = -0.5f;
            frames = 5;
            transitionFrames = 4;
            hideDetails = false;
        }};
        
        fish = new AdvancedItem("fish", Color.valueOf("807e7f"), true){{
            cost = 0.1f;
            hardness = 0;
            flammability = 0.03f;
            threat = 0f;
            hideDetails = false;
        }};
        chippedFish = new AdvancedItem("chipped-fish", fish.color.cpy().lerp(darkSteel.color.cpy(), 0.75f), true){{
            cost = 10f;
            hardness = 1;
            flammability = 0.3f;
            explosiveness = 100f;
            magnetic = 0.1f;
            threat = 1f;
            hideDetails = false;
        }};
        money = new AdvancedItem("money", Color.valueOf("5b8d46")){{
            cost = 0.02f;
            hardness = 0;
            flammability = 0.08f;
            hideDetails = false;
        }};
        moneyStack = new AdvancedItem("money-stack", money.color.cpy().lerp(obsidianRubber.color.cpy(), 0.25f)){{
            cost = 0.9f;
            hardness = 0;
            flammability = 0.15f;
            hideDetails = false;
        }};

        wonderflesh = new AdvancedItem("wonderflesh", Color.valueOf("d30000")){{
            cost = 3f;
            hardness = 1;
            flammability = 0.15f;
            charge = -0.24f;
            hideDetails = false;
        }};
        wondercrystal = new AdvancedItem("wondercrystal", Color.valueOf("96b3f5")){{
            cost = 1f;
            hardness = 3;
            charge = 0.3f;
            magnetic = 0.05f;
            hideDetails = false;
        }};

        //e5821 = new Item("e5821");
    }
}
