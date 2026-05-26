import java.util.*;
public class BattleManager {
    private Random rand = new Random();

    public void fight(Character player, Character enemy, List<Item> playerInventory, List<Item> enemyInventory) {
        player.hp = player.maxHp;
        player.specialCooldown = 0;
        System.out.println("===== BATTLE START =====");

        Scanner sc = new Scanner(System.in);
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n-- ROUND STATS --");
            player.showStats();
            enemy.showStats();

            boolean moveDone = false;
            while (!moveDone) {
                System.out.println("Your Turn: 1) Attack 2) Special 3) Use Item");
                int choice = sc.nextInt();

                if (choice == 1) {
                    player.attack(enemy);
                    moveDone = true;
                } else if (choice == 2) {
                    player.specialMove(enemy);
                    moveDone = true;
                } else if (choice == 3) {
                    if (playerInventory.isEmpty()) {
                        System.out.println("No items!");
                    } else {

                        for (int i = 0; i < playerInventory.size(); i++)
                            System.out.println((i+1) + ") " + playerInventory.get(i).getName() + ": " + playerInventory.get(i).description());
                        int c = sc.nextInt() - 1;
                        Item it = playerInventory.get(c);
                        Character target = it.targetsEnemy() ? enemy : player;

                        boolean used = it.use(player, target);
                        if (used) {
                            playerInventory.remove(c);
                        } else {
                            System.out.println("Item was not consumed.");
                        }

                        player.showStats();
                        enemy.showStats();

                        if (!enemy.isAlive()) break;
                    }
                }
            }

            if (!enemy.isAlive()) break;

            System.out.println("\nEnemy Turn:");
// Enemy AI: 30% chance to use item if has items
            if (!enemyInventory.isEmpty() && rand.nextInt(100) < 30) {
                Item it = enemyInventory.get(rand.nextInt(enemyInventory.size()));
                if (it.targetsEnemy()) it.use(enemy, player);
                else it.use(enemy, enemy);
                enemyInventory.remove(it);
            } else {
                if (rand.nextInt(3) == 0) enemy.specialMove(player);
                else enemy.attack(player);
            }

            if (player.specialCooldown > 0) player.specialCooldown--;
            if (enemy.specialCooldown > 0) enemy.specialCooldown--;
        }

        if (player.isAlive()) {
            System.out.println("YOU WIN!");
            Item[] rewardPool = { new HealingPotion(), new AttackBuffPotion(), new FireBomb(), new CooldownPotion() };
            Item reward = rewardPool[rand.nextInt(rewardPool.length)];
            playerInventory.add(reward);
            System.out.println("You received: " + reward.getName() + ": " + reward.description());
        } else System.out.println("YOU LOST!");
    }
}