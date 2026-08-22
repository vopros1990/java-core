package org.example;

import java.util.HashSet;
import java.util.Set;

public class ConcurrentBank {

    private final Set<BankAccount> accounts = new HashSet<>();

    public BankAccount createAccount(int balance) {

        BankAccount account = new BankAccount(balance);

        accounts.add(account);

        return account;

    }

    public int getTotalBalance() {

        return accounts.stream()
                .map(BankAccount::getBalance)
                .reduce(0, Integer::sum);

    }

    public void transfer(BankAccount from, BankAccount to, int amount) {

        if (from.getId() < to.getId()) {

            synchronized (from) {

                if (!tryWithdraw(from, amount))
                    return;

                if (!tryDeposit(to, amount))
                    tryDeposit(from, amount);

            }

        } else {

            synchronized (to) {

                if (!tryDeposit(to, amount))
                    return;

                if (!tryWithdraw(from, amount))
                    tryWithdraw(to, amount);

            }
        }

    }

    private boolean tryWithdraw(BankAccount from, int amount) {

        try {

            from.withdraw(amount);

            return true;

        } catch (RuntimeException e) {

            e.printStackTrace();

            return false;

        }

    }

    private boolean tryDeposit(BankAccount to, int amount) {

        try {

            to.deposit(amount);

            return true;

        } catch (RuntimeException e) {

            e.printStackTrace();

            return false;

        }

    }

}
