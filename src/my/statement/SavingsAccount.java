/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package my.statement;

/**
 *
 * @author EVLOGO
 */
public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.interestRate = rate;
    }

    @Override
    public boolean withdraw(double amount) {

        if (balance - amount >= 0) {
            balance -= amount;
            return true;
        }

        return false;
    }

    public void addInterest() {
        balance += balance * interestRate / 100;
    }

}
