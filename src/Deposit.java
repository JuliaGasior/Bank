//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

public class Deposit extends Account implements InterestBearing {
    static final int yearly = 0;
    static final int semi_annual = 1;
    static final int quarterly = 2;
    static double[] interestRates = new double[]{(double)1.5F, 1.2, (double)1.0F};
    private double interestRate;
    private int numberOfMonths;

    public Deposit(String owner, double balance, int depositType, int numberOfMonths) {
        super(owner, balance);
        if (depositType >= 0 && depositType < interestRates.length) {
            this.interestRate = interestRates[depositType];
            this.numberOfMonths = numberOfMonths;
        } else {
            throw new IllegalArgumentException("Invalid deposit type");
        }
    }

    public void applyInterest() {
        double balance = this.getBalance();
        double monthlyRate = this.interestRate / (double)100.0F / (double)12.0F;

        for(int i = 0; i < this.numberOfMonths; ++i) {
            balance *= (double)1.0F + monthlyRate;
        }

        this.setBalance(balance);
    }
}