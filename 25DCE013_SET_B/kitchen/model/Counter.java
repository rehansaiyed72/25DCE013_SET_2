package kitchen.model;

public abstract class Counter implements Runnable {
    private final String name;
    private final String[] items;
    private final DaySales daySales;
    private int bills;
    private int rejected;
    private int amount;

    protected Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

    protected abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            int price;
            try {
                price = Menu.price(item) + extraCharge();
            } catch (ItemUnavailableException exception) {
                rejected++;
                System.out.println(name + " rejected: " + exception.getMessage());
                continue;
            }

            try {
                Thread.sleep(50);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }

            int billNumber = daySales.issueBill(price);
            bills++;
            amount += price;
            System.out.println(String.format("B%02d", billNumber) + " " + name + " " + item + " Rs. " + price);
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}
