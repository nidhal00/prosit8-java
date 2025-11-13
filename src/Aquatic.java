public class Aquatic implements Carnivore<Food> {

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println("Aquatic animal eats meat.");
        } else {
            System.out.println("Aquatic animal can't eat meat.");
        }
    }
}

C:\Users\asus\IdeaProjects\prosit8