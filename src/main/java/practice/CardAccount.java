package practice;

public class CardAccount extends BankAccount {
    // не забывайте, обращаться к методам и конструкторам родителя
    // необходимо используя super, например, super.put(10D);
    private final double commission = 0.01;

    @Override
    public void take(double amountToTake) {
        double totalAmount = amountToTake + amountToTake * commission;

        balance = totalAmount > balance ? balance : (balance -= totalAmount);
    }
}