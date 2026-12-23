import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Warehouse {
    private final Semaphore itemsAvailable;
    private final AtomicInteger stockCount = new AtomicInteger(0);
    private final AtomicBoolean isOpen = new AtomicBoolean(false);

    public Warehouse(int initialItems) {
        this.itemsAvailable = new Semaphore(initialItems, true);
        this.stockCount.set(initialItems);
    }

    public void setWorkingHours(boolean open) {
        isOpen.set(open);
        if (open) {
            System.out.println("\n[Склад] Склад ВІДЧИНЕНО. Покупці можуть забирати товари.");
        } else {
            System.out.println("\n[Склад] Склад ЗАЧИНЕНО на неробочі години. Постачання дозволено, видача заблокована.");
        }
    }

    public boolean isOpen() {
        return isOpen.get();
    }

    public void addItem(int itemId) {
        itemsAvailable.release();
        int current = stockCount.incrementAndGet();
        System.out.printf("[Постачальник] Додав товар №%d на склад. Зараз на складі: %d шт.%n", itemId, current);
    }

    public void takeItem(String buyerName) throws InterruptedException {
        if (!isOpen.get()) {
            System.out.printf("[%s] Спробував забрати товар, але зараз неробочі години. Очікування відкриття складу...%n", buyerName);
            while (!isOpen.get()) {
                Thread.sleep(500);
            }
        }

        if (itemsAvailable.availablePermits() == 0) {
            System.out.printf("[%s] Склад порожній! Очікування нового постачання...%n", buyerName);
        }

        itemsAvailable.acquire();

        if (!isOpen.get()) {
            itemsAvailable.release();
            System.out.printf("[%s] Поки чекав у черзі, склад зачинився. Товар повернуто на полицю.%n", buyerName);
            return;
        }

        int current = stockCount.decrementAndGet();
        System.out.printf("[%s] Успішно забрав 1 товар. Залишилось на складі: %d шт.%n", buyerName, current);
    }
}