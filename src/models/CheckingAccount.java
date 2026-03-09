package models;

public class CheckingAccount extends Account {

    public CheckingAccount(int balance) {
        super(Math.max(0, balance));
    }

    @Override
    public void transfer(Account account, int amount) {
        if (balance >= amount) {
            balance -= amount;
            account.addMoney(amount);
            System.out.println("Расчетный счет: перевод " + amount + " на счет " +
                    account.getClass().getSimpleName());
        }
        if (amount > balance || amount < 0) {
            System.out.println("Расчетный счет: Некорректная сумма для перевода!");
        }
    }

    @Override
    public void pay(int amount) {
        if (amount < balance && amount > 0) {
            balance -= amount;
            System.out.println("Расчетный счет: списано: " + amount + ", текущий баланс " + balance);
        } else {
            System.out.println("Расчетный счет: недостаточно средств для оплаты!");
        }
    }

    @Override
    public void addMoney(int amount) {
            balance += amount;
            System.out.println("Расчетный счет: пополнено " + amount + ", текущий баланс " + balance);
    }
}
