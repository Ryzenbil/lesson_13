package practice;

public class BankAccount {
    protected double balance = 0;

    public double getBalance() {
        return balance;
    }

    public void put(double amountToPut) {
        balance = amountToPut < 0 ? balance : (balance += amountToPut);
    }

    public void take(double amountToTake) {
        balance = amountToTake > balance ? balance : (balance -= amountToTake);
    }
}