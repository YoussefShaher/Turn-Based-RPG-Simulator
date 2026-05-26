import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BattleManager manager = new BattleManager();


        System.out.println("Choose your character:");
        System.out.println("1) Warrior - HP:200 ATK:25 DEF:20 Special: SHIELD BASH (atk+10 dmg, CD 4)");
        System.out.println("2) Mage - HP:160 ATK:35 DEF:15 Special: FIREBALL (atk+20 dmg, CD 4)");
        System.out.println("3) Archer - HP:180 ATK:20 DEF:18 Special: SNIPE SHOT (atk+15 dmg, CD 4)");
        int c = sc.nextInt();
        Character player = (c == 1) ? new Warrior("Warrior") : (c == 2 ? new Mage("Mage") : new Archer("Archer"));


        System.out.println("\nStarting items:");
        Item[] startingItems = { new HealingPotion(), new AttackBuffPotion(), new FireBomb() };
        for (Item i : startingItems) System.out.println(i.getName() + ": " + i.description());
        List<Item> playerInventory = new ArrayList<>(Arrays.asList(startingItems));

        boolean continueGame = true;
        while (continueGame && player.isAlive()) {
// Generate a random enemy each battle
            Character enemy;
            List<Item> enemyInventory = new ArrayList<>();
            int type = new Random().nextInt(3);
            if (type == 0) enemy = new Warrior("Enemy Warrior");

        else if (type == 1) enemy = new Mage("Enemy Mage");
            else enemy = new Archer("Enemy Archer");


// Enemy starts with random items
            Item[] enemyItems = { new HealingPotion(), new AttackBuffPotion(), new FireBomb(), new CooldownPotion() };
            enemyInventory.add(enemyItems[new Random().nextInt(enemyItems.length)]);


            manager.fight(player, enemy, playerInventory, enemyInventory);


            if (!player.isAlive()) break;


            System.out.println("Do you want to fight the next enemy? (1-Yes / 2-No)");
            continueGame = sc.nextInt() == 1;
        }


        System.out.println("Game Over!");
    }
}