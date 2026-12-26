package terra.content;

import java.util.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import arc.func.Cons;
import arc.*;
import terra.ai.*;
import terra.content.*;
import terra.type.*;
import terra.type.bullet.*;
import terra.type.weapons.*;
import terra.type.ability.*;
import terra.type.units.*;
import terra.type.part.*;
import terra.graphics.*;
import mindustry.Vars;
import mindustry.ai.*;
import mindustry.ai.types.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.abilities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.type.weapons.*;
import mindustry.world.meta.*;
import blackhole.entities.bullet.*;
import blackhole.entities.part.*;

import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;
import static arc.math.Angles.*;
import static mindustry.Vars.*;

public class TerraUnitTypes {
    public static UnitType
    //purple flying serpulo
    wick, wickC, dynamite, incident, catastrophe, sapEnergyMissile, inevitability, inevitabilityCore, eternityMissile,
    //purple water serpulo
    //blue flying serpulo
    charge, 
    //blue groung serpulo
    //blue water serpulo
    //drones & core units
    healDrone, basicAssemblyDrone, ksi, tau, tiamas,
    //titans or t6\t7 (red, green, purple)
    orb, crane, desis,
    reaper, eternity,
    fin, aplysia,
    //water erekir
    flow, greenMissile, threshold, turn, movement, consequence,
    //doom & despair
    calamity, 
    endSpawn, endGuard, endBattleship, end, 
    //violet copis
    invader, raider, besieger, devastator, doomBringer, 
    //pink copis
    glow, shine, aureole, radiance, 
    //lime copis
    fever, disease, pandemicMissile, pandemic, plagueMissile, plague, 
    //red copis
    noise, push, shake, aftershock,
    dart, arrow,
    //other copis
    tandem, buryllius, 
    //missiles
    flightLeadMissile, flightTitaniumMissile, flightMetaglassMissile, 
    aircraftThoriumMissile, aircraftThermoxiteMissile, aircraftFissileMissile, 
    omuraMissile, eclipseMissile,
    //other
    latumFAKE, myDoom, flareC, omuraDrone, mutilation;

    public static void load() {
        // flareC = new UnitType("flare-c"){{
        //     speed = 2.7f;
        //     accel = 0.08f;
        //     drag = 0.04f;
        //     flying = true;
        //     health = 70;
        //     engineOffset = 5.75f;
        //     targetFlags = new BlockFlag[]{BlockFlag.generator, null};
        //     hitSize = 9;
        //     itemCapacity = 0;
        //     circleTarget = true;
        //     omniMovement = false;
        //     rotateSpeed = 5f;
        //     circleTargetRadius = 60f;
        //     wreckSoundVolume = 0.7f;

        //     moveSound = Sounds.loopThruster;
        //     moveSoundPitchMin = 0.3f;
        //     moveSoundPitchMax = 1.5f;
        //     moveSoundVolume = 0.2f;

        //     playerControllable = false;
        //     logicControllable = false;
        //     useUnitCap = false;
        //     hidden = true;
        //     constructor = TimedKillUnit::create;
        //     targetPriority = -1f;
        //     outlineColor = Pal.darkerMetal;
        //     lifetime = 60f * 60f;

        //     parts.add(new RingPart(){{
        //         y = engineOffset * -1f;
        //         stroke = 1f;
        //         radius = engineSize * 1.6f;
        //         progress = PartProgress.life;
        //     }});

        //     weapons.add(new Weapon(){{
        //         y = 1f;
        //         x = 0f;
        //         minShootVelocity = 2f;
        //         shootCone = 10f;
        //         reload = 80f;
        //         shoot.shots = 3;
        //         shoot.shotDelay = 3f;
        //         ejectEffect = Fx.casing1;
        //         mirror = false;
        //         bullet = new BasicBulletType(2.5f, 9){{
        //             inaccuracy = 4f;
        //             width = 7f;
        //             height = 9f;
        //             lifetime = 32f;
        //             shootEffect = Fx.shootSmall;
        //             smokeEffect = Fx.shootSmallSmoke;
        //             ammoMultiplier = 2;
        //         }};
        //     }});
        // }};
        
        wick = new UnitType("wick"){{
            flying = true;
            aiController = FlyingSuicideAI::new;
            speed = 3.1f;
            drag = 0.04f;
            accel = 0.08f;
            hitSize = 8f;
            health = 95;
            engineSize = 2.25f;
            engineOffset = 5.25f;
            range = 40f;
            itemCapacity = 10;
            //ammoType = new ItemAmmoType(TerraItems.carbon);
            createWreck = false;
            constructor = UnitEntity::create;
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;

            weapons.add(new Weapon(){{
                shootOnDeath = true;
                targetUnderBlocks = false;
                reload = 24f;
                shootCone = 180f;
                ejectEffect = Fx.none;
                shootSound = Sounds.explosionCrawler;
                shootSoundVolume = 0.4f;
                x = shootY = 0f;
                mirror = false;
                bullet = new BulletType(){{
                    collidesTiles = false;
                    collides = false;

                    rangeOverride = 25f;
                    hitEffect = Fx.pulverize;
                    speed = 0f;
                    splashDamageRadius = 44f;
                    //instantDisappear = true;
                    lifetime = 2f;
                    shieldDamageMultiplier = 0.25f;
                    splashDamage = 70f;
                    buildingDamageMultiplier = 0.68f;
                    killShooter = true;
                    hittable = false;
                    collidesAir = true;
                }};
            }});
        }};
        wickC = new UnitType("wick-c"){{
            playerControllable = false;
            logicControllable = false;
            flying = true;
            aiController = FlyingSuicideAI::new;
            speed = 3.1f;
            drag = 0.04f;
            accel = 0.08f;
            hitSize = 8f;
            health = 95;
            engineSize = 2.25f;
            engineOffset = 5.25f;
            range = 40f;
            itemCapacity = 0;
            createWreck = false;
            useUnitCap = false;
            hidden = true;
            constructor = TimedKillUnit::create;
            targetPriority = -1f;
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            lifetime = 2400f;
            lowAltitude = true;

            parts.add(new RingPart(){{
                y = -1f;
                stroke = 1f;
                radius = engineSize * 1.4f;
                //layer = Layer.flyingUnit + 1f;
                progress = PartProgress.life;
            }});

            weapons.add(new Weapon(){{
                shootOnDeath = true;
                targetUnderBlocks = false;
                reload = 24f;
                shootCone = 180f;
                ejectEffect = Fx.none;
                shootSound = Sounds.explosionCrawler;
                shootSoundVolume = 0.4f;
                x = shootY = 0f;
                mirror = false;
                bullet = new BulletType(){{
                    collidesTiles = false;
                    collides = false;

                    rangeOverride = 25f;
                    hitEffect = Fx.pulverize;
                    speed = 0f;
                    splashDamageRadius = 44f;
                    //instantDisappear = true;
                    lifetime = 2f;
                    shieldDamageMultiplier = 0.25f;
                    splashDamage = 70f;
                    buildingDamageMultiplier = 0.68f;
                    killShooter = true;
                    hittable = false;
                    collidesAir = true;
                }};
            }});
        }};
        
        dynamite = new UnitType("dynamite"){{
            flying = true;
            speed = 2.1f;
            drag = 0.04f;
            accel = 0.058f;
            hitSize = 12f;
            health = 420;
            engineSize = 2.75f;
            engineOffset = 7.7f;
            //range = 90f;
            itemCapacity = 15;
            lowAltitude = true;
            constructor = UnitEntity::create;
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;

            weapons.add(
            new Weapon(){{
                shootOnDeath = true;
                useAttackRange = false;
                controllable = false;
                reload = 60f;
                shootCone = 180f;
                ejectEffect = Fx.none;
                shootSound = Sounds.explosionCrawler;
                shootSoundVolume = 0.7f;
                x = shootY = 0f;
                mirror = false;
                bullet = new BulletType(){{
                    collidesTiles = false;
                    collides = false;
                    hitEffect = Fx.pulverize;
                    speed = 0f;
                    splashDamageRadius = 60f;
                    //instantDisappear = true;
                    lifetime = 2f;
                    shieldDamageMultiplier = 0.3f;
                    splashDamage = 187f;
                    buildingDamageMultiplier = 0.68f;
                    killShooter = true;
                    hittable = false;
                    collidesAir = true;
                }};
            }},
            new Weapon("terra-dynamite-weapon"){{
                x = 13f / 4f;
                y = -5f / 4f;
                reload = 13f;
                rotate = true;
                rotateSpeed = 5f;
                shootSound = Sounds.shootSap;
                bullet = new SapBulletType(){{
                    sapStrength = 0.5f;
                    length = 95f;
                    damage = 19f;
                    shootEffect = Fx.shootSmall;
                    hitColor = color = Color.valueOf("bf92f9");
                    despawnEffect = Fx.none;
                    width = 0.4f;
                    lifetime = 25f;
                    knockback = -0.4f;
                }};
            }});
        }};
                
        incident = new UnitType("incident"){{
            flying = true;
            speed = 1.6f;
            drag = 0.04f;
            accel = 0.042f;
            hitSize = 19f;
            health = 1150;
            armor = 6;
            targetFlags = new BlockFlag[]{BlockFlag.generator, BlockFlag.battery, BlockFlag.core, null};
            engineSize = 3.5f;
            engineOffset = 7f;
            //range = 70f;
            itemCapacity = 40;
            lowAltitude = true;
            constructor = UnitEntity::create;
            immunities = ObjectSet.with(StatusEffects.sapped);
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            abilities.add(new SpawnDeathAbility(wickC, 3, 11f));

            weapons.add(
            new Weapon("terra-incident-mount"){{
                x = 24f / 4f;
                y = -1f / 4f;
                shootY = 4f;
                shootSound = Sounds.shootAvert;
                reload = 28f;
                rotate = true;
                shoot = new ShootSpread() {{
                    shots = 2;
                    spread = 10f;
                }};
                bullet = new SapBulletType(){{
                    sapStrength = 0.4f;
                    length = 75f;
                    damage = 22f;
                    shootEffect = Fx.shootSmall;
                    hitColor = color = Color.valueOf("bf92f9");
                    despawnEffect = Fx.none;
                    width = 0.5f;
                    lifetime = 25f;
                    knockback = -0.4f;
                }};
            }},
            new Weapon("terra-incident-weapon"){{
                x = 31f / 4f;
                y = 13f / 4f;
                shootY = 1f;
                shootSound = Sounds.shootAfflict;
                reload = 135f;
                recoil = 0.8f;
                rotate = true;
                rotateSpeed = 1.2f;
                rotationLimit = 35f;
                layerOffset = -0.001f;
                parts.addAll(
                    new RegionPart("-part") {{
                        mirror = true;
                        progress = PartProgress.recoil;
                        moveX = 0.75f;
                        outline = false;
                        under = true;
                    }},
                    new RegionPart("-part-outline") {{
                        mirror = true;
                        progress = PartProgress.recoil;
                        moveX = 0.75f;
                        outline = false;
                        under = true;
                    }}
                );
                bullet = new BasicBulletType(){{
                    rangeOverride = 140f;
                    speed = 3f;
                    damage = 115f;
                    splashDamage = 43f;
                    splashDamageRadius = 2.6f * 8;
                    drag = 0.02f;
                    width = 4f;
                    height = 16f;
                    shrinkX = -1f;
                    shrinkY = 0.5f;
                    shrinkInterp = Interp.circleIn;
                    sprite = "circle-bullet";
                    backColor = Pal.sapBulletBack;
                    frontColor = lightningColor = Pal.sapBullet;
                    lifetime = 115f;
                    despawnSound = hitSound = Sounds.explosionAfflict;
                    status = StatusEffects.sapped;
                    statusDuration = 300f;
                    buildingDamageMultiplier = 0.5f;
                    hitEffect = despawnEffect = new WaveEffect(){{
                        colorFrom = colorTo = Pal.sapBulletBack;
                        sizeTo = 11f;
                        strokeFrom = 6f;
                        lifetime = 13f;
                    }};
                    bulletInterval = 8f;
                    intervalBullets = 1;
                    fragBullets = 7;
                    intervalBullet = fragBullet = new LightningBulletType(){{
                        damage = 12f;
                        collidesAir = false;
                        lightningLength = 5;
                        lightningColor = Pal.sapBulletBack;
                        hitSoundVolume = 0.3f;
                        hitSoundPitch = 0.7f;
                        lightningLengthRand = 3;
                        buildingDamageMultiplier = 0.15f;
                    }};
                }};
            }});
        }};
        
        sapEnergyMissile = new MissileUnitType("sap-energy-missile"){{
            speed = 4.6f;
            rotateSpeed = 8f;
            hitSize = 6f;
            health = 68f;
            maxRange = 4f;
            outlines = false;
            engineOffset = 1f;
            engineSize = 4f;
            engineLayer = 109.9f;
            engineColor = trailColor = Pal.sapBullet;
            trailLength = 12;
            flyingLayer = 110f;
            hidden = false;
            targetable = false;
            drawSoftShadow = false;
            constructor = TimedKillUnit::create;
            lifetime = 70f;
            shadowElevation = 0f;

            weapons.add(new Weapon() {{
                shootSound = Sounds.none;
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                shootOnDeath = true;
                shootOnDeathEffect = Fx.massiveExplosion;
                bullet = new ExplosionBulletType(78f, 33f){{
                    shootEffect = new WrapEffect(Fx.shootQuellPulse, Pal.suppress);
                    collidesAir = true;
                    status = TerraStatusEffects.energyOverload;
                    statusDuration = 80f;
                    buildingDamageMultiplier = 0.5f;
                }};
            }});
        }};

        catastrophe = new UnitType("catastrophe"){{
            flying = true;
            speed = 1.2f;
            rotateSpeed = 2.1f;
            drag = 0.04f;
            accel = 0.042f;
            hitSize = 31f;
            softShadowScl = 0.8f;
            health = 8600;
            armor = 14;
            targetFlags = new BlockFlag[]{BlockFlag.reactor, BlockFlag.core, null};
            engineSize = 6f;
            engineOffset = 13f;
            //range = 120f;
            itemCapacity = 60;
            lowAltitude = true;
            constructor = UnitEntity::create;
            immunities = ObjectSet.with(StatusEffects.sapped);
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            abilities.add(new UnitSpawnAbility(wickC, 480f, 76f / 4f, -28f / 4f), new UnitSpawnAbility(wickC, 480f, -76f / 4f, -28f / 4f), 
            new ShieldArcAbility(){{
                region = "terra-catastrophe-shield";
                radius = 31f;
                angle = 146f;
                regen = 1.4f;
                cooldown = 60f * 4f;
                max = 4000f;
                width = 8f;
                whenShooting = false;
                chanceDeflect = 0.25f;
                missileUnitMultiplier = 0.5f;
            }});

            BulletType sapper = new LaserBulletType(){{
                damage = 28f;
                recoil = 0f;
                sideAngle = 90f;
                sideWidth = 0.8f;
                sideLength = 30f;
                status = StatusEffects.sapped;
                statusDuration = 90f;
                length = 130f;
                colors = new Color[]{Pal.sapBullet.cpy().a(0.4f), Pal.sapBullet, Color.white};
                knockback = -0.1f;
            }};

            weapons.add(
            new Weapon("terra-catastrophe-weapon"){{
                x = 35f / 4f;
                y = -19f / 4f;
                shootSound = Sounds.shootScepterSecondary;
                reload = 16f;
                rotate = true;
                mirror = false;
                inaccuracy = 4f;
                layerOffset = 0.002f;
                shootY = 20f / 4;
                recoils = 2;
                recoil = 0.5f;
                shoot = new ShootAlternate() {{
                    spread = 10f / 4;
                }};
                parts.add(
                    new RegionPart("-barrel-l") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 0;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -1f;
                    }},
                    new RegionPart("-barrel-r") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 1;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -1f;
                    }}
                );
                bullet = sapper;
            }},
            new Weapon("terra-catastrophe-weapon"){{
                x = -35f / 4f;
                y = -19f / 4f;
                shootSound = Sounds.shootScepterSecondary;
                reload = 18f;
                rotate = true;
                mirror = false;
                inaccuracy = 4f;
                layerOffset = 0.002f;
                shootY = 20f / 4;
                recoils = 2;
                recoil = 0.5f;
                shoot = new ShootAlternate() {{
                    spread = 10f / 4;
                }};
                parts.add(
                    new RegionPart("-barrel-l") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 0;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -1f;
                    }},
                    new RegionPart("-barrel-r") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 1;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -1f;
                    }}
                );
                bullet = sapper;
            }},
            new Weapon("terra-sap-launcher"){{
                x = 54f / 4f;
                y = 9f / 4f;
                shootY = 5f;
                shootSound = TerraSounds.shootLaunch;
                reload = 190f;
                rotate = true;
                rotateSpeed = 1.2f;
                baseRotation = -45;
                rotationLimit = 90f;
                mirror = true;
                predictTarget = false;
                layerOffset = -0.002f;
                shootCone = 20f;
                shoot = new ShootAlternate() {{
                    shots = 5;
                    shotDelay = 9f;
                    barrels = 3;
                    spread = 4f;
                }};
                bullet = new BulletType(){{
                    shootEffect = Fx.sparkShoot;
                    smokeEffect = Fx.shootSmokeTitan;
                    hitColor = Pal.suppress;
                    shake = 1f;
                    speed = 0.001f;
                    keepVelocity = false;

                    spawnUnit = sapEnergyMissile;
                }};
            }});
        }};

        inevitabilityCore = new UnitType("inevitability-core"){{
            playerControllable = false;
            logicControllable = false;
            flying = true;
            speed = 4f;
            drag = 0.04f;
            accel = 0.08f;
            hitSize = 8f;
            health = 4000f;
            targetFlags = new BlockFlag[]{BlockFlag.core, BlockFlag.turret, null};
            engineSize = 1f;
            engineOffset = 0f;
            range = 80f;
            itemCapacity = 0;
            //useUnitCap = false;
            hidden = false;
            constructor = TimedKillUnit::create;
            immunities = ObjectSet.with(StatusEffects.sapped);
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            lifetime = 7500f;
            setEnginesMirror(
                new UnitEngine(4f, 4f, 2f, 45f),
                new UnitEngine(4f, -4f, 2f, 315f)
            );
            parts.add(new RingPart(){{
                layer = Layer.flyingUnit + 1f;
                stroke = 1f;
                radius = hitSize * 0.25f;
                progress = PartProgress.life;
            }});

            weapons.add(new Weapon(){{
                mirror = false;
                x = 0f;
                y = 0f;
                shootY = 0f;
                shootSound = Sounds.shootAvert;
                shootSoundVolume = 0.3f;
                shootCone = 361f;
                inaccuracy = 360f;
                reload = 4f;
                bullet = new BasicBulletType(){{
                    speed = 5.6f;
                    lifetime = 30f;
                    damage = 42f;
                    homingPower = 0.2f;
                    width = 4.4f;
                    height = 7f;
                    shrinkY = 0.2f;
                    hitColor = backColor = trailColor = Pal.sapBulletBack;
                    frontColor = Pal.sapBullet;
                    trailWidth = 1f;
                    trailLength = 4;
                    despawnEffect = hitEffect = Fx.none;
                    fragRandomSpread = 20f;
                    fragBullets = 1;
                    fragBullet = new SapBulletType(){{
                        sapStrength = 0.68f;
                        width = 0.7f;
                        length = 52f;
                        damage = 31f;
                        shootEffect = smokeEffect = despawnEffect = Fx.none;
                        color = hitColor = Pal.sapBulletBack;
                        lifetime = 18f;
                        knockback = -0.3f;
                    }};
                }};
            }});
        }};

        inevitability = new UnitType("inevitability"){{
            flying = true;
            speed = 0.7f;
            rotateSpeed = 1.3f;
            drag = 0.04f;
            accel = 0.03f;
            hitSize = 36f;
            softShadowScl = 0.7f;
            health = 24000;
            armor = 21;
            targetFlags = new BlockFlag[]{BlockFlag.core, BlockFlag.turret, null};
            engineSize = 5.75f;
            engineOffset = 14f;
            setEnginesMirror(
                new UnitEngine(17f, -9f, 5f, -45f)
            );
            //range = 120f;
            itemCapacity = 90;
            lowAltitude = true;
            constructor = UnitEntity::create;
            immunities = ObjectSet.with(StatusEffects.sapped, StatusEffects.electrified, TerraStatusEffects.impactStun);
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            abilities.addAll(
                new ShieldRegenFieldAbility(1000f, 3000f, 1200f, 120f), 
                new SuppressionFieldAbility(){{
                    range = 180f;
                    maxDelay = 60f;
                    layer = 89f;
                    reload = 600f;
                }}, 
                new SpawnDeathAbility(inevitabilityCore, 1, 11f));
            weapons.add(
            new Weapon("terra-inevitability-mount"){{
                x = 79f / 4f;
                y = -10f / 4f;
                shootSound = Sounds.shootAvert;
                reload = 24f;
                rotate = true;
                inaccuracy = 6f;
                shoot = new ShootPattern() {{
                    shots = 4;
                    shotDelay = 2f;
                }};
                bullet = new BasicBulletType(){{
                    speed = 5.6f;
                    lifetime = 30f;
                    damage = 42f;
                    width = 4.4f;
                    height = 7f;
                    shrinkY = 0.2f;
                    hitColor = backColor = trailColor = Pal.sapBulletBack;
                    frontColor = Pal.sapBullet;
                    trailWidth = 1f;
                    trailLength = 4;
                    despawnEffect = hitEffect = Fx.none;
                    fragRandomSpread = 20f;
                    fragBullets = 1;
                    fragBullet = new SapBulletType(){{
                        sapStrength = 0.34f;
                        width = 0.7f;
                        length = 52f;
                        damage = 31f;
                        shootEffect = smokeEffect = despawnEffect = Fx.none;
                        color = hitColor = Pal.sapBulletBack;
                        lifetime = 18f;
                        knockback = -0.3f;
                    }};
                }};
            }},
            new Weapon("terra-small-sap-launcher"){{
                x = 37f / 4f;
                y = -29f / 4f;
                shootY = 2.5f;
                shootSound = TerraSounds.shootLaunch;
                reload = 87f;
                rotate = true;
                rotateSpeed = 3.2f;
                shoot = new ShootAlternate() {{
                    shots = 3;
                    shotDelay = 9f;
                    barrels = 2;
                    spread = 3.5f;
                }};
                predictTarget = false;
                bullet = new BulletType(){{
                    shootEffect = Fx.sparkShoot;
                    hitColor = Pal.suppress;
                    shake = 0.4f;
                    speed = 0.001f;
                    keepVelocity = false;

                    spawnUnit = sapEnergyMissile;
                }};
            }},
            new Weapon("terra-railgun"){{
                x = 0f;
                y = 0f;
                shootY = 5f;
                layerOffset = -0.01f;
                shootSound = Sounds.shootSmite;
                chargeSound = TerraSounds.railGunCharge;
                soundPitchMin = 0.93f;
                reload = 246f;
                recoilTime = 173f;
                minWarmup = 0.8f;
                rotate = true;
                rotateSpeed = 0.6f;
                shake = 3f;
                mirror = false;
                shoot = new ShootPattern() {{
                    firstShotDelay = 148f;
                }};
                parts.addAll(
                    new RegionPart("-antenna-charge-line-l") {{
                        mirror = true;
                        progress = PartProgress.charge;
                        y = 30f;
                        color = Color.valueOf("ffd37f00");
                        colorTo = Color.valueOf("ffd37fff");
                        under = true;
                        outline = false;
                        moves.addAll(
                            new PartMove(){{
                                progress = PartProgress.warmup;
                                x = -1;
                            }},
                            new PartMove(){{
                                progress = PartProgress.recoil;
                                y = -7;
                            }}
                        );
                    }},
                    new RegionPart("-antenna-l") {{
                        mirror = true;
                        progress = PartProgress.warmup;
                        y = 5.75f - 10f;
                        moveY = 10f;
                        moveX = -1f;
                        under = true;
                        moves.addAll(
                            new PartMove(){{
                                progress = PartProgress.recoil;
                                y = -7;
                            }}
                        );
                    }},
                    new RegionPart("-arrow") {{
                        mirror = false;
                        progress = PartProgress.charge;
                        y = 17.5f;
                        color = Color.valueOf("ffd37f00");
                        colorTo = Color.valueOf("ffd37fff");
                        outline = false;
                    }},
                    new RegionPart("-arrow") {{
                        mirror = false;
                        progress = PartProgress.charge.delay(0.333f);
                        y = 27.5f;
                        color = Color.valueOf("ffd37f00");
                        colorTo = Color.valueOf("ffd37fff");
                        outline = false;
                    }},
                    new RegionPart("-arrow") {{
                        mirror = false;
                        progress = PartProgress.charge.delay(0.666f);
                        y = 37.5f;
                        color = Color.valueOf("ffd37f00");
                        colorTo = Color.valueOf("ffd37fff");
                        outline = false;
                    }}
                );
                bullet = new BasicBulletType(){{
                    sprite = "missile-large";
                    hitColor = trailColor = backColor = Color.valueOf("ffd37f");
                    speed = 8.4f;
                    lifetime = 53f;
                    damage = 840f;
                    buildingDamageMultiplier = 0.85f;
                    knockback = 9f;
                    impact = true;
                    targetMissiles = false;
                    reflectable = false;
                    pierceArmor = true;
                    despawnShake = 8f;
                    hitShake = 2.3f;
                    hitSize = 14f;
                    width = 18f;
                    height = 22f;
                    trailWidth = 5f;
                    trailLength = 26;
                    shrinkY = 0.2f;
                    pierce = true;
                    pierceCap = 5;
                    pierceBuilding = true;
                    status = TerraStatusEffects.impactStun;
                    statusDuration = 40f;
                    smokeEffect = Fx.shootSmokeTitan;
                    hitSound = despawnSound = Sounds.explosionTitan;
                    hitEffect = despawnEffect = new ParticleEffect(){{
                        lifetime = 128f;
                        layer = 122f;
                        particles = 17;
                        cone = 360f;
                        length = 90f;
                        interp = Interp.circleOut;
                        colorFrom = Color.valueOf("ffd37f");
                        colorTo = Color.valueOf("ffd37f00");
                        sizeFrom = 42f;
                        region = "circle-shadow";
                    }};
                }};
            }});
        }};

        eternityMissile = new MissileUnitType("eternity-missile"){{
            targetAir = true;
            speed = 7.6f;
            rotateSpeed = 6;
            maxRange = 5f;
            health = 70;
            homingDelay = 3f;
            lowAltitude = true;
            outlineColor = Pal.darkerMetal;
            engineSize = 3f;
            engineColor = trailColor = Pal.sapBulletBack;
            engineLayer = Layer.effect;
            deathExplosionEffect = Fx.none;
            loopSoundVolume = 0.1f;
            hidden = false;
            softShadowScl = 0.8f;
            immunities = ObjectSet.with(
                StatusEffects.sapped, StatusEffects.electrified, StatusEffects.shocked, StatusEffects.unmoving, 
                TerraStatusEffects.impactStun, TerraStatusEffects.energyOverload, TerraStatusEffects.singularEvaporation, TerraStatusEffects.crystalization
            );

            parts.add(new ShapePart(){{
                layer = Layer.effect;
                circle = true;
                y = -0.25f;
                radius = 1.5f;
                color = Pal.suppress;
                colorTo = Color.white;
                progress = PartProgress.life.curve(Interp.pow5In);
            }});

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                shootOnDeath = true;
                bullet = new ExplosionBulletType(100f, 45f){{
                    collidesAir = true;
                    suppressionRange = 140f;
                    shootEffect = new ExplosionEffect(){{
                        lifetime = 50f;
                        waveStroke = 5f;
                        waveLife = 8f;
                        waveColor = Color.white;
                        sparkColor = smokeColor = Pal.suppress;
                        waveRad = 40f;
                        smokeSize = 4f;
                        smokes = 7;
                        smokeSizeBase = 0f;
                        sparks = 10;
                        sparkRad = 40f;
                        sparkLen = 6f;
                        sparkStroke = 2f;
                    }};
                }};
            }});
        }};
        
        eternity = new UnitType("eternity"){{
            flying = true;
            speed = 0.53f;
            rotateSpeed = 0.9f;
            drag = 0.04f;
            accel = 0.03f;
            hitSize = 75f;
            softShadowScl = 1f;
            health = 88000;
            armor = 56;
            targetFlags = new BlockFlag[]{BlockFlag.reactor, BlockFlag.core, BlockFlag.turret, null};
            outlineRadius = 6;
            crashDamageMultiplier = 10;
            targetPriority = 4f;
            fallSpeed = 0.01f;
            faceTarget = true;
            engineSize = 7f;
            engineOffset = 110f / 4f;
            setEnginesMirror(
                new UnitEngine(104f / 4f, -93f / 4f, 8f, 315f),
                new UnitEngine(202f / 4f, -84f / 4f, 9f, 315f)
            );
            range = 210f;
            itemCapacity = 200;
            lowAltitude = true;
            constructor = UnitEntity::create;
            immunities = ObjectSet.with(
                StatusEffects.sapped, StatusEffects.electrified, StatusEffects.shocked, StatusEffects.unmoving, 
                TerraStatusEffects.impactStun, TerraStatusEffects.energyOverload, TerraStatusEffects.zapped, TerraStatusEffects.singularEvaporation, TerraStatusEffects.crystalization
            );
            healColor = Pal.suppress;
            outlineColor = Pal.darkerMetal;
            parts.addAll(
                new RegionPart("-part"){{
                    mirror = false;
                    layer = Layer.flyingUnitLow - 0.003f;
                    color = Color.valueOf("cccccc");
                    outline = false;
                }}
            );
            abilities.addAll(
                new SuppressionFieldAbility(){{
                    range = 450f;
                    maxDelay = 60f;
                    reload = 1200f;
                    y = -5f;
                    orbRadius = 3.4f;
                    orbSinScl = 3f;
                    particleSize = 6;
                    layer = Layer.flyingUnitLow - 0.002f;
                }},
                new SuppressionFieldAbility(){{
                    active = false;
                    y = 160f / 4f;
                    orbRadius = 13f;
                    orbMidScl = 0.4f;
                    orbSinScl = 4f;
                    particleSize = 6;
                }},
                new RegenAbility() {{
                    amount = 3.2f;
                }}
            );

            Weapon sapLauncher = new Weapon("terra-sap-launcher-2"){{
                shootY = 4.5f;
                rotate = true;
                rotateSpeed = 2.5f;
                shootSound = Sounds.shootSalvo;
                ejectEffect = Fx.none;
                reload = 92f;
                shake = 2f;
                
                shoot = new ShootAlternate(){{
                    shots = 12;
                    shotDelay = 1.3f;
                    spread = 4f;
                    barrels = 3;
                }};

                bullet = new MissileBulletType(){{
                    homingPower = 0.2f;
                    speed = 8.2f;
                    damage = 33;
                    width = 7f;
                    height = 15f;
                    shrinkX = shrinkY = 0f;
                    drag = -0.003f;
                    keepVelocity = false;
                    splashDamageRadius = 35f;
                    splashDamage = 42f;
                    lifetime = 42f;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 2;
                    trailColor = backColor = hitColor = Pal.suppress;
                    frontColor = Color.white;
                    hitEffect = despawnEffect = Fx.blastExplosion;
                }};
            }};
            Weapon sapPlasma = new Weapon("terra-eternity-plasma-gun"){{
                shootY = 4f;
                rotate = true;
                rotateSpeed = 3.3f;
                shootSound = TerraSounds.shootHeavy;
                ejectEffect = Fx.none;
                reload = 188f;
                cooldownTime = 90f;
                shake = 4f;
                parentizeEffects = true;
                mirror = false;

                bullet = new BasicBulletType(){{
                    sprite = "terra-plasma";
                    speed = 19.2f;
                    velocityScaleRandMin = 0.4f;
                    damage = 226;
                    buildingDamageMultiplier = 0.9f;
                    shieldDamageMultiplier = 1.8f;
                    width = 11f;
                    height = 11f;
                    shrinkX = shrinkY = -2f;
                    shrinkInterp = Interp.smooth2;
                    hitSound = Sounds.explosionTitan;
                    despawnHit = true;
                    hittable = false;
                    reflectable = false;
                    drag = 0.05f;
                    keepVelocity = false;
                    splashDamageRadius = 50f;
                    splashDamage = 99f;
                    lifetime = 142f;
                    lightRadius = 88f;
                    lightOpacity = 0.5f;
                    trailColor = backColor = hitColor = lightColor = Pal.suppress;
                    frontColor = Color.white;
                    hitEffect = despawnEffect = new MultiEffect(TerraFx.circleFadeBig, new WrapEffect(Fx.shootQuellPulse, Pal.suppress));
                    shootEffect = new Effect(26f, e -> {
                        color(Pal.suppress);
                        Drawf.tri(e.x, e.y, 9f * e.fout(), 80f - (20f * e.fin()), e.rotation);
                        for (int i = 0; i < 2; i++) {
                            Drawf.tri(e.x, e.y, 3f * e.fout(), 25f, e.rotation + (5f + (e.fin(Interp.circleOut) * 30f)) * Mathf.signs[i]);
                        }
                    });
                    status = TerraStatusEffects.energyOverload;
                    statusDuration = 90f;
                    intervalBullets = 3;
                    bulletInterval = 7.5f;
                    intervalDelay = 30f;
                    fragBullets = 12;
                    intervalBullet = fragBullet = new LaserBoltBulletType(5.2f, 26){{
                        lifetime = 45f;
                        rotateSpeed = 6f;
                        backColor = lightColor = trailColor = Pal.suppress;
                        frontColor = Color.white;
                        hitEffect = despawnEffect = smokeEffect = trailEffect = new Effect(8, e -> {
                            color(Color.white, Pal.suppress, e.fin());
                            stroke(0.5f + e.fout());
                            Lines.circle(e.x, e.y, e.fin() * 5f);
                    
                            Drawf.light(e.x, e.y, 23f, Pal.suppress, e.fout() * 0.7f);
                        });
                        despawnSound = Sounds.shootElude;
                        trailInterval = lifetime / 4 + 0.01f;
                        status = TerraStatusEffects.energyOverload;
                        statusDuration = 20f;
                    }};
                }};
            }};
            Weapon sapLasers = new Weapon("terra-dual-mount-purple"){{
                shootY = 10f;
                rotate = true;
                mirror = false;
                layerOffset = -0.005f;
                rotateSpeed = 2.25f;
                shootSound = TerraSounds.shootFastLaser;
                ejectEffect = Fx.none;
                reload = 200f;
                recoil = 0.4f;
                recoilTime = 90f;
                shake = 1.2f;

                shoot = new ShootMulti(
                    new ShootAlternate() {{
                        spread = 10f;
                        shots = 2;
                        barrels = 2;
                    }}, new ShootPattern(), 
                    new ShootPattern() {{
                        shots = 8;
                        shotDelay = 3f;
                        firstShotDelay = 20f;
                    }}, new ShootPattern() {{
                        shots = 3;
                        shotDelay = 20f;
                        firstShotDelay = 40f + 8 * 3;
                    }}
                );
                parts.add(
                    new RegionPart("-barrels") {{
                        mirror = false;
                        recoilIndex = 1;
                        progress = PartProgress.recoil;
                        moveY = -2f;
                    }}
                );

                bullet = new RailBulletType() {{
                    length = 333f;
                    damage = 168f;
                    buildingDamageMultiplier = 1.4f;
                    shieldDamageMultiplier = 1.2f;
                    armorMultiplier = 0.2f;
                    hitColor = Pal.suppress;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = TerraFx.shootRing2;
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.85f;
                    pierce = true;
                    status = StatusEffects.sapped;
                    statusDuration = 75f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }};

            weapons.add(copyAndMove(sapPlasma, 203f / 4f, -30f / 4f));
            weapons.add(copyAndMoveAnd(sapPlasma, -203f / 4f, -30f / 4f, w -> {w.reload = 222f;}));
            weapons.add(copyAndMove(sapLauncher, 127f / 4f, -73f / 4f));
            weapons.add(copyAndMove(sapLasers, 0f, 30.5f / 4f));
            weapons.add(
            new Weapon("terra-eternity-mount"){{
                x = 75f / 4f;
                y = 9f / 4f;
                shootY = 2f;
                rotate = true;
                rotateSpeed = 1.8f;
                shootSound = TerraSounds.acceleratinglaserloop;
                shootSoundVolume = activeSoundVolume = 0.6f;
                reload = 130f;
                continuous = true;
                parentizeEffects = true;
                shake = 0.6f;
                alternate = false;
                
                bullet = new AcceleratingLaserBulletType(90f){{
                    maxLength = 230f;
                    maxRange = 230f;
                    oscOffset = 0.3f;
                    lifetime = 200;
                    width = 20f;
                    collisionWidth = 10f;
                    status = TerraStatusEffects.energyOverload;
                    statusDuration = 120f;
                    colors = new Color[]{Pal.suppress.cpy().a(0.3f), Pal.suppress, Color.white};
                    pierceCap = 3;
                    pierceBuilding = true;
                    hitColor = Pal.suppress;
                    shootEffect = hitEffect = new Effect(27f, e ->
                    Angles.randLenVectors(e.id, 8, 90f * e.fin(), e.rotation, 80f, (x, y) -> {
                        float angle = Mathf.angle(x, y);
                        color(Pal.suppress, e.fin());
                        Lines.stroke(1.5f);
                        Lines.lineAngleCenter(e.x + x, e.y + y, angle, e.fslope() * 13f);
                    }));
                }};
            }},
            new Weapon("terra-rocket-launcher") {{
                reload = 130f;
                mirror = true;
                rotate = false;
                x = 225f / 4f;
                y = 10.5f / 4f;
                shootSound = TerraSounds.shootLaunch;
                shootSoundVolume = 0.4f;
                baseRotation = -45;
                shootY = 2;
                shoot = new ShootMulti(new ShootAlternate() {{
                    spread = 7;
                    shots = 3;
                    barrels = 3;
                }}, new ShootPattern() {{
                    shots = 5;
                    shotDelay = 3.5f;
                }});
                velocityRnd = 0.2f;
                shootCone = 165;
                inaccuracy = 6;
                layerOffset = -0.001f;
                recoil = 1;
                shake = 0.5f;
                predictTarget = false;
                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    smokeEffect = Fx.shootSmokeTitan;
                    hitColor = Pal.suppress;
                    shake = 1f;
                    speed = 0.001f;
                    keepVelocity = false;
                    collidesAir = true;

                    spawnUnit = eternityMissile;
                }};
            }},
            new Weapon("terra-eternity-singularity") {{
                reload = 1124f;
                mirror = false;
                rotate = true;
                rotateSpeed = 14f;
                rotationLimit = 120f;
                x = 0f;
                y = 160f / 4f;
                shootSound = TerraSounds.shootBlackhole;
                shootY = 0;
                recoil = 0;
                shake = 25f;
                minWarmup = 0.97f;
                shootWarmupSpeed = 0.033f;
                targetInterval = 5f;
                targetSwitchInterval = 10f;
                parts.addAll(
                    new BlackHolePart(){{
                        color = Pal.suppress;
                        size = 0f;
                        sizeTo = 10f;
                        edge = 0f;
                        edgeTo = 14f * 1.2f;
                        progress = growProgress = PartProgress.reload.inv().delay(0.2f).clamp().curve(Interp.smooth);
                    }},
                    
                    new HaloPart() {{
                        tri = true;
                        radius = 8f;
                        layer = Layer.effect;
                        haloRotation = 0;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 2;
                        triLengthTo = 22;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv());
                    }},
                    new HaloPart() {{
                        tri = true;
                        radius = 8f;
                        layer = Layer.effect;
                        haloRotation = 0;
                        shapeRotation = 180;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 2;
                        triLengthTo = 2f;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv());
                    }},
                    
                    new HaloPart() {{
                        tri = true;
                        radius = 5f;
                        layer = Layer.effect;
                        haloRotation = 25;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 0;
                        triLengthTo = 6;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv()).delay(0.2f);
                    }},
                    new HaloPart() {{
                        tri = true;
                        radius = 5f;
                        layer = Layer.effect;
                        haloRotation = 25;
                        shapeRotation = 180;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 0;
                        triLengthTo = 1.5f;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv()).delay(0.2f);
                    }},
                    new HaloPart() {{
                        tri = true;
                        radius = 5f;
                        layer = Layer.effect;
                        haloRotation = -25;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 0;
                        triLengthTo = 6;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv()).delay(0.2f);
                    }},
                    new HaloPart() {{
                        tri = true;
                        radius = 5f;
                        layer = Layer.effect;
                        haloRotation = -25;
                        shapeRotation = 180;
                        haloRadius = haloRadiusTo = 19;
                        strokeTo = 2;
                        shapes = 1;
                        triLength = 0;
                        triLengthTo = 1.5f;
                        color = Pal.suppress;
                        progress = PartProgress.warmup.mul(PartProgress.reload.inv()).delay(0.2f);
                    }}
                );
                bullet = new BlackHoleBulletType(1.1f, 168f){{
                    lifetime = 300f;
                    shieldDamageMultiplier = 4f;
                    armorMultiplier = 0f;
                    color = Pal.suppress;
                    damageRadius = 14f * 1.2f;
                    growTime = 0f;
                    shrinkTime = 20f;
                    status = TerraStatusEffects.singularEvaporation; //somehow didn't work...
                    statusDuration = 180f;
                    keepVelocity = false;
                    intervalBullets = 1;
                    bulletInterval = 1f;
                    intervalBullet = new BulletType(){{
                        speed = 0f;
                        damage = 0f;
                        lifetime = 0f;
                        instantDisappear = true;
                        shootEffect = despawnEffect = hitEffect = smokeEffect = Fx.none;
                        splashDamage = 0f;
                        splashDamageRadius = 14f * 1.2f;
                        status = TerraStatusEffects.singularEvaporation; //work...
                        statusDuration = 180f;
                    }};
                }};
            }},
            new Weapon("terra-last") {{
                reload = 60f;
                mirror = false;
                shootOnDeath = true;
                controllable = false;
                display = false;
                shootCone = 360f;
                x = 0f;
                y = 0f;
                shootY = 0;
                recoil = 0;
                bullet = new BlackHoleBulletType(0f, 142f){{
                    lifetime = 500f;
                    shieldDamageMultiplier = 4f;
                    armorMultiplier = 0f;
                    color = Pal.suppress;
                    damageRadius = 30f;
                    suctionRadius = 300f;
                    growTime = 40f;
                    shrinkTime = 60f;
                    status = TerraStatusEffects.singularEvaporation;
                    loopSoundVolume = 5f;
                    statusDuration = 240f;
                    keepVelocity = false;
                    intervalBullets = 1;
                    bulletInterval = 1f;
                    intervalBullet = new BulletType(){{
                        speed = 0f;
                        damage = 0f;
                        lifetime = 0f;
                        instantDisappear = true;
                        shootEffect = despawnEffect = hitEffect = smokeEffect = Fx.none;
                        splashDamage = 0f;
                        splashDamageRadius = 30f;
                        status = TerraStatusEffects.singularEvaporation;
                        statusDuration = 240f;
                    }};
                }};
            }});
        }};

        //BLUE
        charge = new UnitType("charge"){{
            flying = true;
            speed = 2.3f;
            drag = 0.05f;
            accel = 0.06f;
            hitSize = 7f;
            health = 180;
            armor = 2;
            engineSize = engineOffset = 0f;
            itemCapacity = 15;
            constructor = UnitEntity::create;
            healColor = TerraPal.blueFront;
            outlineColor = Pal.darkerMetal;
            setEnginesMirror(
                new UnitEngine(22f / 4f, -12f / 4f, 2f, -90f)
            );
            weapons.add(new Weapon(){{
                targetUnderBlocks = false;
                reload = 30f;
                ejectEffect = Fx.none;
                shootSoundVolume = 0.4f;
                x = y = shootY = 0f;
                mirror = false;
                rotate = true;
                shootSound = Sounds.shootArc;
                bullet = new ChainLightningBulletType() {{
                    lightningColor = hitColor = TerraPal.blueFront;
                    range = 90;
                    width = 6;
                    shootEffect = new MultiEffect(Fx.colorSparkBig, Fx.shootBigColor);
                    hitEffect = Fx.hitBulletColor;
                    arc = 0.3f;
                    targetRange = 30;
                    damage = 22;
                    status = TerraStatusEffects.zapped;
                    statusDuration = 3f * 60f;
                    shieldDamageMultiplier = 2f;
                    jumpDamageFactor = 0.75f;
                    chainLightning = 2;
                    segmentLength = 3;
                }};
            }});
        }};

        healDrone = new UnitType("heal-drone"){{
            playerControllable = false;
            logicControllable = false;
            flying = true;
            hidden = true; //not done yet
            speed = 3.6f;
            drag = 0.02f;
            accel = 0.03f;
            hitSize = 8f;
            health = 600;
            engineSize = 1.75f;
            engineOffset = 5.5f;
            itemCapacity = 0;
            fallSpeed = 0.06f;
            constructor = UnitEntity::create;
            outlineColor = Pal.darkerMetal;

            weapons.add(new RepairBeamWeapon(){{
                mirror = false;
                shootY = x = y = 0f;
                beamWidth = 0.6f;
                repairSpeed = 0.7f;

                bullet = new BulletType(){{
                    maxRange = 7.5f * 8;
                }};
            }});
        }};
        basicAssemblyDrone = new UnitType("basic-assembly-drone"){{
            controller = u -> new AssemblerAI();

            flying = true;
            drag = 0.06f;
            accel = 0.11f;
            speed = 1.5f;
            health = 75;
            engineSize = 2f;
            engineOffset = 4.5f;
            payloadCapacity = 0f;
            targetable = false;
            bounded = false;

            outlineColor = Pal.darkerMetal;
            isEnemy = false;
            hidden = false;
            useUnitCap = false;
            logicControllable = false;
            playerControllable = false;
            allowedInPayloads = false;
            createWreck = false;
            envEnabled = Env.any;
            envDisabled = Env.none;
            constructor = BuildingTetherPayloadUnit::create;
        }};
        ksi = new UnitType("ksi"){{
            controller = u -> u.team.isAI() ? new BuilderAI(true, 400f) : new CommandAI();
            flying = true;
            targetBuildingsMobile = false;
            isEnemy = false;
            speed = 3.2f;
            rotateSpeed = 9f;
            drag = 0.06f;
            accel = 0.07f;
            mineSpeed = 6.5f;
            mineTier = 1;
            mineWalls = true;
            buildSpeed = 0.75f;
            buildBeamOffset = 20f / 4;
            hitSize = 11f;
            health = 190;
            engineSize = 1.6f;
            engineOffset = 16f / 4f;
            itemCapacity = 60;
            fogRadius = 0f;
            lowAltitude = false;
            researchCostMultiplier = 0f;
            
            constructor = UnitEntity::create;
            outlineColor = Pal.darkerMetal;
            faceTarget = true;
            setEnginesMirror(
                new UnitEngine(19.5f / 4f, 16f / 4, 1.6f, 90f)
            );

            weapons.add(new Weapon("terra-ksi-weapon"){{
                top = false;
                reload = 10f;
                x = 6f / 4f;
                y = 13f / 4f;
                shootY = 2f;
                rotate = top = false;
                mirror = true;
                layerOffset = -0.0001f;
                shootCone = 20f;
                recoil = 1f;
                shootSound = Sounds.shootAlpha;

                bullet = new LaserBoltBulletType(4.2f, 17){{
                    keepVelocity = false;
                    width = 1.5f;
                    height = 6.5f;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    trailWidth = 1.2f;
                    trailLength = 4;
                    shootEffect = Fx.shootSmallColor;
                    smokeEffect = Fx.hitLaserColor;
                    backColor = trailColor = Pal.yellowBoltFront;
                    hitColor = Pal.yellowBoltFront;
                    frontColor = Color.white;
                    lightColor = Pal.yellowBoltFront;

                    lifetime = 60f;
                    buildingDamageMultiplier = 0f;
                    homingPower = 0.04f;
                    healPercent = 1.3f;
                    collidesTeam = true;
                }};
            }});
        }};
        tau = new UnitType("tau"){{
            controller = u -> u.team.isAI() ? new BuilderAI(true, 400f) : new CommandAI();
            flying = true;
            targetBuildingsMobile = false;
            isEnemy = false;
            speed = 3.67f;
            rotateSpeed = 12f;
            drag = 0.035f;
            accel = 0.045f;
            mineSpeed = 7f;
            mineTier = 2;
            mineWalls = true;
            buildSpeed = 1f;
            buildBeamOffset = 22f / 4;
            hitSize = 15f;
            health = 260;
            engineSize = 0f;
            itemCapacity = 100;
            fogRadius = 0f;
            lowAltitude = false;
            researchCostMultiplier = 0f;
            
            constructor = UnitEntity::create;
            outlineColor = Pal.darkerMetal;
            faceTarget = false;
            setEnginesMirror(
                new UnitEngine(20.5f / 4f, 26f / 4, 1.6f, 90f),
                new UnitEngine(20.5f / 4f, -19f / 4f, 1.6f, 90f)
            );

            weapons.add(new Weapon("terra-weird-weapon"){{
                top = false;
                reload = 25f;
                x = 0f;
                y = 0f;
                shootY = 4f;
                layerOffset = -0.002f;
                rotate = true;
                mirror = false;
                rotateSpeed = 9f;
                recoil = 1f;
                shoot = new ShootSpread(){{
                    shots = 3;
                    shotDelay = 5f;
                    spread = 6f;
                }};
                shootSound = Sounds.shootAlpha;

                bullet = new LaserBoltBulletType(4.5f, 19){{
                    keepVelocity = false;
                    width = 1.5f;
                    height = 6.5f;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    trailWidth = 1.2f;
                    trailLength = 4;
                    shootEffect = Fx.shootSmallColor;
                    smokeEffect = Fx.hitLaserColor;
                    backColor = trailColor = Pal.yellowBoltFront;
                    hitColor = Pal.yellowBoltFront;
                    frontColor = Color.white;
                    lightColor = Pal.yellowBoltFront;

                    lifetime = 55f;
                    buildingDamageMultiplier = 0f;
                    homingPower = 0.02f;
                    armorMultiplier = 0.9f;
                    healPercent = 1.6f;
                    collidesTeam = true;
                }};
            }});
        }};

        // reaper = new UnitType("reaper"){{
        //     flying = true;
        //     lowAltitude = true;
        //     speed = 0.7f;
        //     rotateSpeed = 0.6f;
        //     drag = 0.04f;
        //     accel = 0.04f;
        //     hitSize = 70f;
        //     health = 92000;
        //     armor = 62;
        //     engineSize = 0f;
        //     constructor = UnitEntity::create;
        //     outlineColor = Pal.darkerMetal;
        //     targetFlags = new BlockFlag[]{BlockFlag.reactor, BlockFlag.battery, BlockFlag.core, null};
        //     setEnginesMirror(
        //         new UnitEngine(92f / 4f, -110f / 4f, 10f, 315f),
        //         new UnitEngine(142f / 4f, -66f / 4f, 8f, 315f)
        //     );
        //     parts.add(new RegionPart("-under"){{
        //         x = 0f;
        //         y = 0f;
        //         mirror = false;
        //         layerOffset = -1f;
        //     }});
        //     Weapon assault = new Weapon("terra-medium-red-weapon"){{
        //         reload = 38f;
        //         shootY = 6f;
        //         rotate = true;
        //         rotateSpeed = 11f;
        //         mirror = true;
        //         bullet = new BasicBulletType();
        //     }};

        //     weapons.add(copyAndMove(assault, 71f / 4f, 103f / 4f));
        //     weapons.add(copyAndMoveAnd(assault, 75f / 4f, 24f / 4f, w -> {w.reload = 44f;}));
        //     weapons.add(copyAndMoveAnd(assault, 45f / 4f, -15f / 4f, w -> {w.reload = 50f;}));
        //     weapons.add(new Weapon("terra-heavy-rockets"){{
        //         reload = 86f;
        //         x = 130f / 4;
        //         y = 0;
        //         shootY = 0f;
        //         rotate = true;
        //         rotateSpeed = 2.6f;
        //         mirror = true;
        //         shoot = new ShootBarrel(){{
        //             shots = 6;
        //             shotDelay = 2f;
        //             barrels = new float[]{
        //                 0f, 20f / 4, 0f, 
        //                 -9f / 4, 25f / 4, 0f, 
        //                 0f, 29f / 4, 0f, 
        //                 9f / 4, 25f / 4, 0f
        //             };
        //         }};
        //         shootSound = Sounds.shootMissileLong;
        //         bullet = new BasicBulletType(2.6f, 128){{
        //             lifetime = 70f;
        //             splashDamage = damage * 0.5f;
        //             splashDamageRadius = 35f;
        //             scaledSplashDamage = true;
        //             sprite = "terra-strike";
        //             drag = -0.015f;
        //             followAimSpeed = 6f;
        //             width = 7f;
        //             height = 11f;
        //             shrinkY = 0.2f;
        //             hitColor = lightColor = trailColor = backColor = Pal.unitFront;
        //             frontColor = Color.white;
        //             trailWidth = 1.3f;
        //             trailLength = 7;
        //             pierce = true;
        //             pierceCap = 3;
        //             despawnHit = true;
        //             despawnEffect = hitEffect = TerraFx.circleFadeSmall;
        //             despawnSound = Sounds.unitExplode1;
        //         }};
        //     }},
        //     new Weapon("terra-reaper-laser-mount"){{
        //         reload = 142f;
        //         x = 101f / 4;
        //         y = -70f / 4;
        //         shootY = 5f;
        //         rotate = true;
        //         rotateSpeed = 4.2f;
        //         mirror = true;
        //         continuous = true;
        //         cooldownTime = reload * 1.9f;
        //         shootSound = Sounds.beamPlasma;
        //         initialShootSound = Sounds.shootBeamPlasma;
        //         bullet = new ContinuousLaserBulletType(){{
        //             damage = 55f;
        //             length = 220f;
        //             width = 6f;
        //             hitEffect = new Effect(12, e -> {
        //                 color(Pal.unitFront);
        //                 stroke(e.fout() * 2f);
                    
        //                 randLenVectors(e.id, 6, e.finpow() * 18f, (x, y) -> {
        //                     float ang = Mathf.angle(x, y);
        //                     lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
        //                 });
        //             });
        //             drawSize = 420f;
        //             lifetime = 90f;
        //             shake = 0.8f;
        //             despawnEffect = Fx.smokeCloud;
        //             smokeEffect = Fx.none;
        //             status = StatusEffects.melting;

        //             colors = new Color[]{Pal.unitFront.cpy().a(.2f), Pal.unitFront.cpy().a(.5f), Pal.unitFront.cpy().mul(1.2f), Color.white};
        //         }};
        //     }},
        //     new Weapon("terra-reaper-weapon"){{
        //         reload = 900f;
        //         x = 0;
        //         y = 0;
        //         shootY = 60f / 4;
        //         rotate = false;
        //         mirror = false;
        //         recoil = 0f;
        //         bullet = new BasicBulletType();
        //     }});

        //     weapons.add(new SpeedTriggerWeapon("engine", 0.8f, 60f * 3.5f) {{
        //         alwaysContinuous = parentizeEffects = continuous = true;
        //         display = rotate = mirror = false;
        //         baseRotation = 180;
        //         x = 0;
        //         y = -100f / 4;
        //         shootY = 0;
        //         shootSound = Sounds.none;
        //         shootStatus = StatusEffects.fast;
        //         shootStatusDuration = 10f;
        //         bullet = new ContinuousFlameBulletType() {{
        //             damage = 48f;
        //             //recoil = 0.04f;
        //             width = 9f;
        //             layer = Layer.flyingUnitLow - 0.5f;
        //             drawFlare = collides = collidesGround = collidesAir = false;
        //             shootEffect = smokeEffect = Fx.none;
        //             length = 32;
        //             divisions = 20;
        //             intervalBullets = 2;
        //             intervalRandomSpread = 1;
        //             bulletInterval = 2.7f;
        //             colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
        //         }};
        //     }});
        // }};

        // latumFAKE = new NeoplasmUnitType("latum"){{
        //     health = 20000;
        //     armor = 12;
        //     hitSize = 48f;
        //     omniMovement = false;
        //     rotateSpeed = 1.7f;
        //     segments = 4;
        //     drawBody = false;
        //     hidden = true;
        //     crushDamage = 2f;
        //     aiController = HugAI::new;
        //     constructor = CrawlUnit::create;
        //     targetAir = false;

        //     segmentScl = 4f;
        //     segmentPhase = 5f;
        //     speed = 1f;

        //     abilities.add(new SpawnDeathAbility(UnitTypes.renale, 5, 11f));
        // }};
        myDoom = new UnitType("my-doom"){{ //MyDoom.exe Imput command > execute Doomsday.js
            hideDetails = false;
            flying = true;
            drawCell = false;
            isEnemy = killable = hittable = targetable = physics = bounded = false;
            logicControllable = false;
            hidden = true;
            speed = 10f;
            rotateSpeed = 20f;
            drag = 0.9f;
            accel = 0.9f;
            mineSpeed = Float.POSITIVE_INFINITY;
            mineTier = 1000;
            mineRange = buildRange = 100000;
            mineWalls = true;
            mineHardnessScaling = false;
            buildSpeed = Float.POSITIVE_INFINITY;
            hitSize = buildBeamOffset = 12f;
            lightRadius = 12f * 3;
            health = armor = Float.POSITIVE_INFINITY;
            targetFlags = new BlockFlag[]{BlockFlag.core, null};
            engineSize = 2f;
            engineOffset = 0f;
            trailLength = 5;
            engineLayer = Layer.bullet - 1f;
            itemCapacity = 2147483647;
            fogRadius = Float.POSITIVE_INFINITY;
            lowAltitude = false;
            researchCostMultiplier = 0f;
            healColor = engineColor = trailColor = lightColor = TerraPal.endFront;
            deathExplosionEffect = new WrapEffect(TerraFx.circleFade, engineColor);
            envDisabled = Env.none;
            envEnabled = Env.any;
            
            constructor = UnitEntity::create;
            outlines = false;
            //faceTarget = false;

            abilities.add(new AdaptedHealAbility(Float.POSITIVE_INFINITY, 30f, 30f * 8, healColor){{selfHealReloadTime = 0f;}});

            weapons.add(
            // new Weapon(){{
            //     top = false;
            //     reload = 1f;
            //     x = 0f;
            //     y = 0f;
            //     shootY = 0f;
            //     rotate = true;
            //     rotateSpeed = Float.POSITIVE_INFINITY;
            //     mirror = false;
            //     recoil = 1f;
            //     inaccuracy = 30f;
            //     shoot = new ShootPattern(){{
            //         shots = 3;
            //         shotDelay = 0.2f;
            //     }};
            //     shootCone = inaccuracy + 5f;
            //     shootSound = Sounds.shootAlpha;

            //     bullet = new BasicBulletType(15f, Float.POSITIVE_INFINITY){{
            //         sprite = "terra-star";
            //         keepVelocity = false;
            //         width = 16f;
            //         height = 16f;
            //         shrinkX = shrinkY = 0f;
            //         trailWidth = 1.2f;
            //         trailLength = 2;
            //         shootEffect = smokeEffect = Fx.none;
            //         hitEffect = despawnEffect = TerraFx.circleFadeSmall;
            //         backColor = trailColor = hitColor = Color.valueOf("f53036");
            //         frontColor = lightColor = Color.valueOf("ff786e");

            //         lifetime = 50f;
            //         armorMultiplier = 0f;
            //         pierce = true;
            //         pierceBuilding = true;
            //         homingPower = 0.014f;
            //         status = TerraStatusEffects.instantDeath;
            //         statusDuration = Float.POSITIVE_INFINITY;
            //     }};
            // }},
            // new Weapon(){{
            //     top = false;
            //     reload = 40f;
            //     x = 0f;
            //     y = 0f;
            //     shootY = 0f;
            //     rotate = true;
            //     rotateSpeed = Float.POSITIVE_INFINITY;
            //     mirror = false;
            //     recoil = 1f;
            //     inaccuracy = 15f;
            //     shootCone = inaccuracy + 5f;
            //     shootSound = Sounds.explosionCleroi;

            //     bullet = new BasicBulletType(8f, Float.POSITIVE_INFINITY){{
            //         sprite = "terra-star";
            //         keepVelocity = false;
            //         width = 32f;
            //         height = 32f;
            //         shrinkX = shrinkY = 0f;
            //         trailWidth = 1.6f;
            //         trailLength = 4;
            //         shootEffect = smokeEffect = Fx.none;
            //         hitEffect = despawnEffect = new Effect(80f, 100f, e -> {
            //             color(e.color, e.foutpow());
            //             Fill.circle(e.x, e.y, 15f + e.finpow() * 32f * 8f);
            //         }).layer(Layer.bullet + 2f);
            //         backColor = trailColor = hitColor = Color.valueOf("f53036");
            //         frontColor = lightColor = Color.valueOf("ff786e");

            //         splashDamage = damage;
            //         splashDamageRadius = 32f * 8f;
            //         lifetime = 100f;
            //         armorMultiplier = 0f;
            //         homingPower = 0.04f;
            //         status = TerraStatusEffects.instantDeath;
            //         statusDuration = Float.POSITIVE_INFINITY;
            //     }};
            // }},
            // new RepairBeamWeapon(){{
            //     mirror = false;
            //     shootY = x = y = 0f;
            //     beamWidth = 1f;
            //     repairSpeed = Float.POSITIVE_INFINITY;
            //     targetBuildings = true;
            //     shootCone = 360f;
            //     healColor = laserColor = Color.valueOf("f53036");
            //     bullet = new BulletType(){{
            //         maxRange = 30f * 8;
            //     }};
            // }});
                new Weapon("terra-my-doom-weapon"){{
                    top = false;
                    reload = 600f;
                    cooldownTime = reload * 0.6f;
                    x = y = 0f;
                    shootY = 0f;
                    rotate = false;
                    mirror = false;
                    recoil = 0f;
                    shoot.firstShotDelay = 3f * 60f;
                    shootCone = 20f;
                    initialShootSound = TerraSounds.ExoelectricDisintegrationRayFire;
                    chargeSound = TerraSounds.ExoelectricDisintegrationRayChargeUp;
                    soundPitchMin = 1f;
                    continuous = true;

                    parts.addAll(
                        new RegionPart("-blade"){{
                            mirror = true;
                            outline = false;
                            moveX = 5.5f;
                            x = 4f;
                            moveY = -2f;
                            moveRot = -135f;
                            xScl = yScl = 0f;
                            growX = growY = 1f;
                            progress = growProgress = PartProgress.charge.add(PartProgress.heat).delay(0.15f).curve(0f, 0.2f);
                        }},
                        new RegionPart("-blade-2"){{
                            mirror = true;
                            outline = false;
                            moveX = 6.5f;
                            x = 4f;
                            moveY = 2f;
                            moveRot = -105f;
                            xScl = yScl = 0f;
                            growX = growY = 1f;
                            progress = growProgress = PartProgress.charge.add(PartProgress.heat).delay(0.4f).curve(0f, 0.3f);
                        }},
                        new RegionPart("-half"){{
                            mirror = true;
                            outline = false;
                            moveX = -3f;
                            x = -4f;
                            moveRot = 15f;
                            progress = PartProgress.charge.add(PartProgress.heat);
                        }},
                        new RegionPart("-none") {{
                            mirror = under = drawRegion = false;
                            x = y = 0f;
                            children.addAll(
                                new FlarePart(){{
                                    progress = PartProgress.charge.add(PartProgress.heat).curve(Interp.fastSlow);
                                    color1 = TerraPal.endFront;
                                    color2 = TerraPal.endBack;
                                    radius = 0;
                                    radiusTo = 300;
                                    stroke = 5f;
                                }}
                            );
                        }}
                    );
                    bullet = new OppressionLaserBulletType(){{
                        damage = Float.POSITIVE_INFINITY;
                        status = TerraStatusEffects.instantDeath;
                        statusDuration = Float.POSITIVE_INFINITY;
                    }};
                }},
                new RepairBeamWeapon(){{
                    mirror = false;
                    shootY = x = y = 0f;
                    beamWidth = 1f;
                    repairSpeed = Float.POSITIVE_INFINITY;
                    targetBuildings = true;
                    shootCone = 360f;
                    healColor = laserColor = TerraPal.endFront;
                    bullet = new BulletType(){{
                        maxRange = 30f * 8;
                    }};
                }}
            );
        }                     
            @Override
            public void init() {
                super.init();
        
                immunities = new ObjectSet<>();
                for (StatusEffect effect : Vars.content.statusEffects()) {
                    if (effect == null) continue;
                    immunities.add(effect);
                }
            }
        };

        
        eclipseMissile = new MissileUnitType("eclipse-missile"){{
            speed = 3.44f;
            maxRange = 6f;
            lifetime = 78f;
            hitSize = 6f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = TerraStatusEffects.sunBurn.color;
            engineLayer = Layer.effect;
            engineSize = 1.5f;
            engineOffset = 10f;
            rotateSpeed = 2.3f;
            trailLength = 15;
            missileAccelTime = 0f;
            lowAltitude = false;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.5f;
            deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 9f;

            health = 500;
            armor = 7;
            hidden = false;

            abilities.add(new MoveEffectAbility(){{
                effect = Fx.missileTrailSmokeSmall;
                rotation = 180f;
                y = -9f;
                color = Color.grays(0.6f).lerp(trailColor, 0.4f).a(0.4f);
                interval = 5f;
            }});

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 3f;
                bullet = new ExplosionBulletType(246f, 9f * 8){{
                    hitColor = TerraStatusEffects.sunBurn.color;
                    shootEffect = new WrapEffect(Fx.titanExplosionSmall, hitColor);
                    smokeEffect = new WrapEffect(Fx.titanSmokeSmall, hitColor);
                    collidesAir = true;
                    status = StatusEffects.blasted;
                    statusDuration = 200f;
                    armorMultiplier = 0.5f;

                    incendAmount = 5;
                    incendChance = 1f;
                    incendSpread = 3f * 8f;
                    
                    fragBullets = 20;
                    fragLifeMin = 0.2f;
                    fragOffsetMax = 1.6f;
                    fragRandomSpread = 50f;
                    fragBullet = new BasicBulletType(6.3f, 0){{
                        lifetime = 19f;
                        width = height = 8;
                        shrinkX = shrinkY = 0.33f;
                        incendAmount = 2;
                        incendChance = 1f;
                        incendSpread = 2f * 8f;
                        trailChance = 1f;
                        trailParam = 4f;
                        trailEffect = Fx.ballfire;
                        sprite = "terra-plasma";
                        frontColor = Pal.lightFlame;
                        backColor = hitColor = trailColor = Pal.darkFlame;
                        hitEffect = despawnEffect = Fx.none;
                        collides = reflectable = hittable = false;
                        despawnHit = true;
                    }};
                }};
            }});
        }};
        
        mutilation = new UnitType("mutilation"){{
            hideDetails = false;
            hitSize = 32f;
            health = 100000f;
            armor = 62f;
            stepShake = 2.5f;
            rotateSpeed = 1.3f;
            drownTimeMultiplier = 2f;

            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1.4f;
            stepSoundPitch = 0.8f;

            legCount = 6;
            legSpeed = 0.18f;
            legLength = 21f;
            legBaseOffset = 10f;
            legMoveSpace = 1.1f;
            legForwardScl = 0.8f;
            legSplashDamage = 115;
            legSplashRange = 60;
            hovering = true;
            shadowElevation = 0.2f;
            groundLayer = Layer.legUnit;

            speed = 0.2f;

            // mineTier = 5;
            // mineSpeed = 3f;
            // mineWalls = true;

            buildSpeed = 5f;
            buildBeamOffset = 0f;

            immunities = ObjectSet.with(
                StatusEffects.sapped, StatusEffects.electrified, StatusEffects.shocked, TerraStatusEffects.energyOverload, TerraStatusEffects.zapped, 
                StatusEffects.unmoving, StatusEffects.burning, StatusEffects.melting, TerraStatusEffects.shieldDamage, TerraStatusEffects.sunBurn,
                StatusEffects.blasted, StatusEffects.wet, StatusEffects.sapped, TerraStatusEffects.radited
            );
            abilities.addAll(
                new RegenAbility(){{amount = 2f;}},
                new ForceFieldAbility(90f, 1.3f, 2000f, 60f * 4, 7, 45f),
                new SappingFieldAbility(TerraStatusEffects.sunBurn, 300f, 240f, 18f * 8f, TerraStatusEffects.sunBurn.color, new Effect(90, e -> {
                    color(e.color);
                    stroke(e.fout() * 3f);
                    Lines.circle(e.x, e.y, 18f * 8f);
                    alpha(0.3f * e.fout());
                    Fill.circle(e.x, e.y, 18f * 8f);
                    alpha(e.fout());
                    randLenVectors(e.id, 75, 16.5f * 8f, (x, y) -> {
                        Fill.square(e.x + x, e.y + y, (e.fout() + 0.5f) * 1.75f, 45f);
                    });
                })),
                new LiquidExplodeAbility(){{liquid = Liquids.slag;}},
                new EnergyFieldAbility(45f, 30f, 22f * 8f){{x = -21f / 4f; y = -37f / 4f; sectors = 4; maxTargets = 35; healPercent = 2f; effectRadius = 3f; status = TerraStatusEffects.zapped;}}
            );
            drawShields = false;
            constructor = LegsUnit::create;

            weapons.addAll(
                new Weapon("terra-mutilation-weapon"){{
                    shootSound = Sounds.shootCorvus;
                    chargeSound = Sounds.chargeCorvus;
                    soundPitchMin = 1f;
                    top = false;
                    mirror = false;
                    shake = 14f;
                    shootY = 4f;
                    x = y = 0;
                    reload = 300f;
                    recoil = 0f;
    
                    cooldownTime = 300f;
    
                    shootStatusDuration = 60f * 2f;
                    shootStatus = StatusEffects.slow;
                    shoot.firstShotDelay = Fx.greenLaserCharge.lifetime;
                    parentizeEffects = true;
    
                    bullet = new LaserBulletType(){{
                        length = 480f;
                        damage = 600f;
                        width = 75f;
    
                        lifetime = 65f;

                        status = StatusEffects.electrified;
                        statusDuration = 4f * 60f;
    
                        lightningSpacing = 25f;
                        lightningLength = 10;
                        lightningDelay = 1.1f;
                        lightningLengthRand = 10;
                        lightningDamage = 75;
                        lightningAngleRand = 40f;
                        largeHit = true;
                        lightColor = lightningColor = Pal.heal;
    
                        chargeEffect = Fx.greenLaserCharge;
    
                        healPercent = 33.3f;
                        collidesTeam = true;
    
                        sideAngle = 15f;
                        sideWidth = 0f;
                        sideLength = 0f;
                        colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
                    }};
                }},
                new Weapon("terra-heal-hidden-launcher"){{
                    reload = 150f + (6f * 7f);
                    shootY = 0f;
                    x = -37 / 4f;
                    y = -78f / 4;
                    rotate = false;
                    shootCone = 360f;
                    baseRotation = 180f + 45f;
                    mirror = false;
                    alternate = false;
                    layerOffset = -0.001f;
                    minWarmup = 0.96f;
                    inaccuracy = 5f;
                    recoil = 1f;
                    shootSound = TerraSounds.shootLaunch;
                    shootSoundVolume = 0.7f;
                    shoot = new ShootBarrel(){{
                        shots = 6;
                        shotDelay = 7f;
                        barrels = new float[]{
                            13.5f / 4f, 2f, 0f, 
                            0f, 2f, 0f, 
                            -13.5f / 4f, 2f, 0f
                        };
                    }};
                    bullet = new BasicBulletType(4f, 90){{
                        lifetime = 85f;
                        rangeOverride = 250f;
                        splashDamage = damage * 0.75f;
                        splashDamageRadius = 5f * 8f;
                        scaledSplashDamage = true;
                        status = StatusEffects.electrified;
                        statusDuration = 30f;
                        healPercent = 0.75f;
                        collidesTeam = true;
                        sprite = "terra-strike";
                        drag = -0.004f;
                        followAimSpeed = 5f;
                        width = 12f;
                        height = 16f;
                        shrinkY = 0.1f;
                        hitColor = lightColor = trailColor = backColor = Pal.heal;
                        frontColor = Color.white;
                        trailWidth = 1.7f;
                        trailLength = 8;
                        despawnHit = true;
                        despawnEffect = hitEffect = new MultiEffect(TerraFx.circleFadeBig, new WrapEffect(Fx.shootQuellPulse, hitColor));
                        despawnSound = Sounds.unitExplode1;
                    }};
                }},
                new PointDefenseWeapon("point-defense-mount"){{
                    x = 17f / 4f;
                    y = -29f / 4f;
                    reload = 3f;
                    targetInterval = 6f;
                    targetSwitchInterval = 6f;
                    mirror = false;

                    bullet = new BulletType(){{
                        shootEffect = Fx.sparkShoot;
                        hitEffect = Fx.pointHit;
                        maxRange = 230f;
                        damage = 40f;
                    }};
                }},
                new RepairBeamWeapon("repair-beam-weapon-center-large"){{
                    x = -64 / 4f;
                    y = -85f / 4f;
                    shootY = 6f;
                    beamWidth = 0.9f;
                    repairSpeed = 3f;
                    mirror = false;
    
                    bullet = new BulletType(){{
                        maxRange = 150f;
                    }};
                }},
                new Weapon("heal-weapon-mount"){{
                    shootSound = Sounds.shootLaser;
                    reload = 10f;
                    x = -29f / 4f;
                    y = -6f / 4f;
                    rotate = true;
                    mirror = false;
                    inaccuracy = 7f;
                    shoot = new ShootPattern() {{
                        shots = 5;
                        shotDelay = 0.2f;
                    }};
                    bullet = new LaserBoltBulletType(5.8f, 25){{
                        lifeScaleRandMin = 0.2f;
                        lifetime = 50f;
                        healPercent = 1f;
                        collidesTeam = true;
                        backColor = Pal.heal;
                        frontColor = Color.white;
                    }};
                }},
                new Weapon("terra-mutilation-large-mount"){{
                    x = -62f / 4f;
                    y = -22.5f / 4f;
                    shootY = 7f;
                    reload = 70;
                    shake = 4f;
                    rotateSpeed = 2f;
                    ejectEffect = Fx.casing1;
                    shootSound = Sounds.shootToxopidShotgun;
                    shootSoundVolume = 0.8f;
                    mirror = false;
                    rotate = true;
                    shadow = 12f;
                    recoil = 3f;
                    layerOffset = 0.002f;
    
                    shoot = new ShootSpread(3, 17f);
    
                    bullet = new ShrapnelBulletType(){{
                        length = 90f;
                        damage = 110f;
                        width = 25f;
                        serrationLenScl = 7f;
                        serrationSpaceOffset = 60f;
                        serrationFadeOffset = 0f;
                        serrations = 10;
                        serrationWidth = 6f;
                        fromColor = Pal.sapBullet;
                        toColor = Pal.sapBulletBack;
                        shootEffect = smokeEffect = Fx.sparkShoot;
                        status = StatusEffects.sapped;
                        statusDuration = 180f;
                        int count = 5;
                        for(int j = 0; j < count; j++){
                            float fin = 0.05f + (j + 1) / (float)count;
                            float spd = 10f;
                            float life = lifetime / Mathf.lerp(fin, 1f, 0.5f);
                            boolean show = j == 0;
                            spawnBullets.add(new BasicBulletType(spd * fin, 50){{
                                drag = 0.002f;
                                width = 9f;
                                height = 8f;
                                lifetime = life + 5f;
                                weaveRandom = false;
                                hitSize = 5f;
                                showStats = show;
                                hitColor = backColor = trailColor = Pal.heal;
                                frontColor = Color.white;
                                trailWidth = 2.5f;
                                trailLength = 5;

                                splashDamage = 75f;
                                splashDamageRadius = 30f;
                                healPercent = 0.5f;
                                collidesTeam = true;
                                despawnEffect = hitEffect = new ExplosionEffect(){{
                                    lifetime = 50f;
                                    waveStroke = 4f;
                                    waveColor = sparkColor = trailColor;
                                    waveRad = 30f;
                                    smokes = 0;
                                    sparks = 5;
                                    sparkRad = 30f;
                                    sparkLen = 3f;
                                    sparkStroke = 1.5f;
                                }};
                            }});
                        }
                    }};
                }},
                new Weapon("terra-mutilation-small-mount"){{
                    x = -76f / 4f;
                    y = 55f / 4f;
                    shootY = 4f;
                    reload = 130f;
                    mirror = false;
                    alternate = false;
                    shootSound = Sounds.shootAtrax;
                    rotate = true;
                    rotationLimit = 35f;
                    shootCone = 10f;
                    layerOffset = -0.001f;
                    inaccuracy = 5f;
    
                    shoot = new ShootPattern() {{
                        shots = 35;
                        shotDelay = 2;
                    }};
        
                    bullet = new LiquidBulletType(Liquids.slag){{
                        damage = 26;
                        speed = 2.4f;
                        knockback = 0.85f;
                        shootEffect = Fx.shootSmall;
                        lifetime = 72f;
                        collidesAir = false;
                        despawnHit = true;
                    }};
                }},
                new Weapon("terra-mutilation-mount"){{
                    shootSound = Sounds.shootSpectre;
                    ejectEffect = Fx.casing3;
                    y = 12.5f / 4f;
                    x = 98f / 4f;
                    shootY = 7;
                    recoil = 3f;
                    mirror = false;
                    reload = 40f;
                    baseRotation = -30f;
                    layerOffset = -0.001f;
                    inaccuracy = 11f;
                    shootCone = 360f;
    
                    bullet = new BasicBulletType(6f, 56){{
                        homingPower = 0.4f;
                        homingDelay = 4f;
                        homingRange = 120f;
                        width = 14f;
                        height = 18f;
                        lifetime = 60f;
                        lifesteal = 1.2f;
                        shootEffect = Fx.sparkShoot;
                        smokeEffect = Fx.shootBigSmoke;
                        hitColor = backColor = trailColor = Pal.sapBulletBack;
                        frontColor = Pal.sapBullet;
                        trailWidth = 1.5f;
                        trailLength = 5;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        status = StatusEffects.sapped;
                        statusDuration = 90f;
                        spawnBullets.add(new BasicBulletType(5f, 56){{
                            showStats = true;
                            homingPower = 0.4f;
                            homingDelay = 4f;
                            homingRange = 120f;
                            width = 14f;
                            height = 18f;
                            lifetime = 60f;
                            shootEffect = Fx.sparkShoot;
                            smokeEffect = Fx.shootBigSmoke;
                            hitColor = backColor = trailColor = Pal.bulletYellowBack;
                            frontColor = Pal.bulletYellow;
                            trailWidth = 1.5f;
                            trailLength = 5;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            status = StatusEffects.melting;
                            statusDuration = 90f;
                        }});
                    }};
                }},
                new Weapon("terra-mutilation-mount"){{
                    shootSound = Sounds.shootSpectre;
                    ejectEffect = Fx.casing3;
                    y = -30.5f / 4f;
                    x = 98f / 4f;
                    shootY = 7;
                    recoil = 3f;
                    mirror = false;
                    reload = 30f;
                    baseRotation = -45f;
                    layerOffset = -0.001f;
                    inaccuracy = 8f;
                    shootCone = 360f;
    
                    bullet = new BasicBulletType(5f, 56){{
                        homingPower = 0.4f;
                        homingDelay = 4f;
                        homingRange = 120f;
                        width = 14f;
                        height = 18f;
                        lifetime = 60f;
                        lifesteal = 1.2f;
                        shootEffect = Fx.sparkShoot;
                        smokeEffect = Fx.shootBigSmoke;
                        hitColor = backColor = trailColor = Pal.sapBulletBack;
                        frontColor = Pal.sapBullet;
                        trailWidth = 1.5f;
                        trailLength = 5;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        status = StatusEffects.sapped;
                        statusDuration = 90f;
                        spawnBullets.add(new BasicBulletType(6f, 56){{
                            showStats = true;
                            homingPower = 0.4f;
                            homingDelay = 4f;
                            homingRange = 120f;
                            width = 14f;
                            height = 18f;
                            lifetime = 60f;
                            shootEffect = Fx.sparkShoot;
                            smokeEffect = Fx.shootBigSmoke;
                            hitColor = backColor = trailColor = Pal.bulletYellowBack;
                            frontColor = Pal.bulletYellow;
                            trailWidth = 1.5f;
                            trailLength = 5;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            status = StatusEffects.melting;
                            statusDuration = 90f;
                        }});
                    }};
                }},
                new Weapon("artillery-mount"){{
                    y = 21f / 4f;
                    x = 40f / 4f;
                    reload = 40f;
                    recoil = 2f;
                    shake = 2f;
                    mirror = false;
                    rotate = true;
                    rotateSpeed = 5f;
                    ejectEffect = Fx.casing2;
                    shootSound = Sounds.shootArtillery;
                    bullet = new ArtilleryBulletType(2f, 50, "shell"){{
                        hitEffect = Fx.blastExplosion;
                        knockback = 2f;
                        lifetime = 120f - (35f - 8f) / 2f;
                        maxRange = 240f;
                        width = height = 14f;
                        collides = true;
                        collidesTiles = true;
                        splashDamageRadius = 35f;
                        splashDamage = 110f;
                        backColor = Pal.bulletYellowBack;
                        frontColor = Pal.bulletYellow;
                        fragBullets = 14;
                        fragBullet = new BasicBulletType(5, 33){{
                            lifetime = 17f;
                            collidesAir = false;
                            armorMultiplier = 0.2f;
                        }};
                    }};
                }},
                new Weapon("terra-mutilation-flamethrower"){{
                    x = 70f / 4f;
                    y = -4.5f / 4f;
                    shootY = 8.5f;
                    recoil = 1f;
                    recoilTime = 30f;
                    reload = 3f;
                    mirror = false;
                    shootSound = Sounds.shootFlame;
                    rotate = true;
                    rotateSpeed = 2.4f;
                    rotationLimit = 30f;
                    parentizeEffects = true;
                    shake = 0.4f;
                    ejectEffect = Fx.none;
                    bullet = new BulletType(4.2f, 23f){{
                        ammoMultiplier = 3f;
                        hitSize = 7.3f;
                        lifetime = 18f;
                        pierce = true;
                        pierceBuilding = pierceArmor = true;
                        pierceCap = 4;
                        statusDuration = 60f * 7;
                        shootEffect = new Effect(33f, 100f, e -> {
                            color(Pal.lightFlame, Pal.darkFlame, Color.gray, e.fin());
                    
                            randLenVectors(e.id, 14, e.finpow() * 90f, e.rotation, 11f, (x, y) -> {
                                Fill.circle(e.x + x, e.y + y, 0.65f + e.fout() * 1.5f);
                            });
                        }).followParent(false);
                        hitEffect = Fx.hitFlameSmall;
                        despawnEffect = Fx.none;
                        status = StatusEffects.burning;
                        keepVelocity = false;
                        hittable = false;
                        buildingDamageMultiplier = 1.3f;
                        spawnBullets.add(new BasicBulletType(4.3f, 0){{
                            lifetime = 19f;
                            inaccuracy = 30f;
                            lifeScaleRandMin = 0.2f;
                            velocityScaleRandMin = 0.33f;
                            createChance = 0.1f;
                            width = height = 8;
                            shrinkX = shrinkY = 0.33f;
                            incendAmount = 2;
                            incendChance = 1f;
                            incendSpread = 2f * 8f;
                            trailChance = 1f;
                            trailParam = 4f;
                            trailEffect = Fx.ballfire;
                            sprite = "terra-plasma";
                            frontColor = Pal.lightFlame;
                            backColor = hitColor = trailColor = Pal.darkFlame;
                            hitEffect = despawnEffect = Fx.none;
                            collides = reflectable = hittable = false;
                            despawnHit = true;
                        }});
                    }};
                }},
                new ConstructWeapon("terra-eclipse-missile"){{
                    x = 64f / 4f;
                    y = 31f / 4f;
                    shootY = 0f;
                    shootSound = Sounds.shootMissileLarge;
                    shootCone = 360f;
                    reload = 240f;
                    rotate = true;
                    rotateSpeed = 0.4f;
                    rotationLimit = 25f;
                    shootCone = 15f;
                    mirror = false;
                    predictTarget = false;
                    layerOffset = -0.002f;
                    bullet = new BulletType(){{
                        shootEffect = smokeEffect = Fx.none;
                        //shake = 1f;
                        speed = 0.001f;
                        keepVelocity = false;
                        targetMissiles = false;
                        spawnUnit = eclipseMissile;
                    }};
                }},
                new Weapon("terra-mutilation-gun"){{
                    top = false;
                    mirror = false;
                    y = -0.25f;
                    x = -118f / 4f;
                    shootY = 12.5f;
                    reload = 45f;
                    shootCone = 18f;
                    recoil = 5f;
                    shake = 2f;
                    ejectEffect = Fx.casing4;
                    shootSound = Sounds.shootArtillerySapBig;
    
                    bullet = new ArtilleryBulletType(3f, 70){{
                        despawnSound = Sounds.explosionArtilleryShockBig;
                        hitEffect = Fx.sapExplosion;
                        knockback = 0.8f;
                        lifetime = 90f;
                        lifeScaleRandMin = 0.8f;
                        width = height = 25f;
                        collidesTiles = collides = collidesAir = true;
                        ammoMultiplier = 4f;
                        splashDamageRadius = 80f;
                        splashDamage = 95f;
                        backColor = Pal.sapBulletBack;
                        frontColor = lightningColor = Pal.sapBullet;
                        lightning = 5;
                        lightningLength = 20;
                        smokeEffect = Fx.shootBigSmoke2;
                        hitShake = 10f;
                        lightRadius = 40f;
                        lightColor = Pal.sap;
                        lightOpacity = 0.6f;
    
                        status = StatusEffects.sapped;
                        statusDuration = 60f * 10;
    
                        fragLifeMin = 0.3f;
                        fragBullets = 7;
    
                        fragBullet = new ArtilleryBulletType(2.3f, 40){{
                            despawnSound = Sounds.explosionArtilleryShock;
                            hitEffect = Fx.sapExplosion;
                            knockback = 0.8f;
                            lifetime = 90f;
                            width = height = 20f;
                            collidesTiles = false;
                            splashDamageRadius = 70f;
                            splashDamage = 50f;
                            backColor = Color.valueOf("cf6a53");
                            frontColor = lightningColor = Color.valueOf("ffa566");
                            lightning = 2;
                            lightningLength = 5;
                            smokeEffect = Fx.shootBigSmoke2;
                            hitShake = 5f;
                            lightRadius = 30f;
                            lightColor = Pal.sap;
                            lightOpacity = 0.5f;
    
                            status = StatusEffects.melting;
                            statusDuration = 60f * 5;

                            fragBullets = 2;
                            fragBullet = new FancyLaserBulletType() {{
                                damage = 65f;
                                healPercent = 2f;
                                collidesTeam = true;
                                width = 24f;
                                length = 125f;
                                hitColor = lightningColor = Pal.heal;
                                shootEffect = Fx.colorSpark;
                                status = StatusEffects.electrified;
                                statusDuration = 150f;
                                colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
                            }};
                        }};
                    }};
                }}
            );
        }};

        //Color greenLight = Color.valueOf("92dd7e");

        flow = new ErekirUnitType("flow"){{
            speed = 1.3f;
            drag = 0.13f;
            hitSize = 8f;
            health = 800;
            armor = 5f;
            accel = 0.4f;
            rotateSpeed = 3.5f;
            faceTarget = false;

            trailLength = 16;
            waveTrailX = 2.25f;
            trailScl = 1.1f;

            moveSoundVolume = 0.3f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities = ObjectSet.with(
                StatusEffects.burning, StatusEffects.melting, StatusEffects.wet
            );

            weapons.add(new Weapon("terra-green-micro-mount"){{
                reload = 18f;
                x = 0f;
                shootY = 3f;
                y = -9f / 4;
                rotate = true;
                mirror = false;
                inaccuracy = 8f;
                bullet = new BasicBulletType(2.7f, 6){{
                    sprite = "terra-plasma";
                    velocityScaleRandMin = 0.7f;
                    width = height = 5f;
                    shrinkX = shrinkY = -0.3f;
                    despawnHit = true;
                    reflectable = false;
                    drag = 0.01f;
                    splashDamageRadius = 17f;
                    splashDamage = 30f;
                    lifetime = 48f;
                    lightOpacity = 0.5f;
                    trailWidth = 1.1f;
                    trailLength = 7;
                    trailColor = backColor = hitColor = lightColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    hitEffect = despawnEffect = TerraFx.circleFadeSmall;
                }};
            }});
        }};
        greenMissile = new MissileUnitType("green-micro-missile"){{
            speed = 2.4f;
            maxRange = 4f;
            lifetime = 90f;
            hitSize = 3f;
            outlineColor = Pal.darkOutline;
            engineColor = trailColor = lightColor = TerraPal.greenLight;
            engineLayer = Layer.effect;
            engineSize = 1.5f;
            engineOffset = 3f;
            rotateSpeed = 5f;
            trailLength = 6;
            missileAccelTime = 20f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.1f;
            //deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 3f;

            health = 30;
            armor = 1;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                shootOnDeath = true;
                shake = 0.4f;
                bullet = new ExplosionBulletType(76f, 22f){{ //damage, radius!
                    hitColor = TerraPal.greenLight;
                    collidesAir = true;
                }};
            }});
        }};
        threshold = new ErekirUnitType("threshold"){{
            speed = 1.1f;
            drag = 0.15f;
            hitSize = 13f;
            health = 1500;
            armor = 8f;
            accel = 0.3f;
            rotateSpeed = 3f;
            faceTarget = false;

            trailLength = 20;
            waveTrailX = 11f / 4;
            trailScl = 1.5f;

            moveSoundVolume = 0.55f;
            moveSoundPitchMin = moveSoundPitchMax = 0.9f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities = ObjectSet.with(
                StatusEffects.burning, StatusEffects.melting, StatusEffects.wet
            );

            weapons.add(new ConstructWeapon("terra-green-micro-missile"){{
                reload = 45f;
                x = 17f / 4;
                shootY = 0f;
                y = -1f;
                rotate = true;
                rotateSpeed = 5f;
                shootSound = Sounds.shootMissileLarge;
                shootSoundVolume = 0.5f;
                predictTarget = false;
                bullet = new BulletType(){{
                    speed = 0f;
                    keepVelocity = false;
                    smokeEffect = shootEffect = Fx.none;
                    spawnUnit = greenMissile;
                }};
            }});
        }};
        turn = new ErekirUnitType("turn"){{
            speed = 0.75f;
            drag = 0.17f;
            hitSize = 25f;
            health = 4300;
            armor = 14f;
            accel = 0.2f;
            rotateSpeed = 2f;
            faceTarget = false;

            trailLength = 45;
            waveTrailX = 44f / 4;
            waveTrailY = -8f;
            trailScl = 2.2f;

            moveSoundVolume = 0.7f;
            moveSoundPitchMin = moveSoundPitchMax = 0.75f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities = ObjectSet.with(
                StatusEffects.burning, StatusEffects.melting, StatusEffects.wet, StatusEffects.slow
            );

            weapons.add(new Weapon("terra-green-launcher"){{
                reload = 22f;
                shootY = 3f;
                x = 43f / 4;
                y = -16f / 4;
                rotate = true;
                rotateSpeed = 9f;
                mirror = true;
                cooldownTime = 40f;
                shootSound = Sounds.shootArc;
                bullet = new ChainLightningBulletType() {{
                    lightningColor = hitColor = TerraPal.greenLight;
                    range = 120;
                    width = 7;
                    shootEffect = new MultiEffect(Fx.colorSparkBig, Fx.shootBigColor);
                    hitEffect = Fx.hitBulletColor;
                    arc = 0.15f;
                    targetRange = 20;
                    damage = 63;
                    jumpDamageFactor = 0.9f;
                    chainLightning = 3; //It can hit itself, but only for 1 damage... weird.
                    segmentLength = 4;
                }};
            }},
            new Weapon("terra-small-green-launcher"){{
                reload = 125f;
                shootY = 3f;
                x = 0;
                y = -42f / 4;
                rotate = true;
                rotateSpeed = 3f;
                mirror = false;
                inaccuracy = 25f;
                shootSound = TerraSounds.shootLaunch;
                shootSoundVolume = 0.7f;
                shoot = new ShootAlternate() {{
                    shots = 3;
                    shotDelay = 4f;
                    barrels = 2;
                    spread = 3.5f;
                }};
                predictTarget = false;
                bullet = new BasicBulletType(2.2f, 98){{
                    lifetime = 55f;
                    splashDamage = damage * 0.3f;
                    splashDamageRadius = 35f;
                    scaledSplashDamage = true;
                    sprite = "terra-strike";
                    drag = -0.015f;
                    followAimSpeed = 3f;
                    width = 12f;
                    height = 16f;
                    shrinkY = 0.1f;
                    hitColor = lightColor = trailColor = backColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    trailWidth = 1.7f;
                    trailLength = 8;
                    despawnHit = true;
                    despawnEffect = hitEffect = new MultiEffect(TerraFx.circleFade, new WrapEffect(Fx.shootQuellPulse, hitColor));
                    despawnSound = Sounds.unitExplode1;
                }};
            }});
        }};
        movement = new ErekirUnitType("movement"){{
            speed = 0.6f;
            drag = 0.17f;
            hitSize = 40f;
            health = 9800;
            armor = 12f;
            accel = 0.2f;
            rotateSpeed = 1.4f;
            faceTarget = false;

            trailLength = 50;
            waveTrailX = 66f / 4;
            waveTrailY = -12f;
            trailScl = 3.3f;

            moveSoundVolume = 1f;
            moveSoundPitchMin = moveSoundPitchMax = 0.95f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities = ObjectSet.with(
                StatusEffects.burning, StatusEffects.melting, StatusEffects.wet, StatusEffects.slow
            );

            weapons.add(new Weapon("terra-green-mount"){{
                reload = 12f;
                shootY = 5f;
                x = 64f / 4;
                y = 36f / 4;
                rotate = true;
                rotateSpeed = 5.6f;
                mirror = true;
                shootSound = Sounds.shootLancer;
                shootSoundVolume = 0.4f;
                inaccuracy = 12f;
                bullet = new FancyLaserBulletType(){{
                    damage = 68f;
                    recoil = 0f;
                    sideAngle = 15f;
                    sideWidth = 1f;
                    sideLength = 70f;
                    length = 130f;
                    colors = new Color[]{TerraPal.greenLight.cpy().a(0.4f), TerraPal.greenLight, Color.white};
                }};
            }},
            new Weapon("terra-green-flak-weapon"){{
                reload = 38f / 2;
                x = 63f / 4;
                y = -34.5f / 4;
                rotate = true;
                rotateSpeed = 2f;
                shootSound = Sounds.shootSpectre;
                shootSoundVolume = 1.1f;
                mirror = true;
                alternate = false;
                recoils = 2;
                recoil = 0.2f;
                layerOffset = 0.001f;
                cooldownTime = 60f;
                shootY = 55f / 4;
                shoot = new ShootAlternate() {{
                    spread = 8f;
                }};
                parts.add(
                    new RegionPart("-barrel-l") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 0;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -2f;
                    }},
                    new RegionPart("-barrel-r") {{
                        mirror = false;
                        under = true;
                        recoilIndex = 1;
                        progress = heatProgress = PartProgress.recoil;
                        moveY = -2f;
                    }}
                );
                bullet = new EmpBulletType() {{
                    width = 13f;
                    height = 21f;
                    speed = 7;
                    damage = 60;
                    splashDamage = damage / 2f;
                    splashDamageRadius = radius = 40;
                    unitDamageScl = 0.8f;
                    powerDamageScl = 1.3f;
                    powerSclDecrease = 0.75f;
                    timeIncrease = 1.25f;
                    timeDuration = 60f * 6f;
                    lifetime = 32f;
                    shootEffect = Fx.shootBig;
                    shrinkY = shrinkX = 0;
                    trailEffect = new Effect(10f, e -> {
                        color(TerraPal.greenLight);
                        for (int s : Mathf.signs) {
                            Drawf.tri(e.x, e.y, 2.5f, 14f * e.fslope(), e.rotation + 90f * s);
                        }
                    });
                    hitEffect = new Effect(20f, 100f, e -> {
                        e.scaled(7f, b -> {
                            color(TerraPal.greenLight, b.fout());
                            Fill.circle(e.x, e.y, radius);
                        });

                        color(TerraPal.greenLight);
                        stroke(e.fout() * 3f);
                        Lines.circle(e.x, e.y, radius);

                        int points = 6;
                        float offset = Mathf.randomSeed(e.id, 360f);
                        for(int i = 0; i < points; i++){
                            float angle = i* 360f / points + offset;
                            //for(int s : Mathf.zeroOne){
                                Drawf.tri(e.x + Angles.trnsx(angle, radius), e.y + Angles.trnsy(angle, radius), 6f, 50f * e.fout(), angle/* + s*180f*/);
                            //}
                        }

                        Fill.circle(e.x, e.y, 12f * e.fout());
                        color();
                        Fill.circle(e.x, e.y, 6f * e.fout());
                        Drawf.light(e.x, e.y, radius * 1.6f, TerraPal.greenLight, e.fout());
                    });
                    healAmount = 0;
                    trailRotation = true;
                    trailInterval = 3f;
                    trailLength = 6;
                    trailWidth = 2.3f;
                    lightningColor = backColor = trailColor = hitColor = TerraPal.greenLight;
                }};
            }});
        }};
        consequence = new ErekirUnitType("consequence"){{
            speed = 0.42f;
            drag = 0.18f;
            hitSize = 65f;
            health = 20000;
            armor = 19f;
            accel = 0.18f;
            rotateSpeed = 0.9f;
            faceTarget = false;

            trailLength = 70;
            waveTrailX = 122f / 4;
            waveTrailY = -110f / 4;
            trailScl = 3.6f;

            moveSoundVolume = 1.2f;
            moveSoundPitchMin = moveSoundPitchMax = 0.9f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities = ObjectSet.with(
                StatusEffects.burning, StatusEffects.melting, StatusEffects.wet, StatusEffects.slow, StatusEffects.corroded
            );
            abilities.add(new SappingFieldAbility(StatusEffects.corroded, 3 * 60f, 5 * 60f, hitSize * 2, TerraPal.greenLight, new MultiEffect(Fx.overdriveWave, new ParticleEffect(){{
                particles = 28; 
                cone = 360f; 
                interp = Interp.circleOut; 
                lifetime = Fx.overdriveWave.lifetime;
                sizeFrom = 7f;
                sizeTo = 0f;
                colorFrom = colorTo = TerraPal.greenLight;
                length = hitSize * 2;
            }})));
            parts.add(new HoverPart(){{
                x = 0f;
                y = 0f;
                mirror = false;
                radius = 15f;
                phase = 70f;
                stroke = 2f;
                circles = 3;
                sides = 360;
                layerOffset = -0.001f;
                color = TerraPal.greenLight;
            }},
            new HoverPart(){{
                x = 0f;
                y = 0f;
                mirror = false;
                radius = 25f;
                phase = 150f;
                stroke = 2f;
                circles = 2;
                sides = 360;
                layerOffset = -0.001f;
                color = TerraPal.greenLight;
            }});
            weapons.add(new Weapon("terra-center"){{
                reload = 262f;
                cooldownTime = 240f;
                minWarmup = 0.99f;
                shootY = 0f;
                x = 0;
                y = 0;
                recoil = 0f;
                rotate = true;
                rotateSpeed = 20f;
                mirror = false;
                shootSound = TerraSounds.shootBlackhole;
                shootSoundVolume = 0.4f;
                parts.add(
                    new RegionPart("-ball") {{
                        mirror = false;
                        layerOffset = 50f;
                        progress = growProgress = PartProgress.recoil;
                        color = TerraPal.greenLight;
                        xScl = yScl = 0.4f;
                        growX = growY = -xScl;
                    }}
                );
                bullet = new ArtilleryBulletType(4.2f, 200){{
                    lifetime = 90f;
                    sprite = "terra-plasma";
                    width = height = 18f;
                    shrinkY = 0f;
                    backColor = trailColor = hitColor = lightColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    lightOpacity = 0.8f;
                    shootEffect = smokeEffect = hitEffect = despawnEffect = Fx.none;
                    buildingDamageMultiplier = 0.75f;
                    targetMissiles = false;
                    reflectable = false;
                    absorbable = false;
                    armorMultiplier = blockArmorMultiplier = 0.5f;
                    parts.add(new HoverPart(){{
                        x = 0f;
                        y = 0f;
                        mirror = false;
                        radius = width * 1.25f;
                        phase = 40f;
                        stroke = 2f;
                        circles = 3;
                        sides = 360;
                        layerOffset = -0.001f;
                        color = TerraPal.greenLight;
                    }});
                    trailInterval = 4f;
                    trailLength = 22;
                    trailWidth = 4f;
                    trailEffect = new Effect(trailLength, e -> {
                        color(trailColor);
                        Fill.circle(e.x, e.y, e.fout() * (trailWidth * 2));
                    });
                    hitEffect = despawnEffect = TerraFx.circleFadeSmall;
                    fragBullets = 1;
                    fragVelocityMin = 1f;
                    fragOffsetMax = 1f;
                    fragBullet = new BasicBulletType(0f, 100){{
                        lifetime = 120f;
                        sprite = "terra-plasma";
                        width = height = 18f;
                        shrinkY = 0f;
                        backColor = trailColor = hitColor = lightColor = TerraPal.greenLight;
                        frontColor = Color.white;
                        lightOpacity = 0.8f;
                        splashDamage = 60f;
                        splashDamageRadius = 80f;
                        shootEffect = smokeEffect = Fx.none;
                        reflectable = false;
                        absorbable = false;
                        pierce = true;
                        pierceCap = 5;
                        armorMultiplier = blockArmorMultiplier = 0.5f;
                        buildingDamageMultiplier = 0.75f;
                        parts.add(new HoverPart(){{
                            x = 0f;
                            y = 0f;
                            mirror = false;
                            radius = width * 1.25f;
                            phase = 40f;
                            stroke = 2f;
                            circles = 3;
                            sides = 360;
                            layerOffset = -0.001f;
                            color = TerraPal.greenLight;
                        }});
                        intervalBullets = fragBullets = 5;
                        intervalDelay = 3f;
                        intervalBullet = fragBullet = new BasicBulletType(5f, 38){{
                            lifetime = 30f;
                            lifeScaleRandMax = 1.4f;
                            armorMultiplier = 0.8f;
                            sprite = "terra-plasma";
                            width = height = 5f;
                            shrinkY = shrinkX = 0.3f;
                            backColor = trailColor = hitColor = lightColor = TerraPal.greenLight;
                            frontColor = Color.white;
                            lightOpacity = 0.3f;
                            reflectable = false;
                            rotateSpeed = 6f;
                            trailLength = 7;
                            trailWidth = 1f;
                            smokeEffect = trailEffect = new Effect(11, e -> {
                                color(Color.white, hitColor, e.fin());
                                stroke(0.5f + e.fout());
                                Lines.circle(e.x, e.y, e.fin() * 6f);
                        
                                Drawf.light(e.x, e.y, 23f, hitColor, e.fout() * 0.7f);
                            });
                            hitEffect = despawnEffect = new MultiEffect(trailEffect, new Effect(25f, 100f, e -> {
                                float circleRad = 5f + e.finpow() * 5f;
                                color(e.color, e.foutpow());
                                Fill.circle(e.x, e.y, circleRad);
                            }));
                            trailInterval = lifetime / 2 + 0.01f;
                            createChance = 0.8f;
                        }};
                        hitEffect = despawnEffect = new MultiEffect(TerraFx.circleFadeBig, new WrapEffect(Fx.shootQuellPulse, TerraPal.greenLight), new Effect(60f, 100f, e -> {
                            float circleRad = 5f + e.finpow() * 40f;
                            color(e.color, e.foutpow());
                            Fill.circle(e.x, e.y, circleRad);
                        }));
                        despawnHit = true;
                        despawnSound = Sounds.explosionTitan;
                    }};
                }};
            }},
            new Weapon("terra-small-green-launcher"){{
                reload = 36f;
                shootY = 3f;
                x = 71f / 4;
                y = 54f / 4;
                rotate = true;
                rotateSpeed = 5f;
                shootSound = Sounds.shootMissile;
                shoot = new ShootAlternate(){{
                    shots = 3;
                    shotDelay = 8f;
                    spread = 3f;
                    barrels = 2;
                }};
                bullet = new BasicBulletType(3.7f, 42){{
                    sprite = "missile-large";
                    width = 5f;
                    height = 7f;
                    shrinkX = shrinkY = 0f;
                    splashDamageRadius = 57f;
                    splashDamage = 30f;
                    lifetime = 68f;
                    lightOpacity = 0.5f;
                    trailWidth = 1.3f;
                    trailLength = 9;
                    weaveMag = 1.5f;
                    weaveScale = 6f;
                    homingPower = 0.14f;
                    trailColor = backColor = hitColor = lightColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    hitEffect = despawnEffect = TerraFx.circleFade;
                }};
            }},
            new Weapon("terra-normal-green-launcher"){{
                reload = 78f;
                shootY = 4f;
                x = 108f / 4;
                y = -6f / 4;
                rotate = true;
                rotateSpeed = 2.6f;
                shake = 2f;
                shootSound = Sounds.shootSalvo;
                
                shoot = new ShootAlternate(){{
                    shots = 9;
                    shotDelay = 2f;
                    spread = 4f;
                    barrels = 3;
                }};

                bullet = new MissileBulletType(){{
                    homingPower = 0.2f;
                    speed = 8.2f;
                    damage = 26;
                    width = 7f;
                    height = 15f;
                    shrinkX = shrinkY = 0f;
                    drag = -0.003f;
                    keepVelocity = false;
                    splashDamageRadius = 35f;
                    splashDamage = 38f;
                    blockArmorMultiplier = 0.7f;
                    lifetime = 37f;
                    trailColor = backColor = hitColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    hitEffect = despawnEffect = Fx.blastExplosion;
                }};
            }},
            new Weapon("terra-big-green-launcher"){{
                reload = 138f;
                shootY = 4.5f;
                x = 107f / 4;
                y = -84f / 4;
                rotate = true;
                rotateSpeed = 1f;
                inaccuracy = 25f;
                shootSound = TerraSounds.shootLaunch;
                shootSoundVolume = 0.85f;
                shoot = new ShootAlternate() {{
                    shots = 6;
                    shotDelay = 8f;
                    barrels = 4;
                    spread = 42f / 8;
                }};
                predictTarget = false;
                bullet = new BasicBulletType(5.8f, 138){{
                    lifetime = 75f;
                    splashDamage = damage * 0.6f;
                    splashDamageRadius = 45f;
                    scaledSplashDamage = true;
                    sprite = "terra-strike";
                    reflectable = false;
                    followAimSpeed = 4.8f;
                    width = 16f;
                    height = 21f;
                    shrinkY = 0f;
                    hitColor = lightColor = lightningColor = trailColor = backColor = TerraPal.greenLight;
                    frontColor = Color.white;
                    trailWidth = 2f;
                    trailLength = 13;
                    pierce = true;
                    pierceCap = 3;
                    armorMultiplier = 0.3f;
                    blockArmorMultiplier = 1.5f;
                    lightning = 3;
                    lightningLength = 13;
                    lightningLengthRand = 3;
                    lightningDamage = 22f;
                    despawnHit = true;
                    despawnEffect = hitEffect = new MultiEffect(TerraFx.circleFadeBig, new WrapEffect(Fx.shootQuellPulse, hitColor));
                    smokeEffect = Fx.shootSmokeSquareBig;
                    despawnSound = Sounds.unitExplode1;
                }};
            }});
        }};

        invader = new CopisUnitType("invader"){{
            speed = 1.0f;
            drag = 0.1f;
            hitSize = 12f;
            rotateSpeed = 4f;
            health = 1000;
            armor = 6f;
            stepShake = 0.05f;

            stepSound = Sounds.walkerStepSmall;

            legCount = 4;
            legGroupSize = 1;
            legLength = 14f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -3f;
            legBaseOffset = 5f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legLengthScl = 0.95f;
            legForwardScl = 0.7f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.2f;
            groundLayer = Layer.legUnit - 1f;
            constructor = LegsUnit::create;

            abilities.add(new DirectionBarrierAbility(2, 0.07f, 13f, 150f, 2f, 15f / 60f, 10f / 60f, 16f, TerraPal.violetFront));

            weapons.add(new Weapon("terra-violet-mount"){{
                shootSound = TerraSounds.shootFastLaser;
                shootSoundVolume = 0.4f;
                x = -19f / 4f;
                y = 11f / 4f;
                shootY = 5f;
                reload = 45f;
                layerOffset = -0.002f;
                smoothReloadSpeed = 0.15f;
                recoil = 2f;
                inaccuracy = 1f;
                shoot = new ShootPattern(){{
                    shots = 4;
                    shotDelay = 5f;
                    firstShotDelay = 20f;
                }};
                parts.addAll(
                    new RegionPart("-none") {{
                        mirror = under = drawRegion = false;
                        x = 0f;
                        y = 3.5f;
                        children.addAll(
                            new FlarePart(){{
                                progress = PartProgress.charge.curve(Interp.fastSlow);
                                color1 = TerraPal.violetFront;
                                radius = 0;
                                radiusTo = 9;
                                stroke = 2.5f;
                                sides = 2;
                                moveY = 1.5f;
                            }}
                        );
                    }}
                );
                bullet = new BasicBulletType(5.2f, 34f){{
                    lifetime = 30f;
                    sprite = "circle-bullet";
                    reflectable = false;
                    width = 3.5f;
                    height = 3.5f;
                    shrinkY = 0f;
                    hitColor = lightColor = trailColor = backColor = TerraPal.violetFront;
                    frontColor = Color.white;
                    trailWidth = 1.1f;
                    trailLength = 4;
                    armorMultiplier = 0.75f;
                    parts.add(new FlarePart(){{
                        color1 = TerraPal.violetFront;
                        radius = radiusTo = 9;
                        stroke = 2.5f;
                        sides = 2;
                    }});
                    shootEffect = Fx.none;
                    smokeEffect = Fx.shootSmokeSquare;
                    despawnEffect = hitEffect = new Effect(15, e -> {
                        Draw.z(Layer.effect);
                        color(Color.white, TerraPal.violetFront, e.fin());
                        stroke(0.5f + e.fout());
                        randLenVectors(e.id, 5, e.fin() * 15f, (x, y) -> {
                            float ang = Mathf.angle(x, y);
                            lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                        });
                        Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());

                        stroke(1f);
                        float rad = Mathf.lerp(9f, 0f, e.fin());
                        Draw.color(TerraPal.violetFront);
                        for(int j = 0; j < 2; j++){
                            Drawf.tri(e.x, e.y, 2.5f, rad, j * 180f);
                        }
                        Draw.color(Color.white);
                        for(int j = 0; j < 2; j++){
                            Drawf.tri(e.x, e.y, 2.5f * 0.5f, rad * 0.5f, j * 180f);
                        }
                    });
                }};
            }});
        }};
        raider = new CopisUnitType("raider"){{
            speed = 0.87f;
            drag = 0.1f;
            hitSize = 15f;
            rotateSpeed = 3.5f;
            health = 3500;
            armor = 13f;
            stepShake = 0.1f;

            stepSound = Sounds.walkerStepSmall;
            stepSoundPitch = 0.85f;

            legCount = 4;
            legGroupSize = 1;
            legLength = 23f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -3f;
            legBaseOffset = 4f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legLengthScl = 0.95f;
            legForwardScl = 0.8f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.25f;
            groundLayer = Layer.legUnit - 1f;
            constructor = LegsUnit::create;

            immunities.addAll(StatusEffects.shocked);
            abilities.add(new DirectionBarrierAbility(3, 0.05f, 18f, 400f, 6f, 40f / 60f, 30f / 60f, 23f, TerraPal.violetFront));

            weapons.add(
                new Weapon("terra-violet-laser-weapon"){{
                    shootSound = Sounds.beamPlasmaSmall;
                    shootSoundVolume = 0.5f;
                    initialShootSound = Sounds.shootBeamPlasmaSmall;
                    x = -29f / 4f;
                    y = 11f / 4f;
                    shootY = 5f;
                    reload = 90f;
                    cooldownTime = (reload * 2f) * 0.9f;
                    layerOffset = -0.002f;
                    smoothReloadSpeed = 0.15f;
                    recoil = 2.5f;
                    continuous = true;
                    rotate = true;
                    rotateSpeed = 2f;
                    rotationLimit = 40f;
                    alternate = false;
                    
                    parts.addAll(
                        new RegionPart("-none") {{
                            mirror = under = drawRegion = false;
                            x = 0f;
                            y = 1f;
                            children.addAll(
                                new FlarePart(){{
                                    progress = PartProgress.reload.curve(0.7f, 0.3f).curve(Interp.fastSlow);
                                    color1 = TerraPal.violetFront;
                                    radius = 0;
                                    radiusTo = 10;
                                    stroke = 3f;
                                    rotation = 45f;
                                }}
                            );
                        }}
                    );
                    bullet = new ContinuousLaserBulletType(){{
                        damage = 32f;
                        length = 95f;
                        width = 3.75f;
                        lightColor = lightningColor = TerraPal.violetFront;
                        hitEffect = new Effect(12, e -> {
                            color(TerraPal.violetFront);
                            stroke(e.fout() * 2f);
                    
                            randLenVectors(e.id, 6, e.finpow() * 18f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                            });
                        });
                        drawSize = 300f;
                        lifetime = 50f;
                        shake = 1f;
                        incendAmount = 0;
                        smokeEffect = shootEffect = Fx.none;
    
                        colors = new Color[]{TerraPal.violetBack.cpy().a(.2f), TerraPal.violetFront.cpy().a(.5f), TerraPal.violetFront, Color.white};
                        intervalBullets = 1;
                        bulletInterval = 4f;
                        intervalRandomSpread = 0f;
                        intervalBullet = new BulletType(){{
                            speed = damage = 0f;
                            keepVelocity = false;
                            instantDisappear = true;
                            hitEffect = despawnEffect = shootEffect = smokeEffect = Fx.none;
                            createChance = 0.8f;
                            lightningColor = TerraPal.violetFront;
                            lightningCone = 35f;
                            lightningDamage = 40f;
                            lightning = 1;
                            lightningLength = 9;
                            lightningLengthRand = 3;
                        }};
                    }};
                }},
                new Weapon("terra-small-tesla-mount"){{
                    shootSound = TerraSounds.shootFastLaser;
                    shootSoundVolume = 0.75f;
                    x = 0f;
                    y = -3f / 4f;
                    shootY = 2f;
                    reload = 75f;
                    recoil = 1f;
                    rotate = true;
                    rotateSpeed = 6f;
                    mirror = false;
                    bullet = new TeslaBulletType(2.7f, 135){{
                        lifetime = 100f;
                        reflectable = false;
                        hitColor = lightColor = lightningColor = trailColor = backColor = auraColor = auraLightningColor = TerraPal.violetFront;
                        frontColor = Color.white;
                        keepVelocity = false;
                        
                        auraRadius = 30f;
                        auraAlpha = 0.3f;
                        auraDelay = 15f;
                        auraLightningDamage = 55f;
                        auraLightningInterval = 8f;
                        auraLightningChance = 0.8f;
                        auraLightningSoundVolume = 0.25f;
                        
                        smokeEffect = Fx.shootSmokeSquareBig;
                        hitEffect = Fx.hitBulletColor;
                        despawnEffect = new Effect(25, e -> {
                            Draw.z(Layer.effect);
                            color(TerraPal.violetFront, TerraPal.violetBack, e.fin());
                            stroke(2f * e.fout());
                            Lines.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(auraAlpha * e.fout());
                            Fill.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(1f);
                            Drawf.light(e.x, e.y, auraRadius * 5f * e.fout(), e.color, lightOpacity);
                            color(Color.white, TerraPal.violetFront, e.fin());
                            randLenVectors(e.id, 6, e.finpow() * 18f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                            });
                        });
                    }};
                }}
            );
        }};
        besieger = new CopisUnitType("besieger"){{
            speed = 0.74f;
            drag = 0.1f;
            hitSize = 24f;
            rotateSpeed = 3f;
            health = 12000;
            armor = 24f;
            stepShake = 0.6f;

            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1.2f;
            stepSoundPitch = 0.95f;

            legCount = 4;
            legGroupSize = 2;
            legLength = 46f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -6f;
            legBaseOffset = 7.5f;
            legMaxLength = 1.2f;
            legMinLength = 0.25f;
            legLengthScl = 0.95f;
            legForwardScl = 0.9f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.35f;
            groundLayer = Layer.legUnit;
            constructor = LegsUnit::create;

            immunities.addAll(StatusEffects.shocked, StatusEffects.electrified, TerraStatusEffects.zapped);
            abilities.add(new DirectionBarrierAbility(6, 0.045f, 20f, 750f, 10f, 65f / 60f, 45f / 60f, 33f, TerraPal.violetFront, new ShrapnelBulletType(){{
                length = 90f;
                width = 25f;
                serrationLenScl = 6f;
                serrationSpaceOffset = 40f;
                serrationFadeOffset = 0f;
                serrations = 6;
                serrationWidth = 6f;
                fromColor = TerraPal.violetFront;
                toColor = TerraPal.violetBack;
                shootEffect = smokeEffect = Fx.sparkShoot;
            }}, 2, 0.5f, 50f));

            weapons.add(
                new Weapon("terra-violet-large-mount"){{
                    shootSound = TerraSounds.shootChain;
                    shootSoundVolume = 0.5f;
                    //chargeSound = Sounds.chargeVela;
                    x = 43f / 4f;
                    y = 22f / 4f;
                    shootY = 11f;
                    reload = 135f;
                    cooldownTime = 120f;
                    layerOffset = -0.002f;
                    smoothReloadSpeed = 0.15f;
                    recoil = 1.5f;
                    rotate = true;
                    rotateSpeed = 1.7f;
                    rotationLimit = 25f;
                    shake = 3f;

                    shoot = new ShootPattern(){{
                        shots = 12;
                        shotDelay = 1.5f;
                        firstShotDelay = 45f;
                    }};
                    
                    parts.addAll(
                        new RegionPart("-none") {{
                            mirror = under = drawRegion = false;
                            x = 0f;
                            y = 11f;
                            children.addAll(
                                new FlarePart(){{
                                    progress = PartProgress.charge.add(PartProgress.heat).curve(Interp.fastSlow);
                                    color1 = TerraPal.violetFront;
                                    radius = 0;
                                    radiusTo = 11;
                                    stroke = 3f;
                                    rotation = 45f;
                                }}
                            );
                        }}
                    );
                    bullet = new ChainLightningBulletType() {{
                        lightningColor = hitColor = TerraPal.violetFront;
                        range = 145;
                        width = 7;
                        shootEffect = new MultiEffect(Fx.colorSparkBig, Fx.shootBigColor);
                        hitEffect = Fx.hitBulletColor;
                        hitSound = TerraSounds.shootChain;
                        hitSoundVolume = 0.3f;
                        arc = 0.15f;
                        targetRange = 50;
                        damage = 65;
                        jumpDamageFactor = 0.7f;
                        chainLightning = 2;
                        segmentLength = 4;
                    }};
                }},
                new Weapon("terra-small-tesla-mount"){{
                    shootSound = Sounds.shootLaser;
                    shootSoundVolume = 1.3f;
                    x = 36f / 4f;
                    y = -31f / 4f;
                    shootY = 3f;
                    reload = 45f;
                    layerOffset = -0.002f;
                    recoil = 2f;
                    baseRotation = -135f;
                    inaccuracy = 25f;
                    shootCone = 360f;
                    
                    shoot = new ShootPattern(){{
                        shots = 5;
                        shotDelay = 4f;
                    }};
                    bullet = new BasicBulletType(5.2f, 34f){{
                        lifetime = 85f;
                        sprite = "circle-bullet";
                        reflectable = false;
                        width = 4f;
                        height = 4f;
                        shrinkY = 0f;
                        hitColor = lightColor = trailColor = backColor = TerraPal.violetFront;
                        frontColor = Color.white;
                        trailWidth = 1.2f;
                        trailLength = 7;
                        armorMultiplier = 0.5f;
                        homingRange = 640f;
                        homingPower = 0.15f;
                        homingDelay = 8f;
                        parts.add(new FlarePart(){{
                            color1 = TerraPal.violetFront;
                            radius = radiusTo = 10;
                            stroke = 2.75f;
                            sides = 2;
                        }});
                        shootEffect = Fx.none;
                        smokeEffect = Fx.shootSmokeSquare;
                        despawnEffect = hitEffect = new Effect(20, e -> {
                            Draw.z(Layer.effect);
                            color(Color.white, TerraPal.violetFront, e.fin());
                            stroke(0.5f + e.fout());
                            randLenVectors(e.id, 5, e.fin() * 15f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                            });
                            Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
    
                            stroke(1f);
                            float rad = Mathf.lerp(10f, 0f, e.fin());
                            Draw.color(TerraPal.violetFront);
                            for(int j = 0; j < 2; j++){
                                Drawf.tri(e.x, e.y, 2.75f, rad, j * 180f);
                            }
                            Draw.color(Color.white);
                            for(int j = 0; j < 2; j++){
                                Drawf.tri(e.x, e.y, 2.75f * 0.5f, rad * 0.5f, j * 180f);
                            }
                        });
                    }};
                }},
                new Weapon("terra-large-tesla-mount"){{
                    shootSound = TerraSounds.shootFastLaser;
                    x = 0f;
                    y = -2f;
                    shootY = 0f;
                    reload = 110f;
                    recoil = 0.75f;
                    rotate = true;
                    rotateSpeed = 3f;
                    mirror = false;
                    bullet = new TeslaBulletType(1.55f, 215){{
                        lifetime = 180f;
                        reflectable = false;
                        hitColor = lightColor = lightningColor = trailColor = backColor = auraColor = auraLightningColor = TerraPal.violetFront;
                        frontColor = Color.white;
                        keepVelocity = false;
                        width = height = 12f;
                        pierceCap = 4;
                        
                        auraRadius = 45f;
                        auraStroke = 3f;
                        auraAlpha = 0.25f;
                        auraDelay = 20f;
                        auraLightnings = 5;
                        auraLightningBrokenness = 10;
                        auraLightningDamage = 80f;
                        auraLightningInterval = 9f;
                        auraLightningChance = 0.75f;
                        auraLightningSoundVolume = 0.2f;
                        
                        smokeEffect = Fx.shootSmokeSquareBig;
                        hitEffect = Fx.hitBulletColor;
                        despawnEffect = new Effect(25, e -> {
                            Draw.z(Layer.effect);
                            color(TerraPal.violetFront, TerraPal.violetBack, e.fin());
                            stroke(3f * e.fout());
                            Lines.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(auraAlpha * e.fout());
                            Fill.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(1f);
                            Drawf.light(e.x, e.y, auraRadius * 5f * e.fout(), e.color, lightOpacity);
                            color(Color.white, TerraPal.violetFront, e.fin());
                            randLenVectors(e.id, 8, e.finpow() * 22f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                            });
                        });
                    }};
                }}
            );
        }};
        devastator = new CopisUnitType("devastator"){{
            speed = 0.55f;
            drag = 0.1f;
            hitSize = 34f;
            rotateSpeed = 2f;
            health = 40000;
            armor = 38f;
            stepShake = 2f;

            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1.5f;
            stepSoundPitch = 0.8f;

            legCount = 6;
            legGroupSize = 3;
            legLength = 54f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -4f;
            legBaseOffset = 8f;
            legMaxLength = 1.3f;
            legMinLength = 0.3f;
            legLengthScl = 1f;
            legForwardScl = 0.95f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.45f;
            groundLayer = Layer.legUnit + 1f;
            constructor = LegsUnit::create;
            range = 105f;

            immunities.addAll(StatusEffects.shocked, StatusEffects.electrified, TerraStatusEffects.zapped, TerraStatusEffects.energyOverload);
            abilities.add(new DirectionBarrierAbility(3, 0.03f, 36f, 3000f, 20f, 150f / 60f, 90f / 60f, 45f, TerraPal.violetFront, new ShrapnelBulletType(){{
                length = 110f;
                width = 35f;
                serrationLenScl = 6f;
                serrationSpaceOffset = 40f;
                serrationFadeOffset = 0f;
                serrations = 4;
                serrationWidth = 6f;
                fromColor = TerraPal.violetFront;
                toColor = TerraPal.violetBack;
                shootEffect = smokeEffect = Fx.sparkShoot;
            }}, 4, 0.75f, 65f));
            abilities.add(new DamageEnergyFieldAbility(35f, 25f, 150f){{
                status = TerraStatusEffects.energyOverload;
                statusDuration = 60f * 3f;
                maxTargets = 15;
                y = -0.75f;
                color = TerraPal.violetFront;
                sectors = 3;
                effectRadius = 2f;
            }});

            weapons.add(
                new Weapon("terra-violet-heavy-laser-weapon"){{
                    shootSound = Sounds.beamPlasma;
                    shootSoundVolume = 0.75f;
                    initialShootSound = Sounds.shootBeamPlasma;
                    x = -69f / 4f;
                    y = 14f / 4f;
                    shootY = 5f;
                    reload = 120f;
                    cooldownTime = (reload * 2f) * 0.9f;
                    layerOffset = -0.002f;
                    smoothReloadSpeed = 0.15f;
                    recoil = 2.5f;
                    continuous = true;
                    rotate = true;
                    rotateSpeed = 1f;
                    rotationLimit = 40f;
                    alternate = false;
                    
                    parts.addAll(
                        new RegionPart("-none") {{
                            mirror = under = drawRegion = false;
                            x = 0f;
                            y = 5f;
                            children.addAll(
                                new FlarePart(){{
                                    progress = PartProgress.reload.curve(0.7f, 0.3f).curve(Interp.fastSlow);
                                    color1 = TerraPal.violetFront;
                                    radius = 0;
                                    radiusTo = 15;
                                    stroke = 3.5f;
                                    rotation = 45f;
                                }}
                            );
                        }}
                    );
                    bullet = new AcceleratingLaserBulletType(55f){{
                        maxLength = 180f;
                        maxRange = 180f;
                        oscOffset = 0.3f;
                        lifetime = 140f;
                        width = 10f;
                        shake = 2f;
                        collisionWidth = 7f;
                        // status = TerraStatusEffects.energyOverload;
                        // statusDuration = 120f;
                        colors = new Color[]{TerraPal.violetFront.cpy().a(0.3f), TerraPal.violetFront, Color.white};
                        pierceCap = 5;
                        pierceBuilding = true;
                        hitColor = TerraPal.violetFront;
                        shootEffect = hitEffect = new Effect(27f, e ->
                        Angles.randLenVectors(e.id, 8, 90f * e.fin(), e.rotation, 80f, (x, y) -> {
                            float angle = Mathf.angle(x, y);
                            color(TerraPal.violetFront, e.fin());
                            Lines.stroke(1.5f);
                            Lines.lineAngleCenter(e.x + x, e.y + y, angle, e.fslope() * 13f);
                        }));

                        intervalBullets = 1;
                        intervalDelay = 20;
                        bulletInterval = 2.5f;
                        intervalRandomSpread = 0f;
                        intervalBullet = new BulletType(){{
                            speed = damage = 0f;
                            keepVelocity = false;
                            instantDisappear = true;
                            hitEffect = despawnEffect = shootEffect = smokeEffect = Fx.none;
                            createChance = 0.85f;
                            lightningColor = TerraPal.violetFront;
                            lightningCone = 20f;
                            lightningDamage = 70f;
                            lightning = 1;
                            lightningLength = 17;
                            lightningLengthRand = 5;
                        }};
                    }};
                }},
                new Weapon("terra-violet-compact-launcher"){{
                    shootSound = TerraSounds.shootLaunch;
                    shootSoundVolume = 0.5f;
                    x = 0f;
                    y = 37f / 4f;
                    shootY = 0f;
                    reload = 70f;
                    inaccuracy = 50f;
                    shootCone = 10f;
                    mirror = false;
                    rotate = true;
                    rotateSpeed = 3.6f;
                    rotationLimit = 60f;
                    
                    shoot = new ShootBarrel(){{
                        shots = 4;
                        shotDelay = 5f;
                        barrels = new float[]{
                            13.5f / 4f, 2f, 0f, 
                            0f, 2f, 0f, 
                            -13.5f / 4f, 2f, 0f
                        };
                    }};
                    bullet = new BasicBulletType(3.4f, 45){{
                        lifetime = 55f;
                        splashDamage = damage * 0.6f;
                        splashDamageRadius = 4f * 8f;
                        scaledSplashDamage = true;
                        sprite = "terra-strike";
                        drag = -0.004f;
                        followAimSpeed = 2f;
                        width = 10f;
                        height = 13f;
                        shrinkY = 0.1f;
                        hitColor = lightColor = trailColor = backColor = TerraPal.violetFront;
                        frontColor = Color.white;
                        trailWidth = 1.5f;
                        trailLength = 7;
                        despawnHit = true;
                        despawnEffect = hitEffect = new MultiEffect(TerraFx.circleFadeBig, new WrapEffect(Fx.shootQuellPulse, hitColor));
                        despawnSound = Sounds.unitExplode1;
                        fragBullets = 1;
                        fragLifeMin = 0.5f;
                        fragBullet = new TeslaBulletType(0f, 85){{
                            createChance = 0.2f;
                            lifetime = 140f;
                            reflectable = false;
                            hitColor = lightColor = lightningColor = trailColor = backColor = auraColor = auraLightningColor = TerraPal.violetFront;
                            frontColor = Color.white;
                            keepVelocity = false;
                            
                            auraRadius = 25f;
                            auraStroke = 2f;
                            auraAlpha = 0.2f;
                            auraDelay = 10f;
                            auraLightnings = 3;
                            auraLightningDamage = 40f;
                            auraLightningInterval = 10f;
                            auraLightningChance = 0.666f;
                            auraLightningSoundVolume = 0.2f;
                            
                            smokeEffect = shootEffect = Fx.none;
                            hitEffect = Fx.hitBulletColor;
                            despawnEffect = new Effect(25, e -> {
                                Draw.z(Layer.effect);
                                color(TerraPal.violetFront, TerraPal.violetBack, e.fin());
                                stroke(auraStroke * e.fout());
                                Lines.circle(e.x, e.y, e.fout() * auraRadius);
                                alpha(auraAlpha * e.fout());
                                Fill.circle(e.x, e.y, e.fout() * auraRadius);
                                alpha(1f);
                                Drawf.light(e.x, e.y, auraRadius * 5f * e.fout(), e.color, lightOpacity);
                                color(Color.white, TerraPal.violetFront, e.fin());
                                randLenVectors(e.id, 8, e.finpow() * 22f, (x, y) -> {
                                    float ang = Mathf.angle(x, y);
                                    lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                                });
                            });
                        }};
                    }};
                }},
                
                new Weapon("terra-violet-small-weapon-thing"){{
                    shootSound = TerraSounds.shootFastLaser;
                    shootSoundVolume = 0.3f;
                    x = 35f / 4f;
                    y = -61f / 4f;
                    shootY = 1f;
                    reload = 8f;
                    recoil = 2f;
                    rotate = true;
                    alternate = false;
                    rotateSpeed = 8f;
                    predictTarget = false;
                    // controllable = false;
                    // autoTarget = true;
                    recoil = 0.5f;
                    
                    bullet = new RailBulletType() {{
                        length = 165f;
                        damage = 50f;
                        // collidesGround = false;
                        shieldDamageMultiplier = 1.5f;
                        hitColor = TerraPal.violetFront;
                        shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                        smokeEffect = TerraFx.shootRing;
                        hitEffect = Fx.hitBulletColor;
                        endEffect = new Effect(14f, e -> {
                            color(e.color);
                            Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                            color(Color.white);
                            Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        });
                        lineEffect = new Effect(20f, e -> {
                            if (!(e.data instanceof Vec2 v)) return;
    
                            color(e.color);
                            stroke(e.fout() * 1.1f + 0.6f);
    
                            Fx.rand.setSeed(e.id);
                            for (int i = 0; i < 7; i++) {
                                Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                                Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                            }
    
                            e.scaled(14f, b -> {
                                stroke(b.fout() * 3f);
                                color(e.color);
                                Lines.line(e.x, e.y, v.x, v.y);
                            });
                            e.scaled(14f, b -> {
                                stroke(b.fout() * 1.5f);
                                color(Color.white);
                                Lines.line(e.x, e.y, v.x, v.y);
                            });
                        });
                    }};
                }},
                new Weapon("terra-devastator-tesla"){{
                    shootSound = TerraSounds.shootLaunch;
                    x = 0f;
                    y = -0.75f;
                    shootY = 0f;
                    reload = 390f;
                    recoil = 0f;
                    mirror = rotate = false;
                    shootCone = 360f;
                    shoot = new ShootPattern(){{
                        shots = 9;
                        shotDelay = 0f;
                    }};
                    minWarmup = 0.9f;
                    shootWarmupSpeed = 0.03f;
                    xRand = yRand = hitSize * 5f;
                    parts.add(new RingPart(){{
                        stroke = 1f;
                        radius = 3.25f;
                        color = TerraPal.violetFront;
                        colorTo = TerraPal.violetBack;
                        progress = PartProgress.reload;
                    }});
                    bullet = new TeslaBulletType(0f, 240){{
                        rangeOverride = xRand;
                        createChance = 0.75f;
                        lifetime = 160f;
                        reflectable = false;
                        hitColor = lightColor = lightningColor = trailColor = backColor = auraColor = auraLightningColor = TerraPal.violetFront;
                        frontColor = Color.white;
                        keepVelocity = false;
                        width = height = 12f;
                        pierceCap = 5;
                        
                        auraRadius = 42f;
                        auraStroke = 3f;
                        auraAlpha = 0.25f;
                        auraDelay = 20f;
                        auraLightnings = 3;
                        auraLightningBrokenness = 8;
                        auraLightningDamage = 90f;
                        auraLightningInterval = 5f;
                        auraLightningChance = 0.6f;
                        auraLightningSoundVolume = 0.25f;
                        
                        smokeEffect = shootEffect = Fx.none;
                        hitEffect = Fx.hitBulletColor;
                        despawnEffect = new Effect(25, e -> {
                            Draw.z(Layer.effect);
                            color(TerraPal.violetFront, TerraPal.violetBack, e.fin());
                            stroke(auraStroke * e.fout());
                            Lines.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(auraAlpha * e.fout());
                            Fill.circle(e.x, e.y, e.fout() * auraRadius);
                            alpha(1f);
                            Drawf.light(e.x, e.y, auraRadius * 5f * e.fout(), e.color, lightOpacity);
                            color(Color.white, TerraPal.violetFront, e.fin());
                            randLenVectors(e.id, 8, e.finpow() * 22f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                            });
                        });
                    }};
                }                            
                    @Override
                    protected void shoot(Unit unit, WeaponMount mount, float shootX, float shootY, float rotation){
                        super.shoot(unit, mount, shootX, shootY, rotation);
                        TerraFx.devastatorEject.at(unit.x + Angles.trnsx(unit.rotation - 90f, x, y), unit.y + Angles.trnsy(unit.rotation - 90f, x, y), rotation, TerraPal.violetFront, unit);
                    }
                }
            );
        }};

        glow = new CopisUnitType("glow"){{
            flying = true;
            speed = 2.3f;
            rotateSpeed = 7f;
            drag = 0.05f;
            accel = 0.05f;
            hitSize = 14f;
            health = 950;
            armor = 6;
            buildSpeed = 0.75f;
            engineSize = 3f;
            engineOffset = 7f;
            lowAltitude = true;
            constructor = UnitEntity::create;
            setEnginesMirror(
                new UnitEngine(25f / 4f, -21f / 4f, 1.8f, -45f)
            );
            abilities.addAll(
                new RegenAbility() {{
                    amount = 25f / 60f;
                }}
            );
            
            weapons.add(
                new Weapon("terra-glow-weapon"){{
                    shootSound = Sounds.shootMissilePlasma;
                    x = 0f;
                    y = 0f;
                    shootY = 7f;
                    reload = 90f;
                    cooldownTime = reload * 1.75f;
                    recoil = 0f;
                    inaccuracy = 1f;
                    velocityRnd = 0.1f;
                    mirror = false;
                    minWarmup = 0.8f;
                    parts.addAll(
                        new RegionPart("-spine"){{
                            progress = PartProgress.warmup;
                            heatProgress = p -> Mathf.absin(Time.time * 2f, 7f, 1f);
                            mirror = true;
                            layerOffset = -0.01f;
                            heatLayerOffset = 0.005f;
                            heatColor = TerraPal.pinkFront;
                            moveX = -4f;
                            moveY = 4f;
                            moveRot = 190f;
                            x = -31f / 4f + 4f;
                            y = 2.5f / 4f - 4f;
                        }},
                        new RegionPart("-spine"){{
                            progress = PartProgress.warmup.delay(0.5f);
                            heatProgress = p -> Mathf.absin((Time.time + 8) * 2f, 7f, 1f);
                            mirror = true;
                            layerOffset = -0.01f;
                            heatLayerOffset = 0.005f;
                            heatColor = TerraPal.pinkFront;
                            moveX = -4f;
                            moveY = 4f;
                            moveRot = 150f;
                            x = -29f / 4f + 4f;
                            y = 15.5f / 4f - 4f;
                        }}
                    );
                    bullet = new FlakBulletType(2.5f, 85){{
                        sprite = "missile-large";
                        //for targeting
                        collidesGround = collidesAir = true;
                        explodeRange = 40f;
                        width = height = 10f;
                        shrinkY = 0f;
                        drag = -0.003f;
                        homingRange = 60f;
                        keepVelocity = false;
                        lightRadius = 60f;
                        lightOpacity = 0.7f;
                        despawnSound = Sounds.explosion;
    
                        splashDamageRadius = 30f;
                        splashDamage = 55f;
                        healPercent = 2.3f;
                        collidesTeam = true;
    
                        lifetime = 65f;
                        backColor = lightColor = trailColor = lightColor = healColor = TerraPal.pinkFront;
                        frontColor = Color.white;
    
                        hitEffect = new MultiEffect(new WrapEffect(Fx.dynamicSpikes, TerraPal.pinkFront, 30f), new ExplosionEffect(){{
                            lifetime = 28f;
                            waveStroke = 6f;
                            waveLife = 10f;
                            waveRadBase = 7f;
                            waveColor = sparkColor = TerraPal.pinkBack;
                            waveRad = 30f;
                            smokes = 6;
                            smokeColor = TerraPal.pinkFront;
                            sparks = 6;
                            sparkRad = 35f;
                            sparkStroke = 1.5f;
                            sparkLen = 4f;
                        }});
    
                        weaveScale = 8f;
                        weaveMag = 1f;
    
                        trailWidth = 4f;
                        trailLength = 21;
    
                        buildingDamageMultiplier = 0.5f;

                        fragLifeMin = 1f;
                        fragVelocityMin = 1;
                        fragBullets = 8;
                        fragRandomSpread = 0;
                        fragSpread = 360f / 8f;
                        fragBullet = new BasicBulletType(4.5f, 28){{
                            buildingDamageMultiplier = 0.5f;
                            lifetime = 40f;
                            width = 4.5f;
                            weaveRandom = false;
                            weaveMag = 20;
                            weaveScale = -5;
                            height = 8;
                            healPercent = 0.25f;
                            collidesTeam = true;
                                    
                            pierce = true;
                            sprite = "missile-large";
                            backColor = hitColor = trailColor = lightColor = healColor = TerraPal.pinkFront;
                            frontColor = Color.white;
                            trailWidth = 2f;
                            trailLength = 6;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                        }};
                    }};
                }},
                new RepairBeamWeapon("terra-pink-heal-mount"){{
                    x = 19f / 4f;
                    y = -7f / 4f;
                    shootY = 5f;
                    cooldownTime = 30f;
                    beamWidth = 0.6f;
                    repairSpeed = 30f / 60f;
                    laserColor = healColor = heatColor = TerraPal.pinkFront;
    
                    bullet = new BulletType(){{
                        maxRange = 100f;
                    }};
                }}
            );
        }};

        fever = new CopisUnitType("fever"){{
            flying = true;
            speed = 2f;
            rotateSpeed = 5f;
            drag = 0.05f;
            accel = 0.06f;
            hitSize = 12f;
            health = 900;
            armor = 7;
            engineSize = 2.65f;
            engineOffset = 1f;
            //engineLayer = Layer.effect;
            lowAltitude = true;
            trailLength = 9;
            constructor = UnitEntity::create;
            immunities.addAll(TerraStatusEffects.acidCorroded);

            weapons.add(new Weapon("terra-lime-micro-launcher"){{
                shootSound = Sounds.shootMissile;
                x = 26.5f / 4f;
                y = 6f / 4f;
                shootY = 1.5f / 4f;
                reload = 20f;
                inaccuracy = 5f;
                velocityRnd = 0.2f;
                rotate = true;
                rotateSpeed = 3.4f;
                bullet = new MissileBulletType(4f, 31){{
                    width = 8f;
                    height = 8f;
                    shrinkY = 0f;
                    drag = -0.003f;
                    homingRange = 60f;
                    scaleKeepVelocity = true;
                    splashDamageRadius = 2.5f * 8f;
                    splashDamage = 16f;
                    lifetime = 50f;
                    trailColor = backColor = TerraPal.limeBack;
                    frontColor = TerraPal.limeFront;
                    hitEffect = despawnEffect = TerraFx.acidExplosion;
                    weaveScale = 4f;
                    weaveMag = 1f;
                    puddles = 4;
                    puddleRange = 2.25f * 8f;
                    puddleAmount = 13f;
                    puddleLiquid = TerraLiquids.acid;
                    status = TerraStatusEffects.acidCorroded;
                    statusDuration = 30f;
                }};
            }});
        }};
        disease = new CopisUnitType("disease"){{
            flying = true;
            speed = 1.7f;
            rotateSpeed = 4f;
            drag = 0.05f;
            accel = 0.06f;
            hitSize = 19f;
            health = 3000;
            armor = 12;
            engineSize = 4.25f;
            engineOffset = 1f;
            lowAltitude = true;
            trailLength = 11;
            constructor = UnitEntity::create;
            immunities.addAll(TerraStatusEffects.acidCorroded);

            weapons.add(
                new Weapon("terra-lime-small-compact-launcher"){{
                    shootSound = Sounds.shootMissile;
                    x = 32f / 4f;
                    y = 24f / 4f;
                    shootY = 2.5f / 4f;
                    reload = 40f;
                    inaccuracy = 15f;
                    velocityRnd = 0.2f;
                    rotate = true;
                    rotateSpeed = 3f;
                    shoot = new ShootAlternate(){{
                        shots = 3;
                        shotDelay = 3.333f;
                        spread = 2.5f;
                        barrels = 2;
                    }};
                    bullet = new MissileBulletType(4.2f, 55){{
                        width = 10f;
                        height = 10f;
                        shrinkY = 0f;
                        drag = -0.003f;
                        homingRange = 60f;
                        scaleKeepVelocity = true;
                        splashDamageRadius = 3f * 8f;
                        splashDamage = damage * 0.5f;
                        lifetime = 60f;
                        trailColor = backColor = TerraPal.limeBack;
                        frontColor = TerraPal.limeFront;
                        hitEffect = despawnEffect = TerraFx.acidExplosion;
                        weaveScale = 4f;
                        weaveMag = 1f;
                        puddles = 5;
                        puddleRange = 3.5f * 8f;
                        puddleAmount = 16f;
                        puddleLiquid = TerraLiquids.acid;
                        status = TerraStatusEffects.acidCorroded;
                        statusDuration = 60f;
                        armorMultiplier = 0.8f;
                    }};
                }},
                new Weapon("terra-lime-micro-launcher"){{
                    shootSound = Sounds.shootMissileLong;
                    x = 41.5f / 4f;
                    y = -2f / 4f;
                    shootY = 1.5f / 4f;
                    reload = 90f;
                    recoil = 0.75f;
                    rotate = true;
                    rotateSpeed = 5f;
                    bullet = new MissileBulletType(6.5f, 20){{
                        width = 6f;
                        height = 8f;
                        shrinkY = 0f;
                        drag = 0f;
                        homingRange = 20f;
                        scaleKeepVelocity = true;
                        splashDamage = 0f;
                        lifetime = 30f;
                        trailColor = backColor = TerraPal.limeFront;
                        frontColor = Color.white;
                        hitEffect = despawnEffect = TerraFx.acidExplosionAlt;
                        weaveMag = 0f;
                        status = TerraStatusEffects.virusA;
                        statusDuration = 300f;
                        blockArmorMultiplier = 1.5f;
                    }};
                }}
            );
        }};
        pandemicMissile = new MissileUnitType("pandemic-missile"){{
            speed = 5f;
            maxRange = 6f;
            lifetime = 70f;
            hitSize = 8f;
            outlineColor = TerraPal.copisOutline;
            healColor = TerraPal.pinkFront;
            engineColor = trailColor = TerraPal.limeFront;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 3f;
            rotateSpeed = 5f;
            trailLength = 7;
            missileAccelTime = 0f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.2f;
            deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 6f;

            health = 500;
            armor = 6;
            hidden = false;
            immunities.addAll(StatusEffects.burning, StatusEffects.melting, TerraStatusEffects.sunBurn, 
                              StatusEffects.corroded, TerraStatusEffects.leadCorroded, TerraStatusEffects.acidCorroded, 
                              TerraStatusEffects.virusA);

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 2f;
                bullet = new ExplosionBulletType(88f, 7f * 8){{
                    hitColor = TerraPal.limeFront;
                    shootEffect = new WrapEffect(Fx.shootQuellPulse, hitColor);
                    collidesAir = true;
                    buildingDamageMultiplier = 3f;
                    puddles = 3;
                    puddleRange = 3f * 8f;
                    puddleAmount = 50f;
                    puddleLiquid = TerraLiquids.acid;
                    status = TerraStatusEffects.virusA;
                    statusDuration = 150f;
                }};
            }});
        }};
        pandemic = new CopisUnitType("pandemic"){{
            flying = true;
            speed = 1.4f;
            rotateSpeed = 3f;
            drag = 0.05f;
            accel = 0.06f;
            hitSize = 32f;
            health = 10000;
            armor = 20;
            engineSize = 5.8f;
            engineOffset = 1.5f;
            lowAltitude = true;
            trailLength = 14;
            constructor = UnitEntity::create;
            immunities.addAll(TerraStatusEffects.acidCorroded, TerraStatusEffects.virusA);

            weapons.add(
                new ConstructWeapon("terra-pandemic-missile"){{
                    x = 50f / 4f;
                    y = 43f / 4f;
                    shootY = 0f;
                    shootSound = Sounds.shootMissileSmall;
                    reload = 45f;
                    rotate = true;
                    rotationLimit = 10f;
                    rotateSpeed = 1f;
                    shootCone = 90f;
                    mirror = true;
                    predictTarget = false;
                    layerOffset = -0.002f;
                    bullet = new BulletType(){{
                        shootEffect = smokeEffect = Fx.none;
                        //shake = 1f;
                        speed = 0.001f;
                        keepVelocity = false;
                        targetMissiles = false;
                        spawnUnit = pandemicMissile;
                    }};
                }},
                new Weapon("terra-lime-compact-launcher"){{
                    shootSound = Sounds.shootMissileLarge;
                    x = 39f / 4f;
                    y = 32f / 4f;
                    shootY = 8.5f / 4f;
                    reload = 130f;
                    inaccuracy = 10f;
                    velocityRnd = 0.2f;
                    rotate = true;
                    rotateSpeed = 2.5f;
                    shoot = new ShootAlternate(){{
                        shots = 5;
                        shotDelay = 5f;
                        spread = 27f / 4f;
                        barrels = 3;
                    }};
                    bullet = new MissileBulletType(3.8f, 75, "missile-large"){{
                        width = 11f;
                        height = 9f;
                        shrinkY = 0f;
                        trailWidth = 3f;
                        trailLength = 5;
                        drag = -0.004f;
                        homingRange = 90f;
                        scaleKeepVelocity = true;
                        splashDamageRadius = 5f * 8f;
                        splashDamage = damage * 0.65f;
                        lifetime = 80f;
                        trailColor = backColor = TerraPal.limeBack;
                        frontColor = TerraPal.limeFront;
                        hitEffect = despawnEffect = TerraFx.acidExplosionBig;
                        weaveScale = 3f;
                        weaveMag = 1f;
                        puddles = 7;
                        puddleRange = 6f * 8f;
                        puddleAmount = 24f;
                        puddleLiquid = TerraLiquids.acid;
                        status = TerraStatusEffects.acidCorroded;
                        statusDuration = 90f;
                        armorMultiplier = 0.75f;
                    }};
                }},
                new Weapon("terra-lime-small-injector"){{
                    shootSound = TerraSounds.shootEnergyBolt;
                    shootSoundVolume = 0.5f;
                    x = 54f / 4f;
                    y = -20f / 4f;
                    shootY = 2f / 4f;
                    reload = 90f;
                    rotate = true;
                    rotateSpeed = 8f;
                    bullet = new BasicBulletType(13f, 30){{
                        sprite = "missile";
                        width = 6f;
                        height = 11f;
                        shrinkY = 0f;
                        lifetime = 20f;
                        trailWidth = 1.2f;
                        trailLength = 3;
                        trailColor = backColor = TerraPal.limeFront;
                        frontColor = Color.white;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        status = TerraStatusEffects.virusB;
                        statusDuration = 450f;
                        blockArmorMultiplier = 2f;
                        fragBullets = 1;
                        fragOnAbsorb = fragOnDespawn = false;
                        fragVelocityMin = fragOffsetMax = 1f;
                        fragRandomSpread = 0f;
                        fragBullet = new BasicBulletType(0f, 0){{
                            sprite = "missile";
                            width = 6f;
                            height = 11f;
                            shrinkY = 0f;
                            lifetime = 40f;
                            trailColor = backColor = TerraPal.limeFront;
                            frontColor = Color.white;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            sticky = true;
                        }};
                    }};
                }}
            );
        }};

        noise = new CopisUnitType("noise"){{
            health = 1100;
            armor = 8;
            hitSize = 9f;
            omniMovement = false;
            rotateSpeed = 2.4f;
            drownTimeMultiplier = 1.75f;
            segments = 3;
            drawBody = false;
            crushDamage = 0.6f;
            aiController = HugAI::new;
            constructor = CrawlUnit::create;
            targetAir = false;

            segmentScl = 3f;
            segmentPhase = 5f;
            segmentMag = 0.5f;
            segmentMaxRot = 35f;
            speed = 1.2f;

            immunities.addAll(StatusEffects.muddy, StatusEffects.tarred, StatusEffects.wet);

            weapons.add(new Weapon("terra-red-small-mount"){{
                shootSound = Sounds.shootArtillery;
                x = 0f;
                y = -2.5f / 4f;
                shootY = 2f;
                reload = 60f;
                mirror = false;
                rotate = true;
                rotateSpeed = 5f;
                recoil = 1f;
                bullet = new ArtilleryBulletType(2f, 40, "shell"){{
                    hitEffect = TerraFx.redExplosion;
                    knockback = 1f;
                    splashDamageRadius = 4f * 8f;
                    splashDamage = 85f;
                    maxRange = 15f * 8f;
                    lifetime = (maxRange / speed) - (splashDamageRadius - 8f) / speed;
                    width = height = 9f;
                    collides = true;
                    collidesTiles = true;
                    backColor = TerraPal.redBack;
                    frontColor = trailColor = TerraPal.redFront;
                    fragBullets = 4;
                    fragBullet = new ArtilleryBulletType(1.75f, 15, "shell"){{
                        hitEffect = TerraFx.redExplosion;
                        knockback = 0.25f;
                        splashDamageRadius = 2.5f * 8f;
                        splashDamage = 40f;
                        maxRange = 6f * 8f;
                        lifetime = (maxRange / speed) - (splashDamageRadius - 8f) / speed;
                        width = height = 5f;
                        collides = true;
                        collidesTiles = true;
                        backColor = TerraPal.redBack;
                        frontColor = trailColor = TerraPal.redFront;
                    }};
                }};
            }});
        }};
        
        dart = new CopisUnitType("dart"){{
            controller = u -> u.team.isAI() ? new BuilderAI(true, 400f) : new CommandAI();
            flying = true;
            targetBuildingsMobile = false;
            isEnemy = false;
            speed = 4.2f;
            rotateSpeed = 9f;
            drag = 0.06f;
            accel = 0.11f;
            hitSize = 8f;
            health = 600;
            armor = 4;
            mineSpeed = 5f;
            mineTier = 2;
            mineWalls = true;
            buildSpeed = 1.5f;
            fogRadius = 0f;
            engineSize = 2.5f;
            engineOffset = 3f;
            trailLength = 5;
            constructor = UnitEntity::create;

            weapons.add(new Weapon("terra-red-micro-weapon"){{
                shootSound = Sounds.shootLaser;
                shootSoundVolume = 1.4f;
                x = -22.5f / 4f;
                y = 8.5f / 4f;
                shootY = 3f;
                reload = 35f;
                layerOffset = -0.002f;
                recoil = 1.5f;
                inaccuracy = 5f;
                shoot = new ShootPattern(){{
                    shots = 2;
                    shotDelay = 5f;
                }};
                bullet = new BasicBulletType(4.65f, 22f){{
                    lifetime = 30f;
                    homingPower = 0.05f;
                    buildingDamageMultiplier = 0f;
                    sprite = "circle-bullet";
                    reflectable = false;
                    width = 3f;
                    height = 3f;
                    shrinkY = 0f;
                    hitColor = lightColor = trailColor = backColor = TerraPal.redFront;
                    frontColor = Color.white;
                    trailWidth = 1.1f;
                    trailLength = 4;
                    parts.add(new FlarePart(){{
                        color1 = TerraPal.redFront;
                        radius = radiusTo = 8;
                        stroke = 2f;
                        sides = 2;
                    }});
                    smokeEffect = Fx.shootSmokeSquare;
                    despawnEffect = hitEffect = new Effect(15, e -> {
                        Draw.z(Layer.effect);
                        color(Color.white, TerraPal.redFront, e.fin());
                        stroke(0.5f + e.fout());
                        randLenVectors(e.id, 5, e.fin() * 15f, (x, y) -> {
                            float ang = Mathf.angle(x, y);
                            lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                        });
                        Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());

                        stroke(1f);
                        float rad = Mathf.lerp(8f, 0f, e.fin());
                        Draw.color(TerraPal.redFront);
                        for(int j = 0; j < 2; j++){
                            Drawf.tri(e.x, e.y, 2f, rad, j * 180f);
                        }
                        Draw.color(Color.white);
                        for(int j = 0; j < 2; j++){
                            Drawf.tri(e.x, e.y, 2f * 0.5f, rad * 0.5f, j * 180f);
                        }
                    });
                }};
            }});
        }};

        tandem = new CopisUnitType("tandem"){{
            hideDetails = false;
            speed = 0.8f;
            drag = 0.13f;
            hitSize = 15f;
            health = 2000;
            armor = 13f;
            accel = 0.35f;
            rotateSpeed = 3f;
            softShadowScl = 0.7f;
            faceTarget = false;

            trailLength = 21;
            waveTrailX = 12f / 4f;
            waveTrailY = -60f / 4f;
            trailScl = 1.3f;

            moveSoundVolume = 0.3f;
            moveSound = Sounds.shipMove;

            constructor = UnitWaterMove::create;
            immunities.addAll(
                StatusEffects.muddy, StatusEffects.slow, StatusEffects.wet, 
                TerraStatusEffects.zapped, StatusEffects.shocked
            );

            abilities.add(new DamageEnergyFieldAbility(40f, 40f, hitSize * 5f){{
                status = TerraStatusEffects.zapped;
                statusDuration = 60f * 4f;
                maxTargets = 8;
                y = -5f;
                color = Color.valueOf("c1bdff");
                sectors = 4;
                effectRadius = 2.8f;
            }});

            weapons.add(new Weapon("terra-tandem-mount"){{
                reload = 47.5f;
                x = -21f / 4f;
                y = 18f / 4;
                shootX = 3.5f / 4f;
                shootY = 15f / 4f;
                rotate = true;
                rotateSpeed = 4f;
                mirror = true;
                inaccuracy = 4f;
                shoot = new ShootPattern(){{
                    shots = 3;
                    shotDelay = 6f;
                }};
                shootSound = TerraSounds.shootAlt2;
                
                bullet = new BasicBulletType(5.3f, 30){{
                    sprite = "terra-plasma";
                    velocityScaleRandMin = 0.9f;
                    width = height = 7f;
                    shrinkX = shrinkY = 0.1f;
                    despawnHit = true;
                    reflectable = false;
                    drag = 0.01f;
                    splashDamageRadius = 24f;
                    splashDamage = 50f;
                    buildingDamageMultiplier = 0.75f;
                    lifetime = 40f;
                    lightOpacity = 0.5f;
                    trailWidth = 1.3f;
                    trailLength = 6;
                    trailColor = backColor = hitColor = lightColor = Color.valueOf("c1bdff");
                    frontColor = Color.valueOf("ebeeff");
                    parts.add(new FlarePart(){{
                        color1 = backColor;
                        radius = radiusTo = 10;
                        stroke = 2f;
                        sides = 2;
                    }});
                    smokeEffect = Fx.shootSmokeSquare;
                    hitEffect = despawnEffect = TerraFx.circleFadeSmall;
                }};
            }});
        }};

        buryllius = new CopisUnitType("buryllius"){{
            hideDetails = false;
            flying = true;
            speed = 0.75f;
            rotateSpeed = 1.25f;
            drag = 0.05f;
            accel = 0.06f;
            hitSize = 40f;
            health = 28500;
            armor = 30;
            engineSize = 4.5f;
            engineOffset = 111f / 4f;
            setEnginesMirror(
                new UnitEngine(47f / 4f, -76f / 4f, 3.5f, -90f)
            );
            lowAltitude = true;
            constructor = UnitEntity::create;
            immunities.addAll(TerraStatusEffects.acidCorroded);
            parts.addAll(
                new RegionPart("-bottom"){{
                    mirror = false;
                    layer = Layer.flyingUnitLow - 0.002f;
                    outline = false;
                }}
            );
            weapons.addAll(
                new Weapon("terra-buryllius-mount"){{
                    shootSound = Sounds.shootArtillery;
                    x = 57f / 4f;
                    y = -4f / 4f;
                    shootX = -3f / 4f;
                    shootY = 14f / 4f;
                    reload = 45f;
                    mirror = true;
                    rotate = true;
                    rotateSpeed = 6f;
                    recoil = 1f;
                    bullet = new FancyLaserBulletType(){{
                        damage = 95f;
                        recoil = 0f;
                        sideAngle = 90f;
                        sideWidth = 0.8f;
                        sideLength = 30f;
                        length = 190f;
                        colors = new Color[]{Color.valueOf("ffd646").a(0.4f), Color.valueOf("ffd646"), Color.white};
                        knockback = 0.8f;
                    }};
                }},
                new Weapon("terra-buryllius-mount"){{
                    shootSound = Sounds.shootArtillery;
                    x = 118f / 4f;
                    y = -66f / 4f;
                    shootX = -3f / 4f;
                    shootY = 14f / 4f;
                    reload = 35f;
                    mirror = true;
                    rotate = true;
                    rotateSpeed = 6f;
                    recoil = 1f;
                    bullet = new FancyLaserBulletType(){{
                        damage = 95f;
                        recoil = 0f;
                        sideAngle = 90f;
                        sideWidth = 0.8f;
                        sideLength = 30f;
                        length = 190f;
                        colors = new Color[]{Color.valueOf("ffd646").a(0.4f), Color.valueOf("ffd646"), Color.white};
                        knockback = 0.8f;
                    }};
                }},
                new Weapon("terra-buryllius-dual"){{
                    shootSound = Sounds.shootDisperse;
                    x = 37f / 4f;
                    y = -51f / 4f;
                    shootY = 27f / 4f;
                    reload = 80f;
                    mirror = true;
                    rotate = true;
                    rotateSpeed = 4f;
                    recoils = 2;
                    recoil = 0.1f;
                    recoilTime = 6f;
                    layerOffset = 0.001f;
                    shoot = new ShootAlternate() {{
                        shots = 6;
                        shotDelay = 4f;
                        spread = 15f / 4;
                    }};
                    parts.add(
                        new RegionPart("-shooter-l") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            progress = heatProgress = PartProgress.recoil;
                            moveY = -1f;
                        }},
                        new RegionPart("-shooter-r") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            progress = heatProgress = PartProgress.recoil;
                            moveY = -1f;
                        }}
                    );
                    bullet = new BasicBulletType(6.7f, 50){{
                        sprite = "terra-plasma";
                        velocityScaleRandMin = 0.825f;
                        width = height = 6f;
                        shrinkX = shrinkY = 0f;
                        despawnHit = true;
                        reflectable = false;
                        drag = 0.01f;
                        splashDamageRadius = 8f;
                        splashDamage = 15f;
                        buildingDamageMultiplier = 1.15f;
                        lifetime = 40f;
                        lightOpacity = 0.5f;
                        trailWidth = 1.3f;
                        trailLength = 6;
                        trailColor = backColor = hitColor = lightColor = Color.valueOf("ffd646");
                        frontColor = Color.white;
                        parts.add(new FlarePart(){{
                            color1 = hitColor;
                            radius = radiusTo = 10;
                            stroke = 2f;
                            sides = 4;
                        }});
                        smokeEffect = Fx.shootSmokeSquare;
                        hitEffect = despawnEffect = new Effect(30, e -> {
                            Draw.z(Layer.effect);
                            color(Color.white, hitColor, e.fin());
                            stroke(0.5f + e.fout());
                            randLenVectors(e.id, 5, e.fin() * 15f, (x, y) -> {
                                float ang = Mathf.angle(x, y);
                                lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                            });
                            Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
    
                            stroke(1f);
                            float rad = Mathf.lerp(10f, 0f, e.fin());
                            Draw.color(hitColor);
                            for(int j = 0; j < 4; j++){
                                Drawf.tri(e.x, e.y, 2f, rad, j * 90f);
                            }
                            Draw.color(Color.white);
                            for(int j = 0; j < 4; j++){
                                Drawf.tri(e.x, e.y, 2f * 0.5f, rad * 0.5f, j * 90f);
                            }
                        });
                    }};
                }},
                new Weapon("terra-buryllius-artillery"){{
                    shootSound = Sounds.shootRipple;
                    x = 110f / 4f;
                    y = -6f / 4f;
                    shootY = 28f / 4f;
                    reload = 100f;
                    mirror = true;
                    rotate = true;
                    rotateSpeed = 2.5f;
                    recoil = 0.5f;
                    layerOffset = 0.001f;
                    parts.add(
                        new RegionPart("-shooter") {{
                            mirror = false;
                            under = true;
                            progress = heatProgress = PartProgress.recoil;
                            moveY = -1.5f;
                        }}
                    );
                    bullet = new ArtilleryBulletType(3.5f, 80, "shell"){{
                        hitEffect = new Effect(26, e -> {
                            color(Color.valueOf("ffd646"));
                            e.scaled(6, i -> {
                                stroke(3f * i.fout());
                                Lines.circle(e.x, e.y, 3f + i.fin() * 25f);
                            });
                            color(Pal.darkerGray);
                            randLenVectors(e.id, 5, 2f + 23f * e.finpow(), (x, y) -> {
                                Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
                            });
                            color(Color.valueOf("ffd646"));
                            stroke(e.fout());
                    
                            randLenVectors(e.id + 1, 4, 1f + 23f * e.finpow(), (x, y) -> {
                                lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + e.fout() * 3f);
                            });
                            Drawf.light(e.x, e.y, 45f, Color.valueOf("ffd646"), 0.8f * e.fout());
                        });
                        knockback = 2f;
                        splashDamageRadius = 6f * 8f;
                        splashDamage = 100f;
                        maxRange = 25f * 8f;
                        lifetime = (maxRange / speed) - (splashDamageRadius - 8f) / speed;
                        width = height = 11f;
                        collides = true;
                        collidesTiles = true;
                        backColor = trailColor = hitColor = lightColor = Color.valueOf("ffd646");
                        frontColor = Color.white;
                        fragBullets = 7;
                        fragBullet = new ArtilleryBulletType(3f, 35, "shell"){{
                            hitEffect = new Effect(26, e -> {
                                color(Color.valueOf("ffd646"));
                                e.scaled(6, i -> {
                                    stroke(3f * i.fout());
                                    Lines.circle(e.x, e.y, 3f + i.fin() * 20f);
                                });
                                color(Pal.darkerGray);
                                randLenVectors(e.id, 5, 2f + 23f * e.finpow(), (x, y) -> {
                                    Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
                                });
                                color(Color.valueOf("ffd646"));
                                stroke(e.fout());
                        
                                randLenVectors(e.id + 1, 4, 1f + 23f * e.finpow(), (x, y) -> {
                                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + e.fout() * 3f);
                                });
                                Drawf.light(e.x, e.y, 45f, Color.valueOf("ffd646"), 0.8f * e.fout());
                            });
                            knockback = 0.5f;
                            splashDamageRadius = 3f * 8f;
                            splashDamage = 50f;
                            maxRange = 15f * 8f;
                            lifetime = (maxRange / speed) - (splashDamageRadius - 8f) / speed;
                            width = height = 5f;
                            collides = true;
                            collidesTiles = true;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("ffd646");
                            frontColor = Color.white;
                        }};
                    }};
                }},
                new Weapon("terra-buryllius-weapon"){{
                    shootSound = Sounds.shootNavanax;
                    soundPitchMin = 1f;
                    top = false;
                    mirror = false;
                    shake = 11f;
                    shootY = 0f;
                    x = y = 0;
                    reload = cooldownTime = 213f;
                    recoil = 0f;
    
                    shootStatusDuration = 60f * 2f;
                    shootStatus = StatusEffects.slow;
                    parentizeEffects = true;
    
                    bullet = new FancyLaserBulletType(){{
                        length = 300f;
                        damage = 450f;
                        width = 50f;
    
                        lifetime = 50f;
    
                        lightningSpacing = 35f;
                        lightningLength = 5;
                        lightningDelay = 1.1f;
                        lightningLengthRand = 15;
                        lightningDamage = 50;
                        lightningAngleRand = 40f;
                        largeHit = true;
                        lightColor = lightningColor = Color.valueOf("ffd646");
                        colors = new Color[]{Color.valueOf("ffd646").cpy().a(0.4f), Color.valueOf("ffd646"), Color.white};
                        
                    }};
                }}
            );
        }};

        // calamity = new UnitType("calamity"){{
        //     hideDetails = false;
        //     speed = 0.3f;
        //     rotateSpeed = 0.4f;
        //     hitSize = 120f;
        //     softShadowScl = 0.8f;
        //     health = 1000000;
        //     armor = 220;
        //     drawCell = false;
        //     outlineRadius = 6;
        //     outlineColor = Color.valueOf("36363c");
        //     envDisabled = Env.none;
        //     constructor = TankUnit::create;
        //     healColor = Color.valueOf("e13131");
        //     tankMoveVolume *= 2f;
        //     tankMoveSound = Sounds.tankMoveHeavy;
        //     crushFragile = true;
        //     crushDamage = 100f;
        //     floorMultiplier = 0.3f;
        //     faceTarget = false;
        //     singleTarget = true;
        //     shadowElevation = 0.1f;
        //     omniMovement = false;
        //     treadPullOffset = 1;
        //     treadFrames = 24;
        //     treadRects = new Rect[]{new Rect(93, 186, 122, 168), new Rect(154, -210, 61, 120), new Rect(54, -282, 100, 120)};

        //     weapons.add(
        //     new Weapon("terra-calamity-cannon-side-not"){{
        //         x = 0f;
        //         y = -117f / 4f;
        //         shootX = 85 / 4f;
        //         shootY = 340 / 4f; //345
        //         rotate = true;
        //         rotateSpeed = 0.14f;
        //         reload = 20f;
        //         cooldownTime = 30f;
        //         layerOffset = 0.1f;
        //         minWarmup = 0.95f;
        //         recoil = 0f;
        //         mirror = true;
        //         shootCone = 60f;
        //         showStatSprite = false;
                
        //         bullet = new BasicBulletType(5f, 850){{
        //             lifetime = 100f;
        //             pierce = true;
        //             pierceCap = 3;
        //             homingPower = 0.13f;
        //             fragBullets = 2;
        //             fragBullet = new BasicBulletType(4f, 750){{
        //                 lifetime = 80f;
        //                 pierce = true;
        //                 pierceCap = 2;
        //                 homingPower = 0.06f;
        //             }};
        //         }};
        //     }},
        //     new Weapon("terra-calamity-cannon"){{
        //         x = 0f;
        //         y = -117f / 4f;
        //         shootY = 6f;
        //         rotate = true;
        //         rotateSpeed = 0.14f;
        //         reload = 1200f;
        //         cooldownTime = 600f;
        //         shake = 6f;
        //         layerOffset = 0.1f;
        //         minWarmup = 0.75f;
        //         recoil = 5f;
        //         mirror = false;

        //         parts.add(
        //             new RegionPart("-side") {{
        //                 mirror = under = true;
        //                 progress = PartProgress.warmup;
        //                 moveX = -2f;
        //                 moveY = 2f;
        //                 //moves.add(new PartMove(PartProgress.recoil, 0f, -1f, 0f));
        //             }}
        //         );
                
        //         bullet = new BulletType(10f, 18500){{
        //             lifetime = 300f;
        //             pierce = true;
        //             pierceBuilding = true;
        //         }};
        //     }});
        // }
        //     @Override
        //     public void init() {
        //         super.init();
        
        //         immunities = new ObjectSet<>();
        //         for (StatusEffect effect : Vars.content.statusEffects()) {
        //             if (shouldAddToImmunities(effect)) {
        //                 immunities.add(effect);
        //             }
        //         }
        //     }
        // };

        endSpawn = new UnitType("end-spawn"){{
            hideDetails = false;
            flying = true;
            speed = 1.9f;
            rotateSpeed = 4f;
            drag = 0.05f;
            accel = 0.03f;
            hitSize = 51f;
            softShadowScl = 0.6f;
            health = 40000;
            armor = 30;
            engineSize = 8.3f;
            engineOffset = 70f / 4;
            outlineRadius = 6;
            outlineColor = Color.valueOf("36363c");
            envDisabled = Env.none;
            lowAltitude = true;
            constructor = UnitEntity::create;
            healColor = Color.valueOf("e13131");

            weapons.add(
            new Weapon("terra-end-cannon"){{
                x = 107f / 4f;
                y = 69f / 4f;
                shootY = 24f;
                rotate = false;
                shootSound = TerraSounds.shootHeavy;
                reload = 108f;
                cooldownTime = 78f;
                shake = 0.6f;
                layerOffset = -0.001f;
                minWarmup = 0.75f;
                recoil = 4f;
                shake = 2f;
                
                bullet = new ArtilleryBulletType(6.5f, 185){{
                    collidesTiles = collides = true;
                    lifetime = 60f;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootSmokeSquareBig;
                    frontColor = Color.white;
                    trailEffect = new MultiEffect(Fx.artilleryTrail, Fx.artilleryTrailSmoke);
                    hitSound = Sounds.none;
                    width = 18f;
                    height = 24f;
                    rangeOverride = 385f;

                    lightColor = trailColor = hitColor = backColor = Color.valueOf("e13131");
                    lightRadius = 40f;
                    lightOpacity = 0.7f;

                    trailWidth = 4.5f;
                    trailLength = 19;
                    trailChance = -1f;

                    despawnEffect = Fx.none;
                    despawnSound = Sounds.explosionDull;

                    hitEffect = despawnEffect = new ExplosionEffect(){{
                        lifetime = 50f;
                        waveStroke = 5f;
                        waveColor = sparkColor = trailColor;
                        waveRad = 45f;
                        smokeSize = 0f;
                        smokeSizeBase = 0f;
                        sparks = 10;
                        sparkRad = 25f;
                        sparkLen = 8f;
                        sparkStroke = 3f;
                    }};

                    splashDamage = 120f;
                    splashDamageRadius = 36f;

                    fragBullets = 15;
                    fragVelocityMin = 0.5f;
                    fragRandomSpread = 130f;
                    fragLifeMin = 0.3f;
                    despawnShake = 5f;

                    collidesAir = true;

                    fragBullet = new BasicBulletType(5.5f, 37){{
                        pierceCap = 2;
                        pierceBuilding = true;

                        homingPower = 0.09f;
                        homingRange = 150f;

                        lifetime = 40f;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootSmokeSquareBig;
                        frontColor = Color.white;
                        hitSound = Sounds.none;
                        width = 12f;
                        height = 20f;

                        lightColor = trailColor = hitColor = backColor = Color.valueOf("e13131");
                        lightRadius = 40f;
                        lightOpacity = 0.7f;

                        trailWidth = 2.2f;
                        trailLength = 7;
                        trailChance = -1f;

                        collidesAir = true;

                        despawnEffect = Fx.none;
                        splashDamage = 35f;
                        splashDamageRadius = 30f;

                        hitEffect = despawnEffect = new MultiEffect(new ExplosionEffect(){{
                            lifetime = 30f;
                            waveStroke = 2f;
                            waveColor = sparkColor = trailColor;
                            waveRad = 5f;
                            smokeSize = 0f;
                            smokeSizeBase = 0f;
                            sparks = 5;
                            sparkRad = 20f;
                            sparkLen = 6f;
                            sparkStroke = 2f;
                        }}, Fx.blastExplosion);
                    }};
                }};
            }},
            new Weapon("terra-end-small-mount"){{
                x = 62f / 4f;
                y = 15f / 4f;
                rotate = true;
                rotateSpeed = 4;
                shootY = 10;
                reload = 62f;
                cooldownTime = 60f;

                bullet = new ShrapnelBulletType() {{
                    length = 178;
                    damage = 75f;
                    status = TerraStatusEffects.extinction;
                    statusDuration = 60f;
                    width = 9f;
                    fromColor = Color.valueOf("ffb59f");
                    hitColor = lightColor = lightningColor = toColor = Color.valueOf("e13131");
                    shootEffect = smokeEffect = TerraFx.fuseShoot;
                }};

                shoot = new ShootSpread(){{
                    shots = 3;
                    spread = 10f;
                }};
                shootSound = Sounds.shootFuse;
                shake = 2f;
            }},
            new PointDefenseWeapon("terra-end-smaller-mount"){{
                x = 117f / 4f;
                y = -17f / 4f;
                shootY = 3.3f;
                reload = 7f;
                targetInterval = 4f;
                targetSwitchInterval = 8f;
                
                bullet = new BulletType(){{
                    shootEffect = Fx.sparkShoot;
                    hitEffect = Fx.pointHit;
                    maxRange = 220f;
                    damage = 43f;
                }};
            }});
        }
            @Override
            public void init() {
                super.init();
        
                immunities = new ObjectSet<>();
                for (StatusEffect effect : Vars.content.statusEffects()) {
                    if (shouldAddToImmunities(effect)) {
                        immunities.add(effect);
                    }
                }
            }
        };

        endGuard = new UnitType("end-guard"){{
            hideDetails = false;
            flying = true;
            speed = 1.1f;
            rotateSpeed = 1.7f;
            drag = 0.05f;
            accel = 0.03f;
            hitSize = 94f;
            softShadowScl = 0.6f;
            health = 280000;
            armor = 70;
            fallSpeed = 0.01f;
            faceTarget = false;
            engineSize = 10f;
            engineOffset = 270f / 4;
            setEnginesMirror(
                new UnitEngine(90f / 4f, -270f / 4f, 8f, -90f)
            );
            outlineRadius = 6;
            outlineColor = Color.valueOf("36363c");
            envDisabled = Env.none;
            lowAltitude = true;
            constructor = UnitEntity::create;
            healColor = Color.valueOf("e13131");

            abilities.add(new AdaptedHealAbility(200f, 90f, hitSize * 2f, healColor){{selfHealReloadTime = 400f;}});
            abilities.add(new EnergyFieldAbility(75f, 45f, hitSize * 2.75f){{color = healColor; status = StatusEffects.melting; statusDuration = 60f; y = -81f / 4f; hitBuildings = false; healPercent = 0.003f;}});

            Weapon smallerIIMount = new Weapon("terra-end-smaller-II-mount"){{
                shootY = 3f;
                reload = 90f;
                rotate = true;
                rotateSpeed = 5f;
                predictTarget = false;
                alternate = false;
                continuous = true;
                parentizeEffects = true;
                shootSound = Sounds.beamLustre;
                bullet = new DelayedPointBulletType(){{
                    width = 10f;
                    damage = 340;
                    buildingDamageMultiplier = 0.8f;
                    rangeOverride = 330;
                    trailEffect = Fx.none;
                    lightColor = lightningColor = trailColor = hitColor = Color.valueOf("e13131");
                    status = TerraStatusEffects.extinction;
                    statusDuration = 100f;
                    despawnShake = hitShake = 2f;
                    collidesAir = collidesGround = true;
                    hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, Fx.squareWaveEffect);
                }};
            }};
            Weapon staticCannon = new Weapon("terra-end-cannon"){{
                shootY = 24f;
                reload = cooldownTime = 78f;
                rotate = false;
                baseRotation = -30f;
                predictTarget = false;
                alternate = false;
                inaccuracy = 40f;
                layerOffset = -0.001f;
                flipSprite = true;
                shootCone = 361f;
                shootSound = TerraSounds.shootLaunch;
                shoot = new ShootPattern(){{
                    shots = 2;
                    firstShotDelay = 0f;
                }};
                predictTarget = false;
                bullet = new BasicBulletType(8f, 518){{
                    lifetime = 98f;
                    splashDamage = damage / 2f;
                    splashDamageRadius = 25f;
                    scaledSplashDamage = true;
                    sprite = "missile-large";
                    drag = 0.005f;
                    followAimSpeed = 4.5f;
                    width = 6f;
                    height = 22f;
                    shrinkY = 0.1f;
                    hitColor = lightColor = trailColor = backColor = Color.valueOf("e13131");
                    frontColor = Color.valueOf("ffb59f");
                    trailWidth = 2f;
                    trailLength = 12;
                    pierce = true;
                    hitEffect = TerraFx.hitSparkLarge;
                    despawnEffect = new MultiEffect(hitEffect, Fx.massiveExplosion);
                    despawnSound = Sounds.unitExplode1;
                }};
            }};

            weapons.add(copyAndMove(smallerIIMount, 113f / 4f, 2f / 4f));
            weapons.add(copyAndMoveAnd(smallerIIMount, 46f / 4f, 179f / 4f, w -> {w.reload = 110f;}));
            weapons.add(copyAndMove(staticCannon, 91f / 4f, 69f / 4f));
            weapons.add(copyAndMoveAnd(staticCannon, 119f / 4f, 12f / 4f, w -> {w.shoot = new ShootPattern(){{shots = 2; firstShotDelay = 20f;}}; w.baseRotation = -45f;}));
            weapons.add(copyAndMoveAnd(staticCannon, 137f / 4f, -50f / 4f, w -> {w.shoot = new ShootPattern(){{shots = 2; firstShotDelay = 40f;}}; w.baseRotation = -60f;}));
            weapons.add(
            new Weapon("terra-end-big-mount"){{
                x = 87f / 4f;
                y = -87f / 4f;
                shootY = 4f;
                rotate = true;
                rotateSpeed = 2.8f;
                shootSound = TerraSounds.shootHeavy;
                reload = 163f;
                shake = 3f;
                bullet = new BasicBulletType(11f, 420){{
                    lifetime = 40f;
                    width = height = 28f;
                    shrinkY = 0f;
                    trailWidth = 9f;
                    trailLength = 24;
                    hitColor = trailColor = backColor = Color.valueOf("e13131");
                    frontColor = lightColor = lightningColor = Color.valueOf("ffb59f");
                    sprite = "circle-bullet";
                    lightning = 7;
                    lightningDamage = damage * 0.25f;
                    lightningLength = 10;
                    lightningLengthRand = 9;
                    splashDamageRadius = 45f;
                    splashDamage = damage / 3f;
                    status = TerraStatusEffects.extinction;
                    statusDuration = 180f;
                    smokeEffect = Fx.shootSmokeSquareBig;
                    hitEffect = despawnEffect = new MultiEffect(
                        TerraFx.hitSparkLarge,
                        new WaveEffect(){{
                            colorFrom = lightColor = frontColor;
                            colorTo = hitColor;
                            lifetime = 20f;
                            sizeTo = 50f;
                            strokeFrom = 4f;
                        }}
                    );
                    fragBullets = 5;
                    fragBullet = new BasicBulletType(19f, 210){{
                        lifetime = 12f;
                        width = height = 10f;
                        shrinkY = 0f;
                        trailWidth = 5f;
                        trailLength = 75;
                        hitColor = trailColor = backColor = Color.valueOf("e13131");
                        frontColor = lightColor = lightningColor = Color.valueOf("ffb59f");
                        sprite = "circle-bullet";
                        lightning = 4;
                        lightningDamage = damage * 0.25f;
                        lightningLength = 5;
                        lightningLengthRand = 4;
                        splashDamageRadius = 20f;
                        splashDamage = damage / 2f;
                        status = TerraStatusEffects.extinction;
                        statusDuration = 40f;
                        smokeEffect = Fx.shootSmokeSquareBig;
                        hitEffect = despawnEffect = new MultiEffect(
                            TerraFx.hitSpark,
                            new WaveEffect(){{
                                colorFrom = lightColor = frontColor;
                                colorTo = hitColor;
                                lifetime = 13f;
                                sizeTo = 30f;
                                strokeFrom = 3f;
                            }}
                        );
                    }};
                }};
            }},
            new Weapon("terra-end-heavy-blaster"){{
                x = 0f;
                y = 60f / 4f;
                shootY = 10f;
                rotate = true;
                rotateSpeed = 1.5f;
                shootSound = TerraSounds.acceleratinglaserloop;
                shootSoundVolume = 0.5f;
                reload = 228f;
                cooldownTime = 140f;
                recoil = 4f;
                continuous = true;
                parentizeEffects = true;
                mirror = false;
                shake = 1.2f;
                layerOffset = 0.001f;
                parts.add(new RegionPart("-blade") {{
                    outline = mirror = true;
                    x = y = 0;
                    moveX = 5;
                    moveRot = 10f;
                    progress = PartProgress.recoil;
                }});
                bullet = new AcceleratingLaserBulletType(148f){{
                    maxLength = 338f;
                    maxRange = 338f;
                    oscOffset = 0.3f;
                    lifetime = 275;
                    width = 30f;
                    collisionWidth = 15f;
                    status = TerraStatusEffects.extinction;
                    statusDuration = 120f;
                    colors = new Color[]{Color.valueOf("e13131").cpy().a(0.3f), Color.valueOf("e13131"), Color.white};
                    pierceCap = 4;
                    pierceBuilding = true;
                    hitColor = Color.valueOf("e13131");
                    shootEffect = hitEffect = new Effect(27f, e ->
                    Angles.randLenVectors(e.id, 8, 90f * e.fin(), e.rotation, 80f, (x, y) -> {
                        float angle = Mathf.angle(x, y);
                        color(Color.valueOf("e13131"), e.fin());
                        Lines.stroke(1.5f);
                        Lines.lineAngleCenter(e.x + x, e.y + y, angle, e.fslope() * 13f);
                    }));
                }};
            }},
            new RepairBeamWeapon("terra-end-small-mount"){{
                shootY = 7f;
                x = 160f / 4f;
                y = -187f / 4f;
                beamWidth = 0.8f;
                repairSpeed = 12.7f;
                targetBuildings = true;
                laserColor = healColor = Color.valueOf("e13131");

                bullet = new BulletType(){{
                    maxRange = 26f * 8;
                }};
            }});
        }
            @Override
            public void init() {
                super.init();
        
                immunities = new ObjectSet<>();
                for (StatusEffect effect : Vars.content.statusEffects()) {
                    if (shouldAddToImmunities(effect)) {
                        immunities.add(effect);
                    }
                }
            }
        };

        endBattleship = new UnitType("end-battleship"){{
            hideDetails = false;
            flying = true;
            speed = 0.22f;
            rotateSpeed = 0.4f;
            drag = 0.035f;
            accel = 0.04f;
            hitSize = 150f;
            softShadowScl = 0.6f;
            health = 2500000;
            armor = 260;
            engineSize = engineOffset = 0f;
            drawCell = false;
            targetFlags = new BlockFlag[]{BlockFlag.turret, BlockFlag.core, null};

            float o = Mathf.random(5);
            for (float i = -50f / 4f; i <= 50 / 4f; i += 5f) {
                engines.add(new AncientEngine(i, -320f / 4f, 7f, -90, o));
            }
            for (float i = -388f / 4f; i <= -304 / 4f; i += 4f) {
                engines.add(new AncientEngine(i, -360f / 4f, 7f, -90, o));
            }
            for (float i = 304f / 4f; i <= 388 / 4f; i += 4f) {
                engines.add(new AncientEngine(i, -360f / 4f, 7f, -90, o));
            }
            outlineRadius = 6;
            outlineColor = Color.valueOf("36363c");
            envDisabled = Env.none;
            deathExplosionEffect = Fx.none;
            deathSound = TerraSounds.jumpIn;
            crashDamageMultiplier = 0;
            createScorch = false;
            createWreck = false;
            //fallSpeed = Float.POSITIVE_INFINITY;
            targetPriority = 4f;
            faceTarget = false;
            range = 380f;
            itemCapacity = 1000;
            lowAltitude = true;
            constructor = EndEntity::new;
            healColor = Color.valueOf("e13131");

            abilities.add(new AdaptedHealAbility(3250f, 120f, hitSize * 2f, healColor){{
                selfHealReloadTime = 200f;
            }});
            abilities.add(new Ability() {
                {
                    display = false;
                }
                @Override
                public void death(Unit unit) {
                    Effect.shake(unit.hitSize / 10f, unit.hitSize / 8f, unit.x, unit.y);
                    TerraFx.circleOut.at(unit.x, unit.y, unit.hitSize, unit.team.color);
                    TerraFx.jumpTrailOut.at(unit.x, unit.y, unit.rotation, unit.team.color, unit.type);
                    TerraSounds.jumpIn.at(unit.x, unit.y, 1, 3);
                }
            });

            Weapon smallerMount = new Weapon("terra-end-smaller-mount"){{
                shootY = 3.3f;
                reload = 75f;
                shootCone = 5f;
                rotate = true;
                predictTarget = false;
                alternate = false;
                
                bullet = new DelayedPointBulletType(){{
                    width = 10f;
                    damage = 1700;
                    buildingDamageMultiplier = 0.8f;
                    rangeOverride = 770;
                    trailEffect = Fx.none;
                    lightColor = lightningColor = trailColor = hitColor = Color.valueOf("e13131");
                    status = TerraStatusEffects.extinction;
                    statusDuration = 200f;
                    despawnShake = hitShake = 2f;
                    collidesAir = collidesGround = true;
                    hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, Fx.squareWaveEffect);
                    shootEffect = TerraFx.shootRing;
                    smokeEffect = Fx.none;
                }};
            }};
            Weapon smallMount = new Weapon("terra-end-small-mount"){{
                rotate = true;
                rotateSpeed = 9;
                shootY = 10;
                recoil = 2f;
                reload = 49f;
                cooldownTime = 60f;
                ejectEffect = Fx.casing1;
                shoot = new ShootMulti(new ShootHelix(), new ShootPattern() {{
                    shots = 3;
                    shotDelay = 6f;
                }});
                bullet = new BasicBulletType(8.9f, 421) {{
                    lifetime = 98f;
                    drag = 0.01f;
                    sprite = "missile";
                    width = 6f;
                    height = 18f;
                    trailWidth = 1.3f;
                    trailLength = 7;
                    pierce = true;
                    pierceCap = 2;
                    armorMultiplier = 0.5f;
                    homingPower = 0.2f;
                    status = StatusEffects.slow;
                    statusDuration = 60f;
                    hitColor = lightColor = trailColor = backColor = lightningColor = Color.valueOf("e13131");
                    frontColor = Color.valueOf("ffb59f");
                    lightning = 3;
                    lightningDamage = damage * 0.3f;
                    lightningLength = 5;
                    lightningLengthRand = 4;
                    fragBullets = 2;
                    fragLifeMin = 0.7f;
                    fragBullet = new DelayedPointBulletType(){{
                        width = 6f;
                        damage = 90;
                        rangeOverride = 70;
                        buildingDamageMultiplier = 0.8f;
                        trailEffect = Fx.none;
                        lightColor = lightningColor = trailColor = hitColor = Color.valueOf("e13131");
                        despawnShake = hitShake = 1f;
                        collidesAir = collidesGround = true;
                        hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, Fx.squareWaveEffect);
                    }};
                }};
                shootSound = TerraSounds.shootFastLaser;
                shootSoundVolume = 0.4f;
                shake = 1.4f;
            }};
            Weapon accelLaser = new Weapon("terra-end-laser"){{
                shootY = 17f;
                rotate = true;
                rotateSpeed = 1.2f;
                shootSound = TerraSounds.acceleratinglaserloop;
                shootSoundVolume = 0.2f;
                reload = 190f;
                cooldownTime = 160f;
                recoil = 4f;
                continuous = true;
                parentizeEffects = true;
                alternate = false;
                shake = 1.2f;
                bullet = new AcceleratingLaserBulletType(428f){{
                    maxLength = 420f;
                    maxRange = 420f;
                    oscOffset = 0.3f;
                    lifetime = 275;
                    width = 25f;
                    collisionWidth = 12f;
                    status = TerraStatusEffects.energyOverload;
                    statusDuration = 120f;
                    colors = new Color[]{Color.valueOf("e13131").cpy().a(0.3f), Color.valueOf("e13131"), Color.white};
                    pierceCap = 9;
                    pierceBuilding = true;
                    hitColor = Color.valueOf("e13131");
                    shootEffect = hitEffect = new Effect(27f, e ->
                    Angles.randLenVectors(e.id, 8, 90f * e.fin(), e.rotation, 80f, (x, y) -> {
                        float angle = Mathf.angle(x, y);
                        color(Color.valueOf("e13131"), e.fin());
                        Lines.stroke(1.5f);
                        Lines.lineAngleCenter(e.x + x, e.y + y, angle, e.fslope() * 13f);
                    }));
                }};
            }};
            Weapon blackCannon = new Weapon("terra-end-cannon"){{
                shootY = 24f;
                rotate = true;
                rotateSpeed = 2.6f;
                shootSound = TerraSounds.shootBlackhole;
                shootSoundVolume = 0.5f;
                reload = 150f;
                cooldownTime = 220f;
                recoil = 4f;
                shake = 2f;
                bullet = new BasicBulletType(26.8f, 955f){{
                    lifetime = 26f;
                    shieldDamageMultiplier = 4f;
                    armorMultiplier = 0f;
                    width = 19f;
                    height = 19f;
                    shrinkY = 0f;
                    frontColor = Color.valueOf("ffb59f");
                    hitColor = lightColor = backColor = trailColor = Color.valueOf("e13131");
                    trailWidth = 1.3f;
                    trailLength = 4;
                    smokeEffect = Fx.shootSmokeTitan;
                    hitEffect = despawnEffect = Fx.titanSmoke;
                    sprite = "large-orb";
                    fragBullets = 1;
                    targetMissiles = absorbable = reflectable = false;
                    fragBullet = new BlackHoleBulletType(0f, 376f){{
                        lifetime = 200f;
                        shieldDamageMultiplier = 4f;
                        armorMultiplier = 0f;
                        color = Color.valueOf("e13131");
                        damageRadius = 33f;
                        suctionRadius = 240f;
                        growTime = 40f;
                        shrinkTime = 70f;
                        status = TerraStatusEffects.warpHell;
                        loopSoundVolume = 1.2f;
                        statusDuration = 150f;
                        keepVelocity = false;
                        intervalBullets = 1;
                        bulletInterval = 1f;
                        intervalBullet = new BulletType(){{
                            speed = 0f;
                            damage = 0f;
                            lifetime = 0f;
                            instantDisappear = true;
                            shootEffect = despawnEffect = hitEffect = smokeEffect = Fx.none;
                            splashDamage = 0f;
                            splashDamageRadius = 33f;
                            status = TerraStatusEffects.warpHell;
                            statusDuration = 150f;
                        }};
                    }};
                }};
            }};

            weapons.add(copyAndMove(smallerMount, 184f / 4f, 210f / 4f));
            weapons.add(copyAndMove(smallerMount, 400f / 4f, -34f / 4f));
            weapons.add(copyAndMove(smallerMount, 630f / 4f, -250f / 4f));
            weapons.add(copyAndMove(smallerMount, 754f / 4f, -99f / 4f));
            weapons.add(copyAndMove(smallerMount, 817f / 4f, -148f / 4f));
            
            weapons.add(copyAndMove(smallMount, 233f / 4f, 161f / 4f));
            weapons.add(copyAndMoveAnd(smallMount, 507f / 4f, -284f / 4f, w -> {w.reload = 46f;}));
            weapons.add(copyAndMoveAnd(smallMount, 585f / 4f, -202f / 4f, w -> {w.reload = 43f;}));
            
            weapons.add(copyAndMove(accelLaser, 354.5f / 4f, 74.5f / 4f));
            weapons.add(copyAndMoveAnd(accelLaser, 460f / 4f, -150f / 4f, w -> {w.reload = 160f;}));
            weapons.add(copyAndMoveAnd(accelLaser, 538f / 4f, 35f / 4f, w -> {w.reload = 130f;}));

            weapons.add(copyAndMove(blackCannon, 328f / 4f, -154f / 4f));
            weapons.add(copyAndMoveAnd(blackCannon, 730f / 4f, 28f / 4f, w -> {w.reload = 190f;}));

            weapons.add(
            new Weapon("terra-end-multi-turret"){{
                x = 201f / 4f;
                y = -86f / 4f;
                shootY = 20f;
                rotate = true;
                rotateSpeed = 1.8f;
                shootSound = Sounds.shootSmite;
                reload = 146f;
                cooldownTime = 60f;
                shake = 0.6f;
                layerOffset = 0.002f;
                minWarmup = 0.75f;

                shoot = new ShootMulti(new ShootAlternate() {{
                    spread = 12.3f;
                    shots = 2;
                    barrels = 2;
                }}, new ShootPattern() {{
                    shots = 3;
                    shotDelay = 12f;
                }});

                parts.add(new RegionPart("-side") {{
                    outline = mirror = under = true;
                    x = y = 0;
                    moveX = -2;
                    //moveRot = -6f;
                    //moveY = -2f;
                    progress = PartProgress.warmup;
                }}, new RegionPart("-barrels") {{
                    under = outline = true;
                    x = y = 0;
                    moveY = -5f;
                    progress = PartProgress.recoil;
                }});
                
                bullet = new BasicBulletType(7f, 720) {{
                    status = TerraStatusEffects.impactStun;
                    statusDuration = 120f;
                    sprite = "missile-large";
        
                    pierceArmor = true;
                    lightOpacity = 0.7f;
                    reflectable = false;
                    knockback = 3f;
                    impact = true;
                    drag = -0.04f;
                    pierce = pierceBuilding = true;
                    buildingDamageMultiplier = 3f;
                    pierceCap = 7;
        
                    lightningColor = backColor = trailColor = hitColor = lightColor = Color.valueOf("e13131");
                    lightRadius = 70f;
                    smokeEffect = Fx.shootSmokeSquareBig;
                    lifetime = 40f;
                    frontColor = Color.white;
        
                    lightning = 2;
                    lightningDamage = damage * 0.4f;
                    lightningLength = 7;
                    lightningLengthRand = 16;
                    splashDamageRadius = 36f;
                    splashDamage = damage / 2f;
        
                    width = 13f;
                    height = 35f;
                    trailLength = 20;
                    trailWidth = 2.3f;
                    hitShake = 5f;
                    hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, Fx.squareWaveEffect, 
                        new ExplosionEffect(){{
                            waveColor = sparkColor = Color.valueOf("e13131");
                            smokeColor = Color.valueOf("ffb59f");
                            smokes = 9;
                            waveRad = 40f;
                            waveLife = 9f;
                        }}
                    );
                }};
            }});
        }
            @Override
            public void init() {
                super.init();
        
                immunities = new ObjectSet<>();
                for (StatusEffect effect : Vars.content.statusEffects()) {
                    if (shouldAddToImmunities(effect)) {
                        immunities.add(effect);
                    }
                }
            }
        };

        flightLeadMissile = new MissileUnitType("flight-lead-missile"){{
            speed = 3f;
            maxRange = 4f;
            lifetime = 60f;
            hitSize = 4f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = Pal.stat;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 3.5f;
            rotateSpeed = 5f;
            trailLength = 6;
            //missileAccelTime = 50f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.1f;
            //deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 3f;

            health = 45;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                //deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 1.5f;
                bullet = new ExplosionBulletType(18f, 24f){{
                    hitColor = Pal.stat;
                    collidesAir = true;
                    buildingDamageMultiplier = 0.4f;
                    reloadMultiplier = 1f;
                    ammoMultiplier = 2f;
                }};
            }});
        }};
        flightTitaniumMissile = new MissileUnitType("flight-titanium-missile"){{
            speed = 3f;
            maxRange = 4f;
            lifetime = 60f;
            hitSize = 4f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = Pal.stat;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 3.5f;
            rotateSpeed = 5f;
            trailLength = 6;
            //missileAccelTime = 50f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.1f;
            //deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 3f;

            health = 85;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                //deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 1.5f;
                bullet = new ExplosionBulletType(53f, 19f){{
                    hitColor = Pal.stat;
                    collidesAir = true;
                    buildingDamageMultiplier = 0.4f;
                    reloadMultiplier = 1f;
                    ammoMultiplier = 0.4f;
                }};
            }});
        }};
        flightMetaglassMissile = new MissileUnitType("flight-metaglass-missile"){{
            speed = 3f;
            maxRange = 4f;
            lifetime = 60f;
            hitSize = 4f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = Pal.stat;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 3.5f;
            rotateSpeed = 5f;
            trailLength = 6;
            //missileAccelTime = 50f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.1f;
            //deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 3f;

            health = 60;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                //deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 1.5f;
                bullet = new ExplosionBulletType(26f, 36f){{
                    hitColor = Pal.glassAmmoBack;
                    collidesAir = true;
                    buildingDamageMultiplier = 0.4f;
                    reloadMultiplier = 1f;
                    ammoMultiplier = 0.85f;
                    fragBullets = 6;
                    fragBullet = new BasicBulletType(){{
                        speed = 3f;
                        damage = 5f;
                        width = 5f;
                        height = 12f;
                        shrinkY = 1f;
                        lifetime = 20f;
                        backColor = trailColor = Pal.glassAmmoBack;
                        hitColor = frontColor = Pal.glassAmmoFront;
                        despawnEffect = Fx.none;
                    }};
                }};
            }});
        }};

        aircraftThoriumMissile = new MissileUnitType("aircraft-thorium-missile"){{
            speed = 5f;
            maxRange = 6f;
            lifetime = 105f;
            hitSize = 6f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = Pal.stat;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 7f;
            rotateSpeed = 2.5f;
            trailLength = 9;
            missileAccelTime = 20f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.2f;
            deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 6f;

            health = 160;
            armor = 3;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                //deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 2.5f;
                bullet = new ExplosionBulletType(112f, 5f * 8){{
                    hitColor = Items.thorium.color;
                    collidesAir = true;
                    buildingDamageMultiplier = 0.3f;
                    ammoMultiplier = 3f;
                    rangeChange = 24;
                    status = StatusEffects.blasted;
                }};
            }});
        }};
        aircraftThermoxiteMissile = new MissileUnitType("aircraft-thermoxite-missile"){{
            speed = 3f;
            maxRange = 6f;
            lifetime = 140f;
            hitSize = 6f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = TerraItems.rawThermoxite.color;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 7f;
            rotateSpeed = 3f;
            trailLength = 9;
            missileAccelTime = 20f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.2f;
            deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 6f;

            health = 400;
            armor = 3;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 3f;
                bullet = new ExplosionBulletType(188f, 7f * 8){{
                    hitColor = TerraItems.rawThermoxite.color;
                    shootEffect = new WrapEffect(Fx.shootQuellPulse, TerraItems.rawThermoxite.color);
                    collidesAir = true;
                    buildingDamageMultiplier = 0.2f;
                    ammoMultiplier = 2f;
                    reloadMultiplier = 0.2f;
                    status = TerraStatusEffects.crystalization;
                    statusDuration = 90f;
                }};
            }});
        }};
        aircraftFissileMissile = new MissileUnitType("aircraft-fissile-missile"){{
            speed = 3.6f;
            maxRange = 6f;
            lifetime = 120f;
            hitSize = 6f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = TerraItems.gammaCell.color;
            engineLayer = Layer.effect;
            engineSize = 1.4f;
            engineOffset = 7f;
            rotateSpeed = 4.5f;
            trailLength = 9;
            missileAccelTime = 20f;
            lowAltitude = true;
            loopSound = Sounds.loopMissileTrail;
            loopSoundVolume = 0.2f;
            deathSound = Sounds.explosionMissile;
            targetAir = true;
            targetUnderBlocks = false;

            fogRadius = 6f;

            health = 300;
            armor = 3;
            hidden = false;

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                deathExplosionEffect = Fx.massiveExplosion;
                shootOnDeath = true;
                shake = 3f;
                bullet = new ExplosionBulletType(88f, 14f * 8){{
                    hitColor = TerraItems.gammaCell.color;
                    shootEffect = new WrapEffect(Fx.titanExplosionSmall, TerraItems.gammaCell.color);
                    smokeEffect = new WrapEffect(Fx.titanSmokeSmall, TerraItems.gammaCell.color);
                    collidesAir = true;
                    buildingDamageMultiplier = 0.25f;
                    ammoMultiplier = 1f;
                    reloadMultiplier = 0.33f;
                    status = TerraStatusEffects.radited;
                    statusDuration = 200f;
                }};
            }});
        }};
        omuraMissile = new MissileUnitType("omura-missile"){{
            speed = 4.3f;
            maxRange = 6f;
            lifetime = 85f;
            hitSize = 3.5f;
            outlineColor = Pal.darkerMetal;
            engineColor = trailColor = Pal.stat;
            engineLayer = Layer.effect;
            engineSize = 1.6f;
            engineOffset = 3f;
            //rotateSpeed = 2.5f;
            //trailLength = 9;
            //missileAccelTime = 20f;
            lowAltitude = true;
            targetAir = true;

            fogRadius = 4f;

            health = 80;
            armor = 1;
            hidden = false;

            parts.add(new FlarePart(){{
                progress = PartProgress.life.slope().curve(Interp.pow2In);
                radius = 0f;
                radiusTo = 30f;
                stroke = 3f;
                rotation = 45f;
                y = -3f;
                followRotation = true;
                color1 = trailColor;
            }});

            weapons.add(new Weapon(){{
                shootCone = 360f;
                mirror = false;
                reload = 1f;
                shootSound = Sounds.none;
                shootOnDeath = true;
                shootOnDeathEffect = Fx.massiveExplosion;
                shake = 0.5f;
                bullet = new ExplosionBulletType(48f, 4f * 8){{
                    collidesAir = true;
                    buildingDamageMultiplier = 0.3f;
                    ammoMultiplier = 1.5f;
                    status = StatusEffects.blasted;
                }};
            }});
        }};
        
        omuraDrone = new UnitType("omura-drone"){{
            speed = 3.2f;
            accel = 0.08f;
            drag = 0.04f;
            flying = true;
            health = 620;
            armor = 6f;
            engineSize = engineOffset = 0f;
            setEnginesMirror(
                new UnitEngine(15f / 4f, -12f / 4f, 2.5f, -70f)
            );
            hitSize = 10;
            itemCapacity = 0;
            circleTarget = true;
            omniMovement = false;
            rotateSpeed = 4.6f;
            circleTargetRadius = 55f;
            wreckSoundVolume = 0.7f;

            moveSound = Sounds.loopThruster;
            moveSoundPitchMin = 0.4f;
            moveSoundPitchMax = 1.6f;
            moveSoundVolume = 0.2f;

            playerControllable = false;
            logicControllable = false;
            useUnitCap = false;
            constructor = TimedKillUnit::create;
            controller = u -> new MissileAI();
            targetPriority = -1f;
            outlineColor = Pal.darkerMetal;
            lifetime = 60f * 60f;

            // parts.add(new RingPart(){{
            //     radius = hitSize * 1.25f;
            //     progress = PartProgress.life;
            // }});

            weapons.add(new ConstructWeapon("terra-omura-missile"){{
                x = 18f / 4f;
                y = 12f / 4f;
                shootY = 0f;
                shootSound = Sounds.shootMissileSmall;
                reload = 35f;
                rotate = true;
                rotationLimit = 60f;
                mirror = true;
                predictTarget = false;
                layerOffset = -0.002f;
                bullet = new BulletType(){{
                    shootEffect = smokeEffect = Fx.none;
                    //shake = 1f;
                    speed = 0.001f;
                    keepVelocity = false;
                    targetMissiles = false;
                    spawnUnit = omuraMissile;
                }};
            }});
        }};
    }

    public static Weapon copyAndMove(Weapon weapon, float x, float y) {
        Weapon n = weapon.copy();
        n.x = x;
        n.y = y;
        return n;
    }
    public static Weapon copyAndMoveAnd(Weapon weapon, float x, float y, Cons<Weapon> modifier) {
        Weapon n = weapon.copy();
        n.x = x;
        n.y = y;
        modifier.get(n);
        return n;
    }

    private static Set<StatusEffect> ignoredEffects = new HashSet<>(Arrays.asList(
        //some effects have small negative params even if they give a very strong buff
        StatusEffects.none, StatusEffects.overdrive,
        TerraStatusEffects.warped, TerraStatusEffects.speedup, TerraStatusEffects.shieldRegen, 
        TerraStatusEffects.superRegeneration, TerraStatusEffects.hyperdrive, 
        TerraStatusEffects.instantDeath //yes it is necessary
    ));

    private static Set<StatusEffect> forcedEffects = new HashSet<>(Arrays.asList(
        //nothing for now LOL
    ));

    private static boolean shouldAddToImmunities(StatusEffect effect) {
        if (effect == null) return false;
        if (ignoredEffects.contains(effect)) return false;
        if (forcedEffects.contains(effect)) return true;

        boolean isVanillaHarmful = effect.damage > 0
            || (effect.intervalDamage > 0 && effect.intervalDamageTime > 0)
            || (effect.transitionDamage > 0 && effect.affinities != null && !effect.affinities.isEmpty())
            || (effect.reactive && effect.affinities != null && !effect.affinities.isEmpty())
            || effect.disarm
            || effect.healthMultiplier < 1f
            || effect.speedMultiplier < 1f
            || effect.damageMultiplier < 1f
            || effect.reloadMultiplier < 1f
            || effect.buildSpeedMultiplier < 1f
            || effect.dragMultiplier < 1f;
        if (isVanillaHarmful) return true;
        
        if (effect instanceof AdvancedStatusEffect) {
            AdvancedStatusEffect adv = (AdvancedStatusEffect) effect;
    
            boolean isAdvancedHarmful = adv.percentDamage > 0
                || adv.removeDamage > 0
                || adv.shieldDamage > 0
                || adv.movementDamage > 0
                || adv.instakill; //maybe useless because only instantDeath using this param
    
            if (isAdvancedHarmful) return true;
        }
    
        return false;
    }
}
