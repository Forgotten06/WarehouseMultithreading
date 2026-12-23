public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("Симуляція роботи складу (Варіант 4: Постачання)");
        System.out.println("==================================================");

        Warehouse warehouse = new Warehouse(0);

        Thread supplierThread = new Thread(new Supplier(warehouse, 6), "Постачальник");
        Thread buyerThread = new Thread(new Buyer(warehouse, 6, "Покупець"), "Покупець");

        printStates("Перед запуском", supplierThread, buyerThread);

        warehouse.setWorkingHours(false);

        supplierThread.start();
        buyerThread.start();

        printStates("Одразу після запуску", supplierThread, buyerThread);

        try {
            Thread.sleep(2500);
            printStates("Під час неробочих годин", supplierThread, buyerThread);

            warehouse.setWorkingHours(true);

            Thread.sleep(3000);
            printStates("Під час робочих годин", supplierThread, buyerThread);

            warehouse.setWorkingHours(false);
            Thread.sleep(2000);

            warehouse.setWorkingHours(true);

            supplierThread.join();
            buyerThread.join();

            printStates("Після завершення роботи", supplierThread, buyerThread);
            System.out.println("\nСимуляцію успішно завершено. Усі процеси відпрацювали коректно.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Головний потік симуляції було неочікувано перервано.");
        }
    }

    private static void printStates(String stage, Thread supplier, Thread buyer) {
        System.out.printf("--> Стан потоків (%s): %s = [%s], %s = [%s]%n",
                stage,
                supplier.getName(), supplier.getState(),
                buyer.getName(), buyer.getState());
    }
}