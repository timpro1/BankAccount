package models;

public class SavingsAccount extends Account {

    public SavingsAccount(int balance) {
        super(balance);
    }

    @Override
    public void transfer(Account account, int amount) {
        if (balance >= amount) {
            balance -= amount;
            account.addMoney(amount);
            System.out.println("Сберегательный счет: перевод " + amount + " на счет " +
                    account.getClass().getSimpleName());
        }
    }

    @Override
    public void pay(int amount) {
        System.out.println("Сберегательный счет: с данного счета, нельзя осуществлять оплату!");
    }

    @Override
    public void addMoney(int amount) {
        balance += amount;
        System.out.println("Сберегательный счет: пополнено: " + amount + ", текущий баланс " + balance);
    }
}
