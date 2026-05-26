public abstract class Character {
    protected String name;
    protected int hp;
    protected int maxHp;
    protected int attack;
    protected int defense;
    protected int specialCooldown = 0;

    public Character(String name, int hp, int attack, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.defense = defense;
    }

    public boolean isAlive() { return hp > 0; }

    public void attack(Character target) {
        int baseDamage = Math.max(0, attack - target.defense);
        int dmg = (int)(baseDamage * getMultiplier(target));
        target.hp -= dmg;
        System.out.println(name + " attacks " + target.name + " for " + dmg + " damage!");
    }

    protected double getMultiplier(Character target) {
        if (this.name.contains("Mage") && target.name.contains("Warrior")) return 1.2;
        if (this.name.contains("Warrior") && target.name.contains("Archer")) return 1.2;
        if (this.name.contains("Archer") && target.name.contains("Mage")) return 1.2;

        if (this.name.contains("Warrior") && target.name.contains("Mage")) return 0.8;
        if (this.name.contains("Archer") && target.name.contains("Warrior")) return 0.8;
        if (this.name.contains("Mage") && target.name.contains("Archer")) return 0.8;

        return 1.0;
    }

    public abstract void specialMove(Character target);

    public abstract String specialDescription();

    public void resetCooldown() {
        specialCooldown = 0;
        System.out.println(name + " cooldown has been reset!");
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
        System.out.println(name + " heals for " + amount + " HP!");
    }

    public void showStats() {
        System.out.println(name + " | HP: " + hp + "/" + maxHp + " | ATK: " + attack + " | DEF: " + defense + " | Special CD: " + specialCooldown);
    }
}