package Bank;

import Account.Account;
import Customer.Customer;

import java.util.Map;

public class Bank {

    private Long id;
    private String name;


    private Map<String, Customer> customers;    // customerId -> Customer
    private Map<String, Account> accounts;

    private double dailyWithdrawalLimit;



}
