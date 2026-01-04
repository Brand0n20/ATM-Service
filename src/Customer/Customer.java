package Customer;

import Account.Account;
import Card.Card;
import java.util.List;


public class Customer {

    private Long id;
    private String firsName;
    private String lastName;
    private List<Card> cards;
    private List<Account> accounts;


    public Customer(String first_name, String last_name) {
        this.firsName = first_name;
        this.lastName = last_name;

    }

    public String getFirsName() {
        return firsName;
    }

    public void setFirsName(String name) {
        firsName = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String name) {
        lastName = name;
    }

    public List<Account> getAccounts() {
        return accounts;
    }



}
