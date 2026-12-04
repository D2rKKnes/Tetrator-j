package terra.type.weapons;

import arc.func.*;
import mindustry.entities.bullet.*;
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
        this.bullet = baseBullet;
    }

    @Override
    protected void shoot(Unit unit, WeaponMount mount, float shootX, float shootY, float aimX, float aimY, float mountX, float mountY, float rotation, int side) {
        if (!shootTrigger.get(unit, mount)) {
            return;
        }

        BulletType baseBullet = this.bullet;
        if (bulletTrigger != null) {
            BulletType triggeredBullet = bulletTrigger.get(unit, mount);
            if (triggeredBullet != null) {
                this.bullet = triggeredBullet;
            }
        }

        super.shoot(unit, mount, shootX, shootY, aimX, aimY, mountX, mountY, rotation, side);
        this.bullet = baseBullet;
    }
}

