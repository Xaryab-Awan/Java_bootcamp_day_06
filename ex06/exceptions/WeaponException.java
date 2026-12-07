public class WeaponException extends Exception {
    public WeaponException(String message) {
        super(message);
    }

    public static WeaponException bareHands(String name) {
        return new WeaponException(name + ": I refuse to fight with my bare hands.");
    }

    public static WeaponException warriorBadWeapon(String name, String weapon) {
        return new WeaponException(name + ": A " + weapon + "?? What should I do with this?!");
    }

    public static WeaponException mageBadWeapon(String name, String weapon) {
        return new WeaponException(name + ": I don't need this stupid " + weapon + "! Don't misjudge my powers!");
    }
}
