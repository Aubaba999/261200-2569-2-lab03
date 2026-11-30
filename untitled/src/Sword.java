/** ดาบ: เก็บดาเมจพื้นฐาน (d) และเลเวล */
public class Sword {
    private double baseDamage; // d
    private int level;

    public Sword(double baseDamage, int level) {
        this.baseDamage = baseDamage;
        this.level = level;
    }

    public double getBaseDamage() {
        return baseDamage;
    }

    public int getLevel() {
        return level;
    }

    public void levelUp() {
        level++;
    }

    /** ดาเมจ = d*(1+0.1*level) */
    public double getDamage() {
        return baseDamage * (1 + 0.1 * level);
    }

    /** ความเร็วที่ลดลง = r*(0.1+0.04*level) เมื่อ r คือความเร็วพื้นฐานของตัวละคร */
    public double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.04 * level);
    }
}