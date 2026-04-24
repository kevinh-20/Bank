package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.objects.Account;

public class Accounts {

    public boolean depositMoney(Account account, float value) {

        float newBalance = account.getBalance() + value;
        account.setBalance(newBalance);
        return true;
    }

    public boolean withdrawMoney(Account account, float value) {
        boolean resp = false;
        if (account.getBalance() > value) {
            float newBalance = account.getBalance() - value;
            account.setBalance(newBalance);
            resp = true;
        }
        return resp;
    }

    private float calculateInterest() {

        return 0.0F;
    }

    public boolean mountStateMent() {

        return true;
    }

    public void print(Account account) {

        System.out.println("saldo" + account.getBalance());
        System.out.println("Numero Depositos: " + account.getNumDeposits());
        System.out.println("Numero Retiros: " + account.getNumWithdrawals());
        System.out.println("Interes Anual: " + account.getAnnualInterestRate());
        System.out.println("Cuota Mensual: " + account.getMounthlyFee());

    }

}
