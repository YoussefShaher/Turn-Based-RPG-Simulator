public class HealingPotion implements Item {
    public String getName() { return "Healing Potion"; }

    public boolean use(Character user, Character target) {
        if (user.hp == user.maxHp) {
            System.out.println("You are already at full health! Cannot use Healing Potion.");
            return false;
        }
        user.heal(40);
        return true;
    }

    public boolean targetsEnemy() { return false; }
    public String description() { return "Heals 40 HP."; }
}