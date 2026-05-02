import com.skypro.account.v2.Account;
import com.skypro.account.v4.TransferUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Main.main");
        System.out.println("V1");
        transferMoneyV1();
        System.out.println("V2");
        transferMoneyV2();
        System.out.println("V3");
        transferMoneyV3();
        System.out.println("V4");
        transferMoneyV4();
    }

    public static void transferMoneyV1() {
        System.out.println("Main.transferMoneyV1");
        String fromName = "Ivan";
        int fromeBalance = 100;

        String toName = "Petr";
        int toBalance = 30;

        int amount = 20;

        System.out.println(fromName + " имеет " + fromeBalance);
        System.out.println(toName + " имеет " + toBalance);

        System.out.println(fromName + " передает " + toName + " " + amount);

        fromeBalance = fromeBalance - amount;
        toBalance = toBalance + amount;

        System.out.println(fromName + " имеет " + fromeBalance);
        System.out.println(toName + " имеет " + toBalance);
    }

    public static void transferMoneyV2() {
        System.out.println("Main.transferMoneyV2");

        Account ivan = new Account();
        ivan.name = "Ivan";
        ivan.balance = 100;
        Account petr = new Account();
        petr.name = "Petr";
        petr.balance = 50;

        int amount = 20;

        System.out.println(ivan.name + " имеет " + ivan.balance);
        System.out.println(petr.name + " имеет " + petr.balance);

        System.out.println(ivan.name + " передает " + petr.name + " " + amount);

        ivan.balance = ivan.balance - amount;
        petr.balance = petr.balance + amount;

        System.out.println(ivan.name + " имеет " + ivan.balance);
        System.out.println(petr.name + " имеет " + petr.balance);
    }

    public static void transferMoneyV3() {
        System.out.println("Main.transferMoneyV3");

        com.skypro.account.v3.Account ivan = new com.skypro.account.v3.Account("Petr", 100);
        com.skypro.account.v3.Account petr = new com.skypro.account.v3.Account("Petr", 20);
        int amount = 20;

        System.out.println(ivan);
        System.out.println(petr);

        System.out.println(ivan + " передает " + petr + " " + amount);

        ivan.setBalance(ivan.getBalance() - amount);
        petr.setBalance(petr.getBalance() + amount);

        System.out.println(ivan);
        System.out.println(petr);
    }

    public static void transferMoneyV4() {
        System.out.println("Main.transferMoneyV4");
        com.skypro.account.v4.Account ivan = new com.skypro.account.v4.Account("Ivan", 100);
        com.skypro.account.v4.Account petr = new com.skypro.account.v4.Account("Petr", 20);
        int amount = 20;

        System.out.println(ivan);
        System.out.println(petr);

        TransferUtil.transferMoney(ivan, petr, amount);

        System.out.println(ivan);
        System.out.println(petr);
    }
}