public class Main {
    public static void main(String[] args) {

        Aquatic fish = new Aquatic();
        Penguin penguin = new Penguin();
        Terrestrial lion = new Terrestrial();

        System.out.println(" Test 1:");
        fish.eatMeat(Food.MEAT);
        fish.eatMeat(Food.PLANT);

        System.out.println("\n Test 2:");
        penguin.eatMeat(Food.BOTH);

        System.out.println("\n Test 3:");
        lion.eatMeat(Food.MEAT);
        lion.eatPlant(Food.PLANT);
        lion.eatPlantAndMeet(Food.BOTH);
    }
}
