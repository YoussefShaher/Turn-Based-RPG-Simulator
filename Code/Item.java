public interface Item {
    String getName();
    boolean use(Character user, Character target);
    boolean targetsEnemy();
    String description();
}