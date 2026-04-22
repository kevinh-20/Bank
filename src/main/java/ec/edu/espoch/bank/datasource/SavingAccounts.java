package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.daointerface.DaoSavingAccounts;

public class SavingAccounts extends Accounts implements DaoSavingAccounts {

    @Override
    public boolean depositMoney(float value) {
        return true;
    }

    @Override
    public boolean withdrawMoney(float value) {
        return true;
    }

    @Override
    public boolean mountStateMent() {
        return true;
    }

    @Override
    public void print() {

    }
}
