public class CooldownPotion implements Item {
    public String getName() { return "Cooldown Restore Potion"; }
    public boolean use(Character user, Character target) {
        user.resetCooldown();
    return true;
    }
    public boolean targetsEnemy() { return false; }
    public String description() { return "Resets your special move cooldown."; }
}