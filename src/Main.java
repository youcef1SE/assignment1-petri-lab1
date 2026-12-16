public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 20);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Youssouf", "E.coli", 55, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 100, 0.5));
        dish.add(new Microbe("Large", "Bacillus", 25, 10.0));
        dish.add(new Microbe("Mira", "Bacillus", 65, 1.5));
        dish.add(new Microbe("Nora", "E.coli", 45, 2.0));
        dish.add(new Microbe("Sam", "Bacillus", 35, 3.0));

        System.out.println("\nInitial population:");
        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            if (i == 3 || i == 5) dish.feedAll(12);
            int daughters = dish.tick();
            int removed = dish.removeDead();
            System.out.printf("%nTick %d result: %d daughter(s) added, %d dead microbe(s) removed.%n",
                    i, daughters, removed);
            dish.printReport();
        }

        System.out.println("\nFinal summary:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
