package ec.edu.espoch.bank.daointerface;

public interface DaoChekingAccounts {

    public boolean depositMoney(float value);

    public boolean withdrawMoney(float value);

    public boolean mountStateMent();

    public void print();

}
