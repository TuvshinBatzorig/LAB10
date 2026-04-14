import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankSimulation3 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(new Customer(account, "deposit", 500));
        executor.submit(new Customer(account, "withdraw", 700));
        executor.submit(new Customer(account, "withdraw", 600));

        executor.shutdown();

        while (!executor.isTerminated()) {
            Thread.sleep(100);
        }

        System.out.println("Final Balance: " + account.getBalance());
    }
}