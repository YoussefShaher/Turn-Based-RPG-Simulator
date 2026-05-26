public class Archer extends Character {
    public Archer(String name) { super(name, 180, 20, 18); }
    @Override
    public void specialMove(Character target) {
        if (specialCooldown > 0) { System.out.println("Special on cooldown!"); return; }
        int dmg = attack + 15;
        target.hp -= dmg;
        System.out.println(name + " uses SNIPE SHOT for " + dmg + " damage!");
        specialCooldown = 4;
    }
    @Override
    public String specialDescription() { return "SNIPE SHOT: Deals attack+15 damage, cooldown 4 rounds."; }
}