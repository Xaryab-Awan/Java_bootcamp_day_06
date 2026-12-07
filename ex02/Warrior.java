public class Warrior extends Character {
    public Warrior(String name) {
        super(name, "Warrior");
        this.life = 100;
        this.strength = 10;
        this.agility = 8;
        this.wit = 3;
        System.out.println(name + ": My name will go down in history!");
    }

    @Override
    public void attack(String weapon) {
        if (weapon == null || !(weapon.equals("hammer") || weapon.equals("sword"))) {
            return;
        }
        super.attack(weapon);
        System.out.println(name + ": I'll crush you with my " + weapon + "!");
    }
}
