//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//
public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        Account a1 = new Account("Adam", (double)5000.0F);
        Account a2 = new Account("Zofia", (double)12000.0F);
        Account a3 = new Account("Bartek", (double)8000.0F);
        Deposit d1 = new Deposit("Karol", (double)10000.0F, 0, 12);
        bank.addAccount(a1);
        bank.addAccount(a2);
        bank.addAccount(a3);
        bank.addAccount(d1);
        System.out.println("By balance");
        bank.displayByBalance();
        System.out.println("\nBy name");
        bank.displayByName();
        System.out.println("\nDeposit interest");
        System.out.println("Before: " + String.valueOf(d1));
        d1.applyInterest();
        System.out.println("After: " + String.valueOf(d1));
        bank.save("bank.dat");
        Bank bank2 = Bank.load("bank.dat");
        System.out.println("\nRead from file");
        bank2.display();
    }
}