public class FireBomb implements Item {
    public String getName() { return "Fire Bomb"; }
    public boolean use(Character user, Character target) {
        target.hp -= 30;
        System.out.println(user.name + " hits " + target.name + " with Fire Bomb for 30 damage!");
        return true;
    }
    public boolean targetsEnemy() { return true; }
    public String description() { return "Deals 30 damage to enemy."; }
}