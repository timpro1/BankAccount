package models;

public class CreditAccount extends Account {

    public CreditAccount(int balance) {
        super(Math.min(0, balance));
    }

    @Override
    public void transfer(Account account, int amount) {
        balance -= amount;
        account.addMoney(amount);
        System.out.println("Кредитный счет: перевод " + amount + " на счет " +
                account.getClass().getSimpleName());
    }

    @Override
    public void pay(int amount) {
        balance -= amount;
        System.out.println("Кредитный счет: списано " + amount + ", текущий баланс " + balance);
    }

    @Override
    public void addMoney(int amount) {
        balance += amount;
        if (balance > 0) {
            balance = 0;
            System.out.println("Кредитный счет: пополнено " + amount + ", текущий баланс " + balance);
        }
    }
}
