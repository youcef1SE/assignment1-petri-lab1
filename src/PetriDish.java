public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        int validCapacity = (capacity >= 1 && capacity <= 100) ? capacity : 10;
        this.slots = new Microbe[validCapacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) return false;
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) return null;
        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) slots[i].eat(portion);
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int daughtersAdded = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) daughtersAdded++;
        }
        return daughtersAdded;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) aliveCount++;
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe strongest = null;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current.isAlive() &&
                    (strongest == null || current.getEnergy() > strongest.getEnergy())) {
                strongest = current;
            }
        }
        return strongest;
    }

    public double averageEnergy() {
        int total = 0;
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                total += slots[i].getEnergy();
                aliveCount++;
            }
        }
        return aliveCount == 0 ? 0.0 : (double) total / aliveCount;
    }

    public int removeDead() {
        int write = 0;
        int removed = 0;
        for (int read = 0; read < count; read++) {
            if (slots[read].isAlive()) {
                slots[write] = slots[read];
                write++;
            } else {
                removed++;
            }
        }
        for (int i = write; i < count; i++) slots[i] = null;
        count = write;
        return removed;
    }

    public void printReport() {
        System.out.printf("--- %s | tick %d | %d alive / %d in dish (capacity %d) ---%n",
                label, tickNumber, countAlive(), count, getCapacity());
        for (int i = 0; i < count; i++) System.out.println("  " + slots[i]);
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, getCapacity(), countAlive(), averageEnergy());
    }
}
