package ec.edu.espoch.bank.objects;

public class SavingAccount extends Account {

    protected boolean state=false;

    public SavingAccount(float balance, float annualInterestRate) {
        super(balance, annualInterestRate);
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getNumDeposits() {
        return numDeposits;
    }

    public void setNumDeposits(int numDeposits) {
        this.numDeposits = numDeposits;
    }

    public int getNumWithdrawals() {
        return numWithdrawals;
    }

    public void setNumWithdrawals(int numWithdrawals) {
        this.numWithdrawals = numWithdrawals;
    }

    public float getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(float annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public float getMounthlyFee() {
        return mounthlyFee;
    }

    public void setMounthlyFee(float mounthlyFee) {
        this.mounthlyFee = mounthlyFee;
    }

}
