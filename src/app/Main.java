package app;

import models.Account;
import models.CheckingAccount;
import models.CreditAccount;
import models.SavingsAccount;

public class Main {
    public static void main(String[] args) {
        Account savings = new SavingsAccount(500); // Сберегательный
        Account credit = new CreditAccount(0); // Кредитный
        Account checking = new CheckingAccount(1000); // Расчетный

        System.out.println("=== Начальные балансы ===");
        System.out.println("Сберегательный: " + savings.getBalance() + "| Кредитный: " +
                credit.getBalance() + "| Расчетный: " + checking.getBalance());

        System.out.println();

        System.out.println("=== Платежи ===");
        savings.pay(100);
        credit.pay(200);
        checking.pay(300);

        System.out.println();

        System.out.println("=== Пополнение ===");
        savings.addMoney(150);
        credit.addMoney(50);
        checking.addMoney(200);

        System.out.println();

        System.out.println("=== Переводы ===");
        checking.transfer(savings, 400);
        savings.transfer(checking, 200);
        credit.transfer(checking, 100);

        System.out.println();

        System.out.println("=== Итоговый баланс ===");
        System.out.println("Сберегательный: " + savings.getBalance() + "| Кредитный: " +
                credit.getBalance() + "| Расчетный: " + checking.getBalance());
    }
}
