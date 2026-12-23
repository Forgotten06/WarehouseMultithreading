public class Buyer implements Runnable {
    private final Warehouse warehouse;
    private final int itemsToBuy;
    private final String name;

    public Buyer(Warehouse warehouse, int itemsToBuy, String name) {
        this.warehouse = warehouse;
        this.itemsToBuy = itemsToBuy;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= itemsToBuy; i++) {
                warehouse.takeItem(name);
                Thread.sleep(1200);
            }
            System.out.printf("[%s] Успішно завершив усі заплановані покупки.%n", name);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.printf("[%s] Помилка: роботу покупця було перервано.%n", name);
        }
    }
}