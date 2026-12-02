package kitchen.model;

public class DineInCounter extends Counter {
    public DineInCounter(String[] items, DaySales daySales) {
        super("Dine-in", items, daySales);
    }

    @Override
    protected int extraCharge() {
        return 20;
    }
}
