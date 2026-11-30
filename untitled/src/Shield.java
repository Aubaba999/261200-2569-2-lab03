/** โล่: เก็บค่าป้องกันพื้นฐาน (s) และเลเวล */
public class Shield {
    private double baseDefense; // s
    private int level;

    public Shield(double baseDefense, int level) {
        this.baseDefense = baseDefense;
        this.level = level;
    }

    public double getBaseDefense() {
        return baseDefense;
    }

    public int getLevel() {
        return level;
    }

    public void levelUp() {
        level++;
    }

    /** ค่าป้องกัน = s*(1+0.05*level) */
    public double getDefense() {
        return baseDefense * (1 + 0.05 * level);
    }

    /** ความเร็วที่ลดลง = r*(0.1+0.08*level) เมื่อ r คือความเร็วพื้นฐานของตัวละคร */
    public double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.08 * level);
    }
}