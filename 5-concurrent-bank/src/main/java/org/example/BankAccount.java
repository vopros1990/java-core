package org.example;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {

    private int balance;

    private final int id;

    private static AtomicInteger INSTANCE_COUNTER = new AtomicInteger(0);

    private final static int MAX_BALANCE = Integer.MAX_VALUE;

    public BankAccount(int initialBalance) {

        this.balance = initialBalance;

        this.id = INSTANCE_COUNTER.incrementAndGet();

    }

    public void deposit(int amount) {

        if ((MAX_BALANCE - balance) < amount)
            throw new RuntimeException("Невозможно положить деньги на счет. Попробуйте уменьшить сумму");

        balance += amount;

    }

    public void withdraw(int amount) {

        if ((balance - amount) < 0)
            throw new RuntimeException("Недостаточно денег на счету");

        balance -= amount;

    }

    public synchronized int getBalance() {

        return this.balance;

    }

    public int getId() {

        return this.id;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
