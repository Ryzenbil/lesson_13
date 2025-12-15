package practice;

import java.time.LocalDate;

public class DepositAccount extends BankAccount {
    private static LocalDate lastIncome;

    @Override
    public void put(double amountToPut) {
        if (amountToPut < 0) {
            balance = balance;
        } else {
            lastIncome = LocalDate.now();
            balance += amountToPut;
        }
    }

        @Override
    public void take(double amountToTake) {
        if ((LocalDate.now().isAfter(lastIncome.plusMonths(1)) && amountToTake > balance)) {
            balance = balance;
        } else if (LocalDate.now().isAfter(lastIncome.plusMonths(1))) {
            balance -= amountToTake;
        }
    }
}