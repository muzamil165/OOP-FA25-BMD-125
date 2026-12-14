interface Bank {
    void deposit(double amount);
}

interface Account {
    void withdraw(double amount);
}

class Customer implements Bank, Account {

    private String name;
    private double balance;


    Customer() {
        name = "Unknown";
        balance = 0;
    }


    Customer(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }


    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

 class Main {
    public static void main(String[] args) {

        Customer c = new Customer("Ali", 10000);

        System.out.println("Name: " + c.getName());

        c.deposit(2000);
        c.withdraw(3000);

        System.out.println("Remaining Balance: " + c.getBalance());
    }
}