/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package my.statement;

/**
 *
 * @author EVLOGO
 */
import java.util.ArrayList;

public class Customer {

    private String customerId;
    private String fullName;
    private ArrayList<Account> accounts;

    public Customer(String customerId, String fullName) {
        this.customerId = customerId;
        this.fullName = fullName;
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public double totalWorth() {

        double total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

}