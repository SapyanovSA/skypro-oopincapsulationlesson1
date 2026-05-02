package com.skypro.account.v4;

public class TransferUtil {

    public static void transferMoney(Account from, Account to, int amount) {
        System.out.println(new TransferAction(from.name, to.name, amount));
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    static class TransferAction {

        String fromName;
        String toName;
        int amount;

        public TransferAction(String fromName, String toName, int amount) {
            this.fromName = fromName;
            this.toName = toName;
            this.amount = amount;
        }

        public String toString() {
            return fromName + " передает " + toName + " " + amount;
        }
    }
}
