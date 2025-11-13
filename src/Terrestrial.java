public class Terrestrial implements Omnivore<Food> {

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println("Terrestrial animal eats meat.");
        } else {
            System.out.println("Terrestrial animal doesn't want this meat.");
        }
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT || plant == Food.BOTH) {
            System.out.println("Terrestrial animal eats plants.");
        } else {
            System.out.println("Terrestrial animal doesn't want this plant.");
        }
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        if (food == Food.BOTH) {
            System.out.println("Terrestrial animal enjoys both meat and plants.");
        } else {
            System.out.println("Terrestrial animal wants both food types.");
        }
    }
}
