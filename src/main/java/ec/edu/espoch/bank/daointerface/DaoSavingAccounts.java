package ec.edu.espoch.bank.daointerface;

import ec.edu.espoch.bank.objects.SavingAccount;

public interface DaoSavingAccounts {

    public boolean depositMoney(SavingAccount savingAccount, float value);

    public boolean withdrawMoney(SavingAccount savingAccount, float value);

    public boolean mountStateMent();

    public void print();

}
