/** ตัวละคร RPG: เก็บเลเวล HP/มานาปัจจุบัน และดาบ/โล่ที่สวมอยู่ (null = ไม่ได้สวม) */
public class RPGCharacter {
    private int level;
    private double baseRunSpeed; // r
    private double hp;
    private double mana;
    private Sword sword;
    private Shield shield;

    /** สร้างตัวละครที่ไม่มีอุปกรณ์ เริ่มด้วย HP และมานาเต็ม */
    public RPGCharacter(double baseRunSpeed, int level) {
        this.baseRunSpeed = baseRunSpeed;
        this.level = level;
        this.hp = getMaxHp();
        this.mana = getMaxMana();
    }

    // ---------- ค่าที่คำนวณจากสูตร ----------
    public double getMaxHp() {
        return 100 + 10 * level;
    }

    public double getMaxMana() {
        return 50 + 2 * level;
    }

    public double getMaxRunSpeed() {
        return baseRunSpeed * (0.1 + 0.03 * level);
    }

    /** ความเร็วปัจจุบัน = ความเร็วสูงสุด - ค่าที่ดาบและโล่ลด (ไม่ต่ำกว่า 0) */
    public double getRunSpeed() {
        double speed = getMaxRunSpeed();
        if (sword != null) {
            speed = speed - sword.getRunSpeedDecrease(baseRunSpeed);
        }
        if (shield != null) {
            speed = speed - shield.getRunSpeedDecrease(baseRunSpeed);
        }
        if (speed < 0) {
            speed = 0;
        }
        return speed;
    }

    // ---------- getter ----------
    public int getLevel() {
        return level;
    }

    public double getHp() {
        return hp;
    }

    public double getMana() {
        return mana;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // ---------- เลเวลอัป ----------
    public void levelUp() {
        level++;
    }

    public void levelUpSword() {
        if (sword != null) {
            sword.levelUp();
        }
    }

    public void levelUpShield() {
        if (shield != null) {
            shield.levelUp();
        }
    }

    // ---------- สวม/ถอดอุปกรณ์ ----------
    // สร้างสำเนาของอุปกรณ์เก็บไว้เอง (ไม่เก็บ reference ของคนนอก) เพื่อกัน aliasing
    public void equipSword(Sword s) {
        sword = new Sword(s.getBaseDamage(), s.getLevel());
    }

    public void unequipSword() {
        sword = null;
    }

    public void equipShield(Shield s) {
        shield = new Shield(s.getBaseDefense(), s.getLevel());
    }

    public void unequipShield() {
        shield = null;
    }

    // ---------- ถูกโจมตี ----------
    /** ถูกโจมตีด้วยดาบ ถ้ามีโล่จะลดดาเมจ คืนค่าดาเมจที่ได้รับจริง */
    public double takeAttack(Sword attacker) {
        double damage = attacker.getDamage();
        if (shield != null) {
            damage = damage - shield.getDefense();
        }
        if (damage < 0) {
            damage = 0;
        }
        hp = hp - damage;
        if (hp < 0) {
            hp = 0;
        }
        return damage;
    }
}