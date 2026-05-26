public class Mage extends Character {
    public Mage(String name) { super(name, 160, 35, 15); }
    @Override
    public void specialMove(Character target) {
        if (specialCooldown > 0) { System.out.println("Special on cooldown!"); return; }
        int dmg = attack + 20;
        target.hp -= dmg;
        System.out.println(name + " casts FIREBALL for " + dmg + " damage!");
        specialCooldown = 4;
    }
    @Override
    public String specialDescription() { return "FIREBALL: Deals attack+20 damage, cooldown 4 rounds."; }
}