public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe normal = new Microbe("A", "E.coli", 60, 1.0);
        check("constructor stores valid values", normal.getEnergy() == 60 && normal.getSize() == 1.0);
        check("eat increases energy", normal.eat(10) && normal.getEnergy() == 70);
        check("metabolism rounds up", new Microbe("B", "x", 50, 1.5).metabolism() == 5);
        check("valid name setter", normal.setName("Changed") && normal.getName().equals("Changed"));
        check("division creates daughter", divideWorks());

        // Boundary cases
        Microbe zero = new Microbe("Zero", "x", 0, 0.5);
        check("zero energy is valid initially", zero.getEnergy() == 0 && zero.isAlive());
        check("minimum size metabolism", zero.metabolism() == 2);
        Microbe full = new Microbe("Full", "x", 95, 1.0);
        check("eat caps energy at 100", full.eat(20) && full.getEnergy() == 100);
        check("maximum constructor values accepted",
                new Microbe("Max", "x", 100, 10.0).getSize() == 10.0);
        PetriDish oneSlot = new PetriDish("one", 1);
        check("dish capacity boundary", oneSlot.getCapacity() == 1);

        // Invalid cases
        Microbe invalid = new Microbe(" ", null, 101, 0.1);
        check("invalid constructor values replaced",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);
        check("invalid name rejected", !invalid.setName("  ") && invalid.getName().equals("microbe"));
        check("invalid size and NaN rejected",
                !invalid.setSize(11.0) && !invalid.setSize(Double.NaN));
        check("non-positive food rejected", !invalid.eat(0) && invalid.getEnergy() == 50);
        check("invalid capacity defaults to ten", new PetriDish("bad", 0).getCapacity() == 10);
        check("null and out-of-range dish access safe",
                oneSlot.get(-1) == null && oneSlot.get(0) == null && !oneSlot.add(null));

        // Dish behavior
        PetriDish dish = new PetriDish("test", 3);
        dish.add(new Microbe("Doomed", "x", 1, 10.0));
        dish.add(new Microbe("Alive", "x", 50, 1.0));
        dish.tick();
        check("tick kills exhausted microbe", !dish.get(0).isAlive());
        check("removeDead compacts array", dish.removeDead() == 1
                && dish.getCount() == 1 && dish.get(0).getName().equals("Alive"));

        System.out.println("\nPassed: " + passed + " | Failed: " + failed);
    }

    private static boolean divideWorks() {
        Microbe parent = new Microbe("Parent", "x", 90, 1.0);
        Microbe daughter = parent.divide();
        return daughter != null && parent.getEnergy() == 45
                && daughter.getEnergy() == 45 && daughter.getGeneration() == 2
                && daughter.getName().equals("Parent-g2");
    }
}
