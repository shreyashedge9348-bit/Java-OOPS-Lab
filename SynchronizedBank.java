class Bank {
    private double balance;

    Bank(double openingBalance) {
        balance = openingBalance;
    }

    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(Thread.currentThread().getName()
                    + " deposited Rs. " + amount + "; balance = Rs. " + balance);
        }
    }

    public synchronized void withdraw(double amount) {
        if (amount <= 0) return;
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew Rs. " + amount + "; balance = Rs. " + balance);
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " could not withdraw: insufficient balance.");
        }
    }

    public synchronized double getBalance() {
        return balance;
    }
}

public class Q19_SynchronizedBank {
    public static void main(String[] args) throws InterruptedException {
        Bank account = new Bank(1000);

        Thread t1 = new Thread(() -> {
            account.deposit(500);
            account.withdraw(200);
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            account.withdraw(700);
            account.deposit(300);
        }, "Thread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final account balance = Rs. " + account.getBalance());
    }
}
