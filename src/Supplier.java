public class Supplier implements Runnable {
    private final Warehouse warehouse;
    private final int totalItemsToSupply;

    public Supplier(Warehouse warehouse, int totalItemsToSupply) {
        this.warehouse = warehouse;
        this.totalItemsToSupply = totalItemsToSupply;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalItemsToSupply; i++) {
                warehouse.addItem(i);
                Thread.sleep(1000);
            }
            System.out.println("[Постачальник] Усі заплановані товари доставлено на склад.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[Постачальник] Помилка: роботу постачальника було перервано.");
        }
    }
}