/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package my.statement;

/**
 *
 * @author EVLOGO
 */

    public class MYSTATEMENT {

    public static void main(String[] args) {

        // Create a Savings Account
        SavingsAccount account = new SavingsAccount("ACC001", 5000, 5);

        // Deposit money
        account.deposit(1000);

        // Withdraw money
        account.withdraw(1500);

        // Add interest
        account.addInterest();

        // Print the account statement
        System.out.println(account.generateStatement());

    }

}
    

