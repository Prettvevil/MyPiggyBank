package com.learning;

public class MyPiggyBank {
    // 1. Define Fields
    private String ownerName;
    private double money;

    // 2. Create Constructor
    public MyPiggyBank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0; // Starting money is always 0.0
    }

    // 3. Create Methods

    /**
     * Method for adding money to the piggy bank.
     * @param amount The amount of money to deposit.
     */
    public void addMoney(double amount) {
        if (amount > 0) {
            money += amount;
            System.out.println("Depositing " + amount + " Baht into " + ownerName + "'s piggy bank.");
        } else {
            System.out.println("Cannot deposit a negative amount.");
        }
    }

    /**
     * Method for showing the total money in the piggy bank.
     */
    public void showMoney() {
        System.out.println(ownerName + "'s piggy bank currently holds " + money + " Baht in total.");
    }
}