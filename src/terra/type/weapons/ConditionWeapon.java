package terra.type.weapons;

import arc.func.*;
import arc.audio.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.pattern.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;

public class ConditionWeapon extends Weapon {
    public Boolf2<Unit, WeaponMount> shootTrigger = (unit, mount) -> true;
    public Func2<Unit, WeaponMount, BulletType> bulletTrigger = null;
    public Cons2<Unit, WeaponMount> statTrigger = null;
    public boolean lockReload = false;

    public ConditionWeapon(String name) {
        super(name);
    }

    public ConditionWeapon() {
        super();
    }

    @Override
    public void update(Unit unit, WeaponMount mount) {
        float baseReload = this.reload;
        float baseRotateSpeed = this.rotateSpeed;
        float baseInaccuracy = this.inaccuracy;
        float baseRecoil = this.recoil;
        float baseShake = this.shake;
        float baseVelocityRnd = this.velocityRnd;
        float baseCooldownTime = this.cooldownTime;
        float baseMinWarmup = this.minWarmup;
        float baseShootCone = this.shootCone;
        float baseX = this.x;
        float baseY = this.y;
        float baseShootX = this.shootX;
        float baseShootY = this.shootY;
        Sound baseShootSound = this.shootSound;
        Effect baseEjectEffect = this.ejectEffect;
        ShootPattern baseShoot = this.shoot;
        BulletType baseBullet = this.bullet;
        
        if (statTrigger != null) {
            statTrigger.get(unit, mount);
        }
        if (bulletTrigger != null) {
            BulletType triggeredBullet = bulletTrigger.get(unit, mount);
            if (triggeredBullet != null) {
                this.bullet = triggeredBullet;
            }
        }
        boolean canShoot = shootTrigger.get(unit, mount);
        float prevReload = mount.reload;
        if (!canShoot) {
            mount.shoot = false;
        }
        super.update(unit, mount);
        if (!canShoot && lockReload) {
            mount.reload = prevReload;
        }

        this.reload = baseReload;
        this.rotateSpeed = baseRotateSpeed;
        this.inaccuracy = baseInaccuracy;
        this.recoil = baseRecoil;
        this.shake = baseShake;
        this.velocityRnd = baseVelocityRnd;
        this.cooldownTime = baseCooldownTime;
        this.minWarmup = baseMinWarmup;
        this.shootCone = baseShootCone;
        this.x = baseX;
        this.y = baseY;
        this.shootX = baseShootX;
        this.shootY = baseShootY;
        this.shootSound = baseShootSound;
        this.ejectEffect = baseEjectEffect;
        this.shoot = baseShoot;
        this.bullet = baseBullet;
    }

    @Override
    protected void shoot(Unit unit, WeaponMount mount, float shootX, float shootY, float rotation) {
        if (!shootTrigger.get(unit, mount)) {
            return;
        }
        float baseInaccuracy = this.inaccuracy;
        float baseVelocityRnd = this.velocityRnd;
        float baseShake = this.shake;
        Sound baseShootSound = this.shootSound;
        Effect baseEjectEffect = this.ejectEffect;
        ShootPattern baseShoot = this.shoot;
        BulletType baseBullet = this.bullet;

        if (statTrigger != null) {
            statTrigger.get(unit, mount);
        }

        if (bulletTrigger != null) {
            BulletType triggeredBullet = bulletTrigger.get(unit, mount);
            if (triggeredBullet != null) {
                this.bullet = triggeredBullet;
            }
        }

        super.shoot(unit, mount, shootX, shootY, rotation);
        this.inaccuracy = baseInaccuracy;
        this.velocityRnd = baseVelocityRnd;
        this.shake = baseShake;
        this.shootSound = baseShootSound;
        this.ejectEffect = baseEjectEffect;
        this.shoot = baseShoot;
        this.bullet = baseBullet;
    }
}

