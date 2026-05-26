public class AttackBuffPotion implements Item {
    public String getName() { return "Attack Buff Potion"; }
    public boolean use(Character user, Character target) {
        user.attack += 10;
        System.out.println(user.name + " gains +10 ATK!");
    return true;
    }
    public boolean targetsEnemy() { return false; }
    public String description() { return "Increases ATK by 10."; }
}