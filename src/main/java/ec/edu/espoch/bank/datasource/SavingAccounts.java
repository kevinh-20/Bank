package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.daointerface.DaoSavingAccounts;
import ec.edu.espoch.bank.objects.SavingAccount;

public class SavingAccounts extends Accounts implements DaoSavingAccounts {

    public SavingAccounts(SavingAccount savingAccount) {
    
        if(savingAccount.getBalance()<1000){
            savingAccount.setState(true);
        }
    }
        
    @Override
    public boolean depositMoney(SavingAccount savingAccount, float value) {
        boolean reps=false;
        if(savingAccount.isState()){
            reps = super.depositMoney(savingAccount, value);
        }
        
        return reps;
    }

    @Override
    public boolean withdrawMoney(SavingAccount savingAccount, float value) {
        boolean reps=false;
        if(savingAccount.isState()){
            reps = super.withdrawMoney(savingAccount, value);
        }
        
        return reps;
    }

    @Override
    public boolean mountStateMent() {
        return true;
    }

    @Override
    public void print() {

    }
}
