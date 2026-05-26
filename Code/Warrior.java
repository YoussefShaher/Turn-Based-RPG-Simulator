public class Warrior extends Character {
    public Warrior(String name) { super(name, 200, 25, 20); }
    @Override
    public void specialMove(Character target) {
        if (specialCooldown > 0) { System.out.println("Special on cooldown!"); return; }
        int dmg = attack + 10;
        target.hp -= dmg;
        System.out.println(name + " uses SHIELD BASH for " + dmg + " damage!");
        specialCooldown = 4;
    }
    @Override
    public String specialDescription() { return "SHIELD BASH: Deals attack+10 damage, cooldown 4 rounds."; }
}