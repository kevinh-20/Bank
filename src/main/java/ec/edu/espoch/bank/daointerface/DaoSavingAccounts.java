package ec.edu.espoch.bank.daointerface;

public interface DaoSavingAccounts {

    public boolean depositMoney(float value);

    public boolean withdrawMoney(float value);

    public boolean mountStateMent();

    public void print();

}
