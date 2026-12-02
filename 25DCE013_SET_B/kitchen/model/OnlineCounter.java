package kitchen.model;

public class OnlineCounter extends Counter {
    public OnlineCounter(String[] items, DaySales daySales) {
        super("Online", items, daySales);
    }

    @Override
    protected int extraCharge() {
        return 40;
    }
}
