public class Main {
    public static void main(String[] args) {
        RPGCharacter hero = new RPGCharacter(10, 1);
        System.out.println("max hp/mana: " + hero.getMaxHp() + " / " + hero.getMaxMana());
        System.out.println("run speed (no gear): " + hero.getRunSpeed());

        hero.equipSword(new Sword(20, 2));
        hero.equipShield(new Shield(8, 3));
        System.out.println("run speed (with gear): " + hero.getRunSpeed());

        double dmg = hero.takeAttack(new Sword(30, 5));
        System.out.println("damage taken: " + dmg + ", hp: " + hero.getHp());

        hero.levelUp();
        hero.levelUpSword();
        hero.levelUpShield();
        System.out.println("after level up, max hp: " + hero.getMaxHp() + ", hp: " + hero.getHp());

        hero.unequipSword();
        hero.unequipShield();
        System.out.println("run speed (unequipped): " + hero.getRunSpeed());
    }
}
